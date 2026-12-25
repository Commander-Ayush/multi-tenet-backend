package com.growthmul.app.lawnmover_fs.repository;

import com.growthmul.app.lawnmover_fs.entity.BakerySettings;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BakerySettingsRepository extends JpaRepository<BakerySettings, Long> {
    Optional<BakerySettings> findByCompanyId(Long companyId);
}
