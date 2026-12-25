package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.BakeryCategoryDto;
import com.growthmul.app.lawnmover_fs.dto.BakeryCategoryRequest;
import com.growthmul.app.lawnmover_fs.entity.BakeryCategory;
import com.growthmul.app.lawnmover_fs.entity.Company;
import com.growthmul.app.lawnmover_fs.repository.BakeryCategoryRepository;
import com.growthmul.app.lawnmover_fs.repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class BakeryCategoryService {

    private static final List<String[]> DEFAULT_CATEGORIES = List.of(
            new String[]{"slices", "Cake Slices & Petit Gâteaux"},
            new String[]{"pastries", "Morning Pastries"},
            new String[]{"cupcakes", "Cupcakes & Macarons"},
            new String[]{"seasonal", "Winter & Holiday"},
            new String[]{"drinks", "Coffee & Botanical Teas"}
    );

    @Autowired private BakeryCategoryRepository categoryRepo;
    @Autowired private CompanyRepo companyRepo;
    @Autowired private PublicTenantResolver tenantResolver;

    // ───────────────────────── PUBLIC (Storefront) ───────────────────────── //

    @Transactional
    public List<BakeryCategoryDto> getPublicCategories(String origin) {
        Company company = tenantResolver.resolve(origin);
        return fetchOrSeed(company).stream().map(BakeryCategoryDto::from).toList();
    }

    // ───────────────────────── ADMIN (JWT-scoped) ───────────────────────── //

    @Transactional
    public List<BakeryCategoryDto> getAdminCategories(Long companyId) {
        Company company = companyRepo.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));
        return fetchOrSeed(company).stream().map(BakeryCategoryDto::from).toList();
    }

    @Transactional
    public BakeryCategoryDto addCategory(Long companyId, BakeryCategoryRequest req) {
        if (req == null || req.getLabel() == null || req.getLabel().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category name is required");
        }
        Company company = companyRepo.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));

        List<BakeryCategory> existing = fetchOrSeed(company);
        String label = req.getLabel().trim();
        String baseSlug = slugify(req.getSlug() != null && !req.getSlug().isBlank() ? req.getSlug() : label);

        // Make sure slug is unique for this tenant
        String slug = baseSlug;
        int suffix = 2;
        while (categoryRepo.findByCompanyIdAndSlug(companyId, slug).isPresent()) {
            slug = baseSlug + "-" + suffix++;
        }

        int nextSort = existing.stream().mapToInt(BakeryCategory::getSortOrder).max().orElse(0) + 1;
        BakeryCategory entity = new BakeryCategory();
        entity.setCompany(company);
        entity.setSlug(slug);
        entity.setLabel(label);
        entity.setSortOrder(nextSort);
        return BakeryCategoryDto.from(categoryRepo.save(entity));
    }

    @Transactional
    public void deleteCategory(Long companyId, Long id) {
        BakeryCategory entity = categoryRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
        if (!entity.getCompany().getId().equals(companyId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your category");
        }
        if (categoryRepo.countByCompanyId(companyId) <= 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Keep at least one category in the menu");
        }
        categoryRepo.delete(entity);
    }

    private List<BakeryCategory> fetchOrSeed(Company company) {
        List<BakeryCategory> existing = categoryRepo.findByCompanyIdOrderBySortOrderAscIdAsc(company.getId());
        if (!existing.isEmpty()) return existing;

        List<BakeryCategory> seeded = new ArrayList<>();
        int idx = 1;
        for (String[] pair : DEFAULT_CATEGORIES) {
            BakeryCategory cat = new BakeryCategory();
            cat.setCompany(company);
            cat.setSlug(pair[0]);
            cat.setLabel(pair[1]);
            cat.setSortOrder(idx++);
            seeded.add(cat);
        }
        return categoryRepo.saveAll(seeded);
    }

    private String slugify(String input) {
        String s = input.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
        return s.isEmpty() ? "category" : s;
    }
}
