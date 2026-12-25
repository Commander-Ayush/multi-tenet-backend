package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.BakeryOrderDto;
import com.growthmul.app.lawnmover_fs.dto.BakeryOrderItemDto;
import com.growthmul.app.lawnmover_fs.dto.BakeryOrderSubmitRequest;
import com.growthmul.app.lawnmover_fs.entity.BakeryMenuItem;
import com.growthmul.app.lawnmover_fs.entity.BakeryOrder;
import com.growthmul.app.lawnmover_fs.entity.BakeryOrderItem;
import com.growthmul.app.lawnmover_fs.entity.Company;
import com.growthmul.app.lawnmover_fs.repository.BakeryMenuItemRepository;
import com.growthmul.app.lawnmover_fs.repository.BakeryOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class BakeryOrderService {

    private static final Set<String> VALID_STATUSES = Set.of("pending", "baking", "completed");

    @Autowired private BakeryOrderRepository orderRepo;
    @Autowired private BakeryMenuItemRepository menuRepo;
    @Autowired private PublicTenantResolver tenantResolver;

    // ───────────────────────── PUBLIC (Storefront) ───────────────────────── //

    @Transactional
    public BakeryOrderDto submitOrder(String origin, BakeryOrderSubmitRequest req) {
        Company company = tenantResolver.resolve(origin);

        if (req.getItems() == null || req.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Your order has no items");
        }

        BakeryOrder order = new BakeryOrder();
        order.setCompany(company);
        order.setOrderType(req.getType() != null && !req.getType().isBlank() ? req.getType().trim() : "Cake Box");
        order.setCustomerName(
                req.getCustomerName() != null && !req.getCustomerName().isBlank()
                        ? req.getCustomerName().trim()
                        : "Online Guest"
        );
        order.setEmail(req.getEmail() != null ? req.getEmail().trim() : "");
        order.setPhone(req.getPhone() != null ? req.getPhone().trim() : "");
        order.setEventDate(req.getEventDate());
        order.setNotes(req.getNotes() != null ? req.getNotes().trim() : "");
        order.setStatus("pending");

        int computedTotal = 0;
        List<BakeryOrderItem> items = new ArrayList<>();

        for (BakeryOrderItemDto itemReq : req.getItems()) {
            int qty = Math.max(1, itemReq.getQty());
            int unitPrice = itemReq.getPrice() != null ? Math.max(0, itemReq.getPrice()) : 0;

            BakeryOrderItem line = new BakeryOrderItem();
            line.setOrder(order);
            line.setQuantity(qty);
            line.setSizeLabel(itemReq.getSizeLabel() != null ? itemReq.getSizeLabel().trim() : "Standard");

            // If linked to an inventory menu item owned by this tenant, decrement stock safely
            if (itemReq.getMenuItemId() != null) {
                BakeryMenuItem menuItem = menuRepo.findById(itemReq.getMenuItemId()).orElse(null);
                if (menuItem != null && menuItem.getCompany().getId().equals(company.getId())) {
                    line.setMenuItem(menuItem);
                    line.setItemName(itemReq.getName() != null && !itemReq.getName().isBlank()
                            ? itemReq.getName().trim()
                            : menuItem.getName());
                    if (menuItem.getStock() != null && menuItem.getStock() > 0) {
                        menuItem.setStock(Math.max(0, menuItem.getStock() - qty));
                        menuRepo.save(menuItem);
                    }
                } else {
                    line.setItemName(itemReq.getName() != null ? itemReq.getName().trim() : "Patisserie Item");
                }
            } else {
                line.setItemName(itemReq.getName() != null && !itemReq.getName().isBlank()
                        ? itemReq.getName().trim()
                        : "Custom Bakery Item");
            }

            line.setUnitPrice(unitPrice);
            computedTotal += unitPrice * qty;
            items.add(line);
        }

        order.setItems(items);
        order.setTotal(req.getTotal() != null && req.getTotal() > 0 ? req.getTotal() : computedTotal);

        BakeryOrder saved = orderRepo.save(order);
        if (saved.getOrderCode() == null || saved.getOrderCode().isBlank()) {
            saved.setOrderCode("CC-" + (1000 + saved.getId()));
            saved = orderRepo.save(saved);
        }
        return BakeryOrderDto.from(saved);
    }

    // ───────────────────────── ADMIN (JWT-scoped) ───────────────────────── //

    public List<BakeryOrderDto> getOrders(Long companyId) {
        return orderRepo.findByCompanyIdOrderBySubmittedAtDescIdDesc(companyId)
                .stream().map(BakeryOrderDto::from).toList();
    }

    @Transactional
    public BakeryOrderDto updateStatus(Long companyId, Long id, String status) {
        String normalized = status != null ? status.trim().toLowerCase() : "";
        if (!VALID_STATUSES.contains(normalized)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status must be pending, baking, or completed");
        }
        BakeryOrder order = ownedOrThrow(companyId, id);
        order.setStatus(normalized);
        return BakeryOrderDto.from(orderRepo.save(order));
    }

    @Transactional
    public void deleteOrder(Long companyId, Long id) {
        BakeryOrder order = ownedOrThrow(companyId, id);
        orderRepo.delete(order);
    }

    private BakeryOrder ownedOrThrow(Long companyId, Long id) {
        BakeryOrder order = orderRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        if (!order.getCompany().getId().equals(companyId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your order");
        }
        return order;
    }
}
