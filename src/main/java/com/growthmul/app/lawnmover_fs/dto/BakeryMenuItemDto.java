package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.BakeryMenuItem;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BakeryMenuItemDto {
    private Long id;
    private String category;
    private String categoryLabel;
    private String name;
    private String desc;
    private Integer price;
    private Integer wholePrice;
    private List<String> tags;
    private String image;
    private Integer stock;
    private boolean available;
    private boolean featuredIn4x4;
    private boolean seasonalCake;
    private String seasonalType;
    private String servings;
    private String badgeText;
    private int sortOrder;
    private List<BakerySizeDto> sizes;

    public static BakeryMenuItemDto from(BakeryMenuItem e) {
        BakeryMenuItemDto dto = new BakeryMenuItemDto();
        dto.id = e.getId();
        dto.category = e.getCategory();
        dto.categoryLabel = e.getCategoryLabel();
        dto.name = e.getName();
        dto.desc = e.getDescription();
        dto.price = e.getPrice();
        dto.wholePrice = e.getWholePrice();
        if (e.getDietaryTags() != null && !e.getDietaryTags().isBlank()) {
            dto.tags = Arrays.stream(e.getDietaryTags().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();
        } else {
            dto.tags = Collections.emptyList();
        }
        dto.image = e.getImage();
        dto.stock = e.getStock();
        dto.available = e.isAvailable();
        dto.featuredIn4x4 = e.isFeaturedIn4x4();
        dto.seasonalCake = e.isSeasonalCake();
        dto.seasonalType = e.getSeasonalType();
        dto.servings = e.getServings();
        dto.badgeText = e.getBadgeText();
        dto.sortOrder = e.getSortOrder();
        dto.sizes = e.getSizes() != null
                ? e.getSizes().stream().map(BakerySizeDto::from).toList()
                : Collections.emptyList();
        return dto;
    }

    public Long getId() { return id; }
    public String getCategory() { return category; }
    public String getCategoryLabel() { return categoryLabel; }
    public String getName() { return name; }
    public String getDesc() { return desc; }
    public Integer getPrice() { return price; }
    public Integer getWholePrice() { return wholePrice; }
    public List<String> getTags() { return tags; }
    public String getImage() { return image; }
    public Integer getStock() { return stock; }
    public boolean isAvailable() { return available; }
    public boolean isFeaturedIn4x4() { return featuredIn4x4; }
    public boolean isSeasonalCake() { return seasonalCake; }
    public String getSeasonalType() { return seasonalType; }
    public String getServings() { return servings; }
    public String getBadgeText() { return badgeText; }
    public int getSortOrder() { return sortOrder; }
    public List<BakerySizeDto> getSizes() { return sizes; }
}
