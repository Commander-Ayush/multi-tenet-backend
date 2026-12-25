package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.BakeryMenuSize;

public class BakerySizeDto {
    private String label;
    private Integer price;

    public BakerySizeDto() {}

    public BakerySizeDto(String label, Integer price) {
        this.label = label;
        this.price = price;
    }

    public static BakerySizeDto from(BakeryMenuSize s) {
        return new BakerySizeDto(s.getLabel(), s.getPrice());
    }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
}
