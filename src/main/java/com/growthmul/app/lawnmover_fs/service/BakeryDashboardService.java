package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.BakeryDashboardSummaryDto;
import com.growthmul.app.lawnmover_fs.dto.BakeryOrderDto;
import com.growthmul.app.lawnmover_fs.entity.BakeryMenuItem;
import com.growthmul.app.lawnmover_fs.entity.BakeryOrder;
import com.growthmul.app.lawnmover_fs.repository.BakeryMenuItemRepository;
import com.growthmul.app.lawnmover_fs.repository.BakeryOrderRepository;
import com.growthmul.app.lawnmover_fs.repository.NewsletterSubscriberRepository;
import com.growthmul.app.lawnmover_fs.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BakeryDashboardService {

    @Autowired private BakeryOrderRepository orderRepo;
    @Autowired private BakeryMenuItemRepository menuRepo;
    @Autowired private ReviewRepository reviewRepo;
    @Autowired private NewsletterSubscriberRepository subscriberRepo;

    public BakeryDashboardSummaryDto getSummary(Long companyId) {
        List<BakeryOrder> orders = orderRepo.findByCompanyIdOrderBySubmittedAtDescIdDesc(companyId);
        List<BakeryMenuItem> menu = menuRepo.findByCompanyIdOrderBySortOrderAscIdAsc(companyId);

        int totalOrders = orders.size();
        int pending = 0;
        int baking = 0;
        int completed = 0;
        double totalRevenue = 0.0;

        Map<String, Double> revenueByType = new LinkedHashMap<>();
        revenueByType.put("Cake Box", 0.0);
        revenueByType.put("Custom Cake", 0.0);
        revenueByType.put("Catering / B2B", 0.0);

        for (BakeryOrder o : orders) {
            if ("completed".equalsIgnoreCase(o.getStatus())) completed++;
            else if ("baking".equalsIgnoreCase(o.getStatus())) baking++;
            else pending++;

            double amt = o.getTotal() != null ? o.getTotal() : 0.0;
            totalRevenue += amt;
            String type = o.getOrderType() != null ? o.getOrderType() : "Cake Box";
            revenueByType.put(type, revenueByType.getOrDefault(type, 0.0) + amt);
        }

        int totalStockUnits = 0;
        int lowStockCount = 0;
        int activeMenuCount = 0;
        int seasonalCakeCount = 0;
        for (BakeryMenuItem item : menu) {
            if (item.getStock() != null) {
                totalStockUnits += Math.max(0, item.getStock());
            }
            if (item.isAvailable()) {
                activeMenuCount++;
                if (item.isSeasonalCake()) seasonalCakeCount++;
                if (item.getStock() != null && item.getStock() <= 3) lowStockCount++;
            }
        }

        int pendingReviews = (int) reviewRepo.findByCompanyIdOrderBySubmittedAtDesc(companyId)
                .stream().filter(r -> !r.isApproved()).count();

        BakeryDashboardSummaryDto dto = new BakeryDashboardSummaryDto();
        dto.setTotalOrders(totalOrders);
        dto.setPendingOrders(pending);
        dto.setBakingOrders(baking);
        dto.setCompletedOrders(completed);
        dto.setTotalRevenue(totalRevenue);
        dto.setAvgOrderValue(totalOrders > 0 ? totalRevenue / totalOrders : 0.0);
        dto.setCompletionRate(totalOrders > 0 ? (completed * 100.0) / totalOrders : 0.0);
        dto.setTotalStockUnits(totalStockUnits);
        dto.setLowStockCount(lowStockCount);
        dto.setActiveMenuCount(activeMenuCount);
        dto.setSeasonalCakeCount(seasonalCakeCount);
        dto.setPendingReviewCount(pendingReviews);
        dto.setSubscriberCount(subscriberRepo.countByCompanyId(companyId));
        dto.setRevenueByType(revenueByType);
        dto.setRecentOrders(orders.stream().limit(6).map(BakeryOrderDto::from).toList());
        return dto;
    }
}
