package com.growthmul.app.lawnmover_fs.repository;

import com.growthmul.app.lawnmover_fs.entity.BakeryCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BakeryCategoryRepository extends JpaRepository<BakeryCategory, Long> {
    List<BakeryCategory> findByCompanyIdOrderBySortOrderAscIdAsc(Long companyId);
    Optional<BakeryCategory> findByCompanyIdAndSlug(Long companyId, String slug);
    boolean existsByCompanyId(Long companyId);
    long countByCompanyId(Long companyId);
}
