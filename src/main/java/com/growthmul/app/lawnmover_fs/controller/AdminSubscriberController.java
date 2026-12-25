package com.growthmul.app.lawnmover_fs.controller;

import com.growthmul.app.lawnmover_fs.dto.SubscriberDto;
import com.growthmul.app.lawnmover_fs.security.CurrentAdmin;
import com.growthmul.app.lawnmover_fs.service.NewsletterSubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/subscribers")
public class AdminSubscriberController {

    @Autowired private NewsletterSubscriberService subscriberService;

    @GetMapping
    public List<SubscriberDto> getAll() {
        return subscriberService.getSubscribers(CurrentAdmin.companyId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        subscriberService.deleteSubscriber(CurrentAdmin.companyId(), id);
    }
}
