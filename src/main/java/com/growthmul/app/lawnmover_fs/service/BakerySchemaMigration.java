package com.growthmul.app.lawnmover_fs.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/**
 * Ensures existing MySQL databases allow NULL in bakery_menu_items.stock
 * so admins can save items with "Not Decided" daily stock without manual ALTER TABLE.
 */
@Component
public class BakerySchemaMigration implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    public BakerySchemaMigration(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        try {
            jdbcTemplate.execute("ALTER TABLE bakery_menu_items MODIFY COLUMN stock INT NULL");
        } catch (Exception ignored) {
            // Safe to ignore on fresh/H2 schemas where column is already nullable
        }
    }
}
