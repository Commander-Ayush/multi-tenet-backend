package com.growthmul.app.lawnmover_fs.controller;

import com.growthmul.app.lawnmover_fs.dto.*;
import com.growthmul.app.lawnmover_fs.security.CurrentAdmin;
import com.growthmul.app.lawnmover_fs.service.BakeryBusinessService;
import com.growthmul.app.lawnmover_fs.service.BakeryCategoryService;
import com.growthmul.app.lawnmover_fs.service.BakeryDashboardService;
import com.growthmul.app.lawnmover_fs.service.BakeryMenuService;
import com.growthmul.app.lawnmover_fs.service.BakeryOrderService;
import com.growthmul.app.lawnmover_fs.service.BakerySettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * JWT-authenticated admin endpoints for bakery tenants.
 * Automatically protected by SecurityConfig's /admin/** rule and tenant-scoped
 * through CurrentAdmin.companyId().
 */
@RestController
@RequestMapping("/admin/bakery")
public class AdminBakeryController {

    @Autowired private BakeryDashboardService dashboardService;
    @Autowired private BakeryOrderService orderService;
    @Autowired private BakeryMenuService menuService;
    @Autowired private BakeryCategoryService categoryService;
    @Autowired private BakeryBusinessService businessService;
    @Autowired private BakerySettingsService settingsService;

    // ── Storefront Feature Settings (Catering, Custom Cake, FAQs, Socials, Cake Box) ──
    @GetMapping("/settings")
    public BakerySettingsDto getSettings() {
        return settingsService.getAdminSettings(CurrentAdmin.companyId());
    }

    @PutMapping("/settings")
    public BakerySettingsDto saveSettings(@RequestBody BakerySettingsDto req) {
        return settingsService.saveAdminSettings(CurrentAdmin.companyId(), req);
    }

    // ── Categories (Create & Remove per tenant) ──
    @GetMapping("/categories")
    public List<BakeryCategoryDto> getCategories() {
        return categoryService.getAdminCategories(CurrentAdmin.companyId());
    }

    @PostMapping("/categories")
    @ResponseStatus(HttpStatus.CREATED)
    public BakeryCategoryDto addCategory(@RequestBody BakeryCategoryRequest req) {
        return categoryService.addCategory(CurrentAdmin.companyId(), req);
    }

    @DeleteMapping("/categories/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(CurrentAdmin.companyId(), id);
    }

    // ── Dashboard Summary ──
    @GetMapping("/dashboard")
    public BakeryDashboardSummaryDto getDashboard() {
        return dashboardService.getSummary(CurrentAdmin.companyId());
    }

    // ── Orders (Cake Box, Custom Cakes, Catering/B2B) ──
    @GetMapping("/orders")
    public List<BakeryOrderDto> getOrders() {
        return orderService.getOrders(CurrentAdmin.companyId());
    }

    @PutMapping("/orders/{id}/status")
    public BakeryOrderDto updateOrderStatus(@PathVariable Long id,
                                            @RequestBody BakeryOrderStatusRequest req) {
        return orderService.updateStatus(CurrentAdmin.companyId(), id, req != null ? req.getStatus() : null);
    }

    @DeleteMapping("/orders/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(CurrentAdmin.companyId(), id);
    }

    // ── Menu & Cake Inventory (Cloudinary image URLs stored as strings) ──
    @GetMapping("/menu")
    public List<BakeryMenuItemDto> getMenu() {
        return menuService.getAdminMenu(CurrentAdmin.companyId());
    }

    @PostMapping("/menu")
    @ResponseStatus(HttpStatus.CREATED)
    public BakeryMenuItemDto addMenuItem(@RequestBody BakeryMenuItemRequest req) {
        return menuService.addItem(CurrentAdmin.companyId(), req);
    }

    @PutMapping("/menu/{id}")
    public BakeryMenuItemDto editMenuItem(@PathVariable Long id,
                                          @RequestBody BakeryMenuItemRequest req) {
        return menuService.editItem(CurrentAdmin.companyId(), id, req);
    }

    @PutMapping("/menu/{id}/stock")
    public BakeryMenuItemDto updateStock(@PathVariable Long id,
                                         @RequestBody BakeryStockUpdateRequest req) {
        return menuService.updateStock(CurrentAdmin.companyId(), id, req.getValue(), req.isAbsolute());
    }

    @PutMapping("/menu/{id}/availability")
    public BakeryMenuItemDto updateAvailability(@PathVariable Long id,
                                                @RequestBody BakeryAvailabilityRequest req) {
        return menuService.updateAvailability(CurrentAdmin.companyId(), id, req.isAvailable());
    }

    @DeleteMapping("/menu/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMenuItem(@PathVariable Long id) {
        menuService.deleteItem(CurrentAdmin.companyId(), id);
    }

    // ── Business Info & Storefront Settings ──
    @GetMapping("/business")
    public BakeryBusinessDto getBusiness() {
        return businessService.getAdminBusiness(CurrentAdmin.companyId());
    }

    @PutMapping("/business")
    public BakeryBusinessDto saveBusiness(@RequestBody BakeryBusinessRequest req) {
        return businessService.saveAdminBusiness(CurrentAdmin.companyId(), req);
    }
}
