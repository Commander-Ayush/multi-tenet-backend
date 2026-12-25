package com.growthmul.app.lawnmover_fs.repository;

import com.growthmul.app.lawnmover_fs.entity.NewsletterSubscriber;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NewsletterSubscriberRepository extends JpaRepository<NewsletterSubscriber, Long> {
    List<NewsletterSubscriber> findByCompanyIdOrderByJoinedAtDesc(Long companyId);
    boolean existsByCompanyIdAndEmailIgnoreCase(Long companyId, String email);
    long countByCompanyId(Long companyId);
}
