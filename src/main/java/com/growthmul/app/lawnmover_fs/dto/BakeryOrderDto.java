package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.BakeryOrder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class BakeryOrderDto {
    private Long id;
    private String orderCode;
    private String type;
    private String customerName;
    private String email;
    private String phone;
    private LocalDate eventDate;
    private LocalDateTime submittedAt;
    private String status;
    private Integer total;
    private String notes;
    private List<BakeryOrderItemDto> items;

    public static BakeryOrderDto from(BakeryOrder e) {
        BakeryOrderDto dto = new BakeryOrderDto();
        dto.id = e.getId();
        dto.orderCode = e.getOrderCode() != null ? e.getOrderCode() : "CC-" + (1000 + e.getId());
        dto.type = e.getOrderType();
        dto.customerName = e.getCustomerName();
        dto.email = e.getEmail();
        dto.phone = e.getPhone();
        dto.eventDate = e.getEventDate();
        dto.submittedAt = e.getSubmittedAt();
        dto.status = e.getStatus();
        dto.total = e.getTotal();
        dto.notes = e.getNotes();
        dto.items = e.getItems() != null
                ? e.getItems().stream().map(BakeryOrderItemDto::from).toList()
                : Collections.emptyList();
        return dto;
    }

    public Long getId() { return id; }
    public String getOrderCode() { return orderCode; }
    public String getType() { return type; }
    public String getCustomerName() { return customerName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LocalDate getEventDate() { return eventDate; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public String getStatus() { return status; }
    public Integer getTotal() { return total; }
    public String getNotes() { return notes; }
    public List<BakeryOrderItemDto> getItems() { return items; }
}
