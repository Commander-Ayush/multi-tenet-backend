package com.growthmul.app.lawnmover_fs.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bakery_menu_items")
@Data
public class BakeryMenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One of: slices, pastries, cupcakes, seasonal, drinks
    @Column(nullable = false)
    private String category;

    private String categoryLabel;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    // Starting / base price in whole dollars (e.g., 10)
    private Integer price = 0;

    // Optional whole-cake reference price shown in inventory
    private Integer wholePrice;

    // Comma-separated dietary tags, e.g. "GF,NF,V"
    private String dietaryTags;

    // Cloudinary secure_url (uploaded unsigned straight from admin browser)
    // or fallback studio asset path — backend stores the URL string only.
    @Column(length = 1000)
    private String image;

    // Nullable daily stock count: NULL means "Not Decided" (made-to-order / untracked)
    @Column(nullable = true)
    private Integer stock;

    private boolean available = true;

    private boolean featuredIn4x4 = false;

    // Optional seasonal signature cake showcase fields.
    // When a tenant has zero available items with seasonalCake = true,
    // the storefront hides the seasonal cakes section automatically.
    private boolean seasonalCake = false;

    // One of: "floral" (Floral & Fruit), "nutty" (Nutty & Rich), "celebration" (Celebration)
    private String seasonalType;

    private String servings;

    private String badgeText;

    private int sortOrder = 0;

    @OneToMany(mappedBy = "menuItem", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("sortOrder ASC, id ASC")
    private List<BakeryMenuSize> sizes = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
