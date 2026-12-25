package com.growthmul.app.lawnmover_fs.repository;

import com.growthmul.app.lawnmover_fs.entity.BakeryMenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BakeryMenuItemRepository extends JpaRepository<BakeryMenuItem, Long> {
    List<BakeryMenuItem> findByCompanyIdOrderBySortOrderAscIdAsc(Long companyId);
    List<BakeryMenuItem> findByCompanyIdAndAvailableTrueOrderBySortOrderAscIdAsc(Long companyId);
    long countByCompanyIdAndAvailableTrueAndSeasonalCakeTrue(Long companyId);
}
