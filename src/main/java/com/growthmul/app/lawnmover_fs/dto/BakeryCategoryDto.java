package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.BakeryCategory;

public class BakeryCategoryDto {
    private Long id;
    private String slug;
    private String label;
    private int sortOrder;

    public static BakeryCategoryDto from(BakeryCategory e) {
        BakeryCategoryDto dto = new BakeryCategoryDto();
        dto.id = e.getId();
        dto.slug = e.getSlug();
        dto.label = e.getLabel();
        dto.sortOrder = e.getSortOrder();
        return dto;
    }

    public Long getId() { return id; }
    public String getSlug() { return slug; }
    public String getLabel() { return label; }
    public int getSortOrder() { return sortOrder; }
}
