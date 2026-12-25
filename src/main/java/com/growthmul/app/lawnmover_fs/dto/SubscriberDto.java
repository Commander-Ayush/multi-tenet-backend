package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.NewsletterSubscriber;

import java.time.LocalDateTime;

public class SubscriberDto {
    private Long id;
    private String email;
    private String joinedAt;

    public static SubscriberDto from(NewsletterSubscriber s) {
        SubscriberDto dto = new SubscriberDto();
        dto.id = s.getId();
        dto.email = s.getEmail();
        LocalDateTime ts = s.getJoinedAt();
        dto.joinedAt = ts != null ? ts.toLocalDate().toString() : "";
        return dto;
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getJoinedAt() { return joinedAt; }
}
