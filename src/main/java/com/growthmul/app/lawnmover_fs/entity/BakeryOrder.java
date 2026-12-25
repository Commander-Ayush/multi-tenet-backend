package com.growthmul.app.lawnmover_fs.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bakery_orders")
@Data
public class BakeryOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Human-readable code such as "CC-1006"
    private String orderCode;

    // "Cake Box" | "Custom Cake" | "Catering / B2B"
    @Column(nullable = false)
    private String orderType = "Cake Box";

    @Column(nullable = false)
    private String customerName;

    private String email;
    private String phone;

    private LocalDate eventDate;

    // "pending" | "baking" | "completed"
    @Column(nullable = false)
    private String status = "pending";

    private Integer total = 0;

    @Column(length = 1500)
    private String notes;

    @CreationTimestamp
    private LocalDateTime submittedAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<BakeryOrderItem> items = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
