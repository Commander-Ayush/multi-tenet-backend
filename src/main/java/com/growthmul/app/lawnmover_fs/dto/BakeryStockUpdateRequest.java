package com.growthmul.app.lawnmover_fs.dto;

public class BakeryStockUpdateRequest {
    // NULL with isAbsolute=true means "Not Decided"
    private Integer value;
    private boolean isAbsolute;

    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }
    public boolean isAbsolute() { return isAbsolute; }
    public void setAbsolute(boolean absolute) { isAbsolute = absolute; }
}
