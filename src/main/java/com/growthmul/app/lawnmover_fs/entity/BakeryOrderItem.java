package com.growthmul.app.lawnmover_fs.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bakery_order_items")
@Data
public class BakeryOrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Snapshotted at order time so historical orders remain intact if
    // the menu item is later edited or deleted.
    @Column(nullable = false)
    private String itemName;

    private String sizeLabel;

    private int quantity = 1;

    private Integer unitPrice = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private BakeryOrder order;

    // Nullable: custom cakes / catering / deleted items don't require a FK.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_item_id")
    private BakeryMenuItem menuItem;
}
