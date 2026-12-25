package com.growthmul.app.lawnmover_fs.entity;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Per-tenant storefront configuration for bakery clients:
 * Catering & Wholesale, Custom Cake Builder options, FAQs, Social Media links,
 * and Cake Box checkout offers/taxes/complimentary extras.
 * Stored in its own table so non-bakery tenants (Secure-Vista / LawnMover) stay untouched.
 */
@Entity
@Table(name = "bakery_settings")
@Data
public class BakerySettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false, unique = true)
    private Company company;

    @Column(columnDefinition = "LONGTEXT")
    private String cateringJson;

    @Column(columnDefinition = "LONGTEXT")
    private String customCakeJson;

    @Column(columnDefinition = "LONGTEXT")
    private String faqsJson;

    @Column(columnDefinition = "LONGTEXT")
    private String socialsJson;

    @Column(columnDefinition = "LONGTEXT")
    private String cakeBoxJson;
}
