package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.BakeryMenuItemDto;
import com.growthmul.app.lawnmover_fs.dto.BakeryMenuItemRequest;
import com.growthmul.app.lawnmover_fs.dto.BakerySizeDto;
import com.growthmul.app.lawnmover_fs.entity.BakeryCategory;
import com.growthmul.app.lawnmover_fs.entity.BakeryMenuItem;
import com.growthmul.app.lawnmover_fs.entity.BakeryMenuSize;
import com.growthmul.app.lawnmover_fs.entity.Company;
import com.growthmul.app.lawnmover_fs.repository.BakeryCategoryRepository;
import com.growthmul.app.lawnmover_fs.repository.BakeryMenuItemRepository;
import com.growthmul.app.lawnmover_fs.repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
public class BakeryMenuService {

    private static final Map<String, String> CATEGORY_LABELS = Map.of(
            "slices", "Cake Slices & Petit Gâteaux",
            "pastries", "Morning Pastries",
            "cupcakes", "Cupcakes & Macarons",
            "seasonal", "Winter & Holiday",
            "drinks", "Coffee & Botanical Teas"
    );

    @Autowired private BakeryMenuItemRepository menuRepo;
    @Autowired private BakeryCategoryRepository categoryRepo;
    @Autowired private CompanyRepo companyRepo;
    @Autowired private PublicTenantResolver tenantResolver;

    // ───────────────────────── PUBLIC (Storefront) ───────────────────────── //

    public List<BakeryMenuItemDto> getPublicMenu(String origin) {
        Company company = tenantResolver.resolve(origin);
        return menuRepo.findByCompanyIdAndAvailableTrueOrderBySortOrderAscIdAsc(company.getId())
                .stream().map(BakeryMenuItemDto::from).toList();
    }

    // ───────────────────────── ADMIN (JWT-scoped) ───────────────────────── //

    public List<BakeryMenuItemDto> getAdminMenu(Long companyId) {
        return menuRepo.findByCompanyIdOrderBySortOrderAscIdAsc(companyId)
                .stream().map(BakeryMenuItemDto::from).toList();
    }

    @Transactional
    public BakeryMenuItemDto addItem(Long companyId, BakeryMenuItemRequest req) {
        validateRequest(req);
        Company company = companyRepo.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));

        BakeryMenuItem entity = new BakeryMenuItem();
        entity.setCompany(company);
        applyRequest(entity, req);
        return BakeryMenuItemDto.from(menuRepo.save(entity));
    }

    @Transactional
    public BakeryMenuItemDto editItem(Long companyId, Long id, BakeryMenuItemRequest req) {
        validateRequest(req);
        BakeryMenuItem entity = ownedOrThrow(companyId, id);
        applyRequest(entity, req);
        return BakeryMenuItemDto.from(menuRepo.save(entity));
    }

    @Transactional
    public BakeryMenuItemDto updateStock(Long companyId, Long id, Integer value, boolean isAbsolute) {
        BakeryMenuItem entity = ownedOrThrow(companyId, id);
        if (isAbsolute) {
            entity.setStock(value == null ? null : Math.max(0, value));
        } else {
            int current = entity.getStock() != null ? entity.getStock() : 0;
            int delta = value != null ? value : 0;
            entity.setStock(Math.max(0, current + delta));
        }
        return BakeryMenuItemDto.from(menuRepo.save(entity));
    }

    @Transactional
    public BakeryMenuItemDto updateAvailability(Long companyId, Long id, boolean available) {
        BakeryMenuItem entity = ownedOrThrow(companyId, id);
        entity.setAvailable(available);
        return BakeryMenuItemDto.from(menuRepo.save(entity));
    }

    @Transactional
    public void deleteItem(Long companyId, Long id) {
        BakeryMenuItem entity = ownedOrThrow(companyId, id);
        menuRepo.delete(entity);
    }

    private void validateRequest(BakeryMenuItemRequest req) {
        if (req.getName() == null || req.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Item name is required");
        }
        if (req.getCategory() == null || req.getCategory().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category is required");
        }
    }

    private void applyRequest(BakeryMenuItem entity, BakeryMenuItemRequest req) {
        String cat = req.getCategory().trim().toLowerCase();
        entity.setCategory(cat);
        String resolvedLabel = null;
        if (req.getCategoryLabel() != null && !req.getCategoryLabel().isBlank()) {
            resolvedLabel = req.getCategoryLabel().trim();
        } else if (entity.getCompany() != null && entity.getCompany().getId() != null) {
            resolvedLabel = categoryRepo.findByCompanyIdAndSlug(entity.getCompany().getId(), cat)
                    .map(BakeryCategory::getLabel)
                    .orElse(null);
        }
        entity.setCategoryLabel(
                resolvedLabel != null ? resolvedLabel : CATEGORY_LABELS.getOrDefault(cat, "Daily Patisserie Menu")
        );
        entity.setName(req.getName().trim());
        entity.setDescription(req.getDesc() != null ? req.getDesc().trim() : "");
        int basePrice = req.getPrice() != null ? Math.max(0, req.getPrice()) : 0;
        entity.setPrice(basePrice);
        entity.setWholePrice(req.getWholePrice());

        if (req.getTags() != null) {
            String joined = req.getTags().stream()
                    .filter(t -> t != null && !t.isBlank())
                    .map(String::trim)
                    .reduce((a, b) -> a + "," + b)
                    .orElse("");
            entity.setDietaryTags(joined);
        }

        // Cloudinary secure_url (or local fallback) persisted directly as string
        entity.setImage(req.getImage() != null ? req.getImage().trim() : "");

        if (Boolean.TRUE.equals(req.getStockNotDecided()) || req.getStock() == null) {
            entity.setStock(null);
        } else {
            entity.setStock(Math.max(0, req.getStock()));
        }
        if (req.getAvailable() != null) {
            entity.setAvailable(req.getAvailable());
        }
        if (req.getFeaturedIn4x4() != null) {
            entity.setFeaturedIn4x4(req.getFeaturedIn4x4());
        }
        boolean isSeasonal = Boolean.TRUE.equals(req.getSeasonalCake());
        entity.setSeasonalCake(isSeasonal);
        if (isSeasonal) {
            String rawType = req.getSeasonalType() != null ? req.getSeasonalType().trim().toLowerCase() : "floral";
            if (!rawType.equals("floral") && !rawType.equals("nutty") && !rawType.equals("celebration")) {
                rawType = "floral";
            }
            entity.setSeasonalType(rawType);
            entity.setServings(req.getServings() != null && !req.getServings().isBlank()
                    ? req.getServings().trim()
                    : "Serves 8–10");
            entity.setBadgeText(req.getBadgeText() != null && !req.getBadgeText().isBlank()
                    ? req.getBadgeText().trim()
                    : "Seasonal");
        } else {
            entity.setSeasonalType(null);
            entity.setServings(null);
            entity.setBadgeText(null);
        }
        if (req.getSortOrder() != null) {
            entity.setSortOrder(req.getSortOrder());
        }

        // Replace child sizes cleanly
        entity.getSizes().clear();
        if (req.getSizes() != null && !req.getSizes().isEmpty()) {
            int idx = 0;
            for (BakerySizeDto sDto : req.getSizes()) {
                if (sDto.getLabel() == null || sDto.getLabel().isBlank()) continue;
                BakeryMenuSize sz = new BakeryMenuSize();
                sz.setLabel(sDto.getLabel().trim());
                sz.setPrice(sDto.getPrice() != null ? Math.max(0, sDto.getPrice()) : basePrice);
                sz.setSortOrder(idx++);
                sz.setMenuItem(entity);
                entity.getSizes().add(sz);
            }
        }
        if (entity.getSizes().isEmpty()) {
            BakeryMenuSize def = new BakeryMenuSize();
            def.setLabel("Standard");
            def.setPrice(basePrice);
            def.setSortOrder(0);
            def.setMenuItem(entity);
            entity.getSizes().add(def);
        }
    }

    private BakeryMenuItem ownedOrThrow(Long companyId, Long id) {
        BakeryMenuItem entity = menuRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Menu item not found"));
        if (!entity.getCompany().getId().equals(companyId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your menu item");
        }
        return entity;
    }
}
