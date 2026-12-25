package com.growthmul.app.lawnmover_fs.service;

import com.growthmul.app.lawnmover_fs.dto.SubscriberDto;
import com.growthmul.app.lawnmover_fs.entity.Company;
import com.growthmul.app.lawnmover_fs.entity.NewsletterSubscriber;
import com.growthmul.app.lawnmover_fs.repository.NewsletterSubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NewsletterSubscriberService {

    @Autowired private NewsletterSubscriberRepository repo;
    @Autowired private PublicTenantResolver tenantResolver;

    @Transactional
    public void subscribe(String origin, String rawEmail) {
        Company company = tenantResolver.resolve(origin);
        String email = rawEmail != null ? rawEmail.trim().toLowerCase() : "";
        if (email.isBlank() || !email.contains("@")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Valid email is required");
        }
        if (repo.existsByCompanyIdAndEmailIgnoreCase(company.getId(), email)) {
            return; // idempotent signup
        }
        NewsletterSubscriber sub = new NewsletterSubscriber();
        sub.setEmail(email);
        sub.setCompany(company);
        repo.save(sub);
    }

    public List<SubscriberDto> getSubscribers(Long companyId) {
        return repo.findByCompanyIdOrderByJoinedAtDesc(companyId)
                .stream().map(SubscriberDto::from).toList();
    }

    @Transactional
    public void deleteSubscriber(Long companyId, Long id) {
        NewsletterSubscriber sub = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Subscriber not found"));
        if (!sub.getCompany().getId().equals(companyId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your subscriber");
        }
        repo.delete(sub);
    }
}
