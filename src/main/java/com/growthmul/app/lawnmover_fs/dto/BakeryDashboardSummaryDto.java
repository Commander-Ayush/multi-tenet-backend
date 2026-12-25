package com.growthmul.app.lawnmover_fs.dto;

import java.util.List;
import java.util.Map;

public class BakeryDashboardSummaryDto {
    private int totalOrders;
    private int pendingOrders;
    private int bakingOrders;
    private int completedOrders;
    private double totalRevenue;
    private double avgOrderValue;
    private double completionRate;
    private int totalStockUnits;
    private int lowStockCount;
    private int activeMenuCount;
    private int seasonalCakeCount;
    private int pendingReviewCount;
    private long subscriberCount;
    private Map<String, Double> revenueByType;
    private List<BakeryOrderDto> recentOrders;

    public int getTotalOrders() { return totalOrders; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }
    public int getPendingOrders() { return pendingOrders; }
    public void setPendingOrders(int pendingOrders) { this.pendingOrders = pendingOrders; }
    public int getBakingOrders() { return bakingOrders; }
    public void setBakingOrders(int bakingOrders) { this.bakingOrders = bakingOrders; }
    public int getCompletedOrders() { return completedOrders; }
    public void setCompletedOrders(int completedOrders) { this.completedOrders = completedOrders; }
    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }
    public double getAvgOrderValue() { return avgOrderValue; }
    public void setAvgOrderValue(double avgOrderValue) { this.avgOrderValue = avgOrderValue; }
    public double getCompletionRate() { return completionRate; }
    public void setCompletionRate(double completionRate) { this.completionRate = completionRate; }
    public int getTotalStockUnits() { return totalStockUnits; }
    public void setTotalStockUnits(int totalStockUnits) { this.totalStockUnits = totalStockUnits; }
    public int getLowStockCount() { return lowStockCount; }
    public void setLowStockCount(int lowStockCount) { this.lowStockCount = lowStockCount; }
    public int getActiveMenuCount() { return activeMenuCount; }
    public void setActiveMenuCount(int activeMenuCount) { this.activeMenuCount = activeMenuCount; }
    public int getSeasonalCakeCount() { return seasonalCakeCount; }
    public void setSeasonalCakeCount(int seasonalCakeCount) { this.seasonalCakeCount = seasonalCakeCount; }
    public int getPendingReviewCount() { return pendingReviewCount; }
    public void setPendingReviewCount(int pendingReviewCount) { this.pendingReviewCount = pendingReviewCount; }
    public long getSubscriberCount() { return subscriberCount; }
    public void setSubscriberCount(long subscriberCount) { this.subscriberCount = subscriberCount; }
    public Map<String, Double> getRevenueByType() { return revenueByType; }
    public void setRevenueByType(Map<String, Double> revenueByType) { this.revenueByType = revenueByType; }
    public List<BakeryOrderDto> getRecentOrders() { return recentOrders; }
    public void setRecentOrders(List<BakeryOrderDto> recentOrders) { this.recentOrders = recentOrders; }
}
