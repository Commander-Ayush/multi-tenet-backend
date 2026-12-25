package com.growthmul.app.lawnmover_fs.dto;

import java.time.LocalDate;
import java.util.List;

public class BakeryOrderSubmitRequest {
    private String type; // "Cake Box" | "Custom Cake" | "Catering / B2B"
    private String customerName;
    private String email;
    private String phone;
    private LocalDate eventDate;
    private Integer total;
    private String notes;
    private List<BakeryOrderItemDto> items;

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }
    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public List<BakeryOrderItemDto> getItems() { return items; }
    public void setItems(List<BakeryOrderItemDto> items) { this.items = items; }
}
