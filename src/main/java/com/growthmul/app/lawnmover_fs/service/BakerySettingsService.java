package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.BakerySettingsDto;
import com.growthmul.app.lawnmover_fs.entity.BakerySettings;
import com.growthmul.app.lawnmover_fs.entity.Company;
import com.growthmul.app.lawnmover_fs.repository.BakerySettingsRepository;
import com.growthmul.app.lawnmover_fs.repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BakerySettingsService {

    @Autowired private BakerySettingsRepository settingsRepo;
    @Autowired private CompanyRepo companyRepo;
    @Autowired private PublicTenantResolver tenantResolver;

    public BakerySettingsDto getPublicSettings(String origin) {
        Company company = tenantResolver.resolve(origin);
        return BakerySettingsDto.from(settingsRepo.findByCompanyId(company.getId()).orElse(null));
    }

    public BakerySettingsDto getAdminSettings(Long companyId) {
        return BakerySettingsDto.from(settingsRepo.findByCompanyId(companyId).orElse(null));
    }

    @Transactional
    public BakerySettingsDto saveAdminSettings(Long companyId, BakerySettingsDto req) {
        Company company = companyRepo.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));

        BakerySettings entity = settingsRepo.findByCompanyId(companyId).orElseGet(() -> {
            BakerySettings s = new BakerySettings();
            s.setCompany(company);
            return s;
        });

        // Partial-update safe: each Admin page can save its own section without overwriting others
        if (req.getCateringJson() != null) entity.setCateringJson(req.getCateringJson());
        if (req.getCustomCakeJson() != null) entity.setCustomCakeJson(req.getCustomCakeJson());
        if (req.getFaqsJson() != null) entity.setFaqsJson(req.getFaqsJson());
        if (req.getSocialsJson() != null) entity.setSocialsJson(req.getSocialsJson());
        if (req.getCakeBoxJson() != null) entity.setCakeBoxJson(req.getCakeBoxJson());

        return BakerySettingsDto.from(settingsRepo.save(entity));
    }
}
