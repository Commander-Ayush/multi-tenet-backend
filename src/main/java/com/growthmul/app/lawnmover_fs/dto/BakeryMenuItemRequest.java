package com.growthmul.app.lawnmover_fs.dto;

import java.util.List;

public class BakeryMenuItemRequest {
    private String category;
    private String categoryLabel;
    private String name;
    private String desc;
    private Integer price;
    private Integer wholePrice;
    private List<String> tags;
    private String image;
    private Integer stock;
    private Boolean stockNotDecided;
    private Boolean available;
    private Boolean featuredIn4x4;
    private Boolean seasonalCake;
    private String seasonalType;
    private String servings;
    private String badgeText;
    private Integer sortOrder;
    private List<BakerySizeDto> sizes;

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCategoryLabel() { return categoryLabel; }
    public void setCategoryLabel(String categoryLabel) { this.categoryLabel = categoryLabel; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDesc() { return desc; }
    public void setDesc(String desc) { this.desc = desc; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
    public Integer getWholePrice() { return wholePrice; }
    public void setWholePrice(Integer wholePrice) { this.wholePrice = wholePrice; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Boolean getStockNotDecided() { return stockNotDecided; }
    public void setStockNotDecided(Boolean stockNotDecided) { this.stockNotDecided = stockNotDecided; }
    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }
    public Boolean getFeaturedIn4x4() { return featuredIn4x4; }
    public void setFeaturedIn4x4(Boolean featuredIn4x4) { this.featuredIn4x4 = featuredIn4x4; }
    public Boolean getSeasonalCake() { return seasonalCake; }
    public void setSeasonalCake(Boolean seasonalCake) { this.seasonalCake = seasonalCake; }
    public String getSeasonalType() { return seasonalType; }
    public void setSeasonalType(String seasonalType) { this.seasonalType = seasonalType; }
    public String getServings() { return servings; }
    public void setServings(String servings) { this.servings = servings; }
    public String getBadgeText() { return badgeText; }
    public void setBadgeText(String badgeText) { this.badgeText = badgeText; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public List<BakerySizeDto> getSizes() { return sizes; }
    public void setSizes(List<BakerySizeDto> sizes) { this.sizes = sizes; }
}
