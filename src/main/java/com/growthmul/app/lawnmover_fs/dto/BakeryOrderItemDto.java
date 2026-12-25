package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.BakeryOrderItem;

public class BakeryOrderItemDto {
    private Long id;
    private Long menuItemId;
    private String name;
    private String sizeLabel;
    private int qty;
    private Integer price;

    public BakeryOrderItemDto() {}

    public static BakeryOrderItemDto from(BakeryOrderItem e) {
        BakeryOrderItemDto dto = new BakeryOrderItemDto();
        dto.id = e.getId();
        dto.menuItemId = e.getMenuItem() != null ? e.getMenuItem().getId() : null;
        dto.name = e.getItemName();
        dto.sizeLabel = e.getSizeLabel();
        dto.qty = e.getQuantity();
        dto.price = e.getUnitPrice();
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMenuItemId() { return menuItemId; }
    public void setMenuItemId(Long menuItemId) { this.menuItemId = menuItemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSizeLabel() { return sizeLabel; }
    public void setSizeLabel(String sizeLabel) { this.sizeLabel = sizeLabel; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
}
