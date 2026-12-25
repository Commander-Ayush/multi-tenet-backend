package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.BakeryBusinessDto;
import com.growthmul.app.lawnmover_fs.dto.BakeryBusinessRequest;
import com.growthmul.app.lawnmover_fs.entity.Company;
import com.growthmul.app.lawnmover_fs.repository.BakeryMenuItemRepository;
import com.growthmul.app.lawnmover_fs.repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BakeryBusinessService {

    @Autowired private CompanyRepo companyRepo;
    @Autowired private BakeryMenuItemRepository menuRepo;
    @Autowired private PublicTenantResolver tenantResolver;

    public BakeryBusinessDto getPublicBusiness(String origin) {
        Company company = tenantResolver.resolve(origin);
        long seasonalCount = menuRepo.countByCompanyIdAndAvailableTrueAndSeasonalCakeTrue(company.getId());
        return BakeryBusinessDto.from(company, seasonalCount);
    }

    public BakeryBusinessDto getAdminBusiness(Long companyId) {
        Company company = companyOrThrow(companyId);
        long seasonalCount = menuRepo.countByCompanyIdAndAvailableTrueAndSeasonalCakeTrue(companyId);
        return BakeryBusinessDto.from(company, seasonalCount);
    }

    @Transactional
    public BakeryBusinessDto saveAdminBusiness(Long companyId, BakeryBusinessRequest req) {
        Company c = companyOrThrow(companyId);
        if (req.getPromoEnabled() != null) c.setPromoEnabled(req.getPromoEnabled());
        c.setPromoText(req.getPromoText());
        c.setAboutText(req.getAboutSubtitle());
        c.setPhone(req.getPhone());
        c.setEmail(req.getEmail());
        c.setInstagram(req.getInstagram());
        c.setAddress(req.getAddressLine1());
        c.setAddressLine2(req.getAddressLine2());
        c.setWeekdayHours(req.getWeekdayHours());
        c.setWeekendHours(req.getWeekendHours());
        c.setClosedNote(req.getClosedNote());
        if (req.getDeliveryFee() != null) c.setDeliveryFee(Math.max(0, req.getDeliveryFee()));
        if (req.getLeadTimeHours() != null) c.setLeadTimeHours(Math.max(0, req.getLeadTimeHours()));

        companyRepo.save(c);
        long seasonalCount = menuRepo.countByCompanyIdAndAvailableTrueAndSeasonalCakeTrue(companyId);
        return BakeryBusinessDto.from(c, seasonalCount);
    }

    private Company companyOrThrow(Long companyId) {
        return companyRepo.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));
    }
}
