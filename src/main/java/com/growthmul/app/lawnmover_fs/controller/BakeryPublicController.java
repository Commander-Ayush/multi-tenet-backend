package com.growthmul.app.lawnmover_fs.controller;

import com.growthmul.app.lawnmover_fs.dto.*;
import com.growthmul.app.lawnmover_fs.service.BakeryBusinessService;
import com.growthmul.app.lawnmover_fs.service.BakeryCategoryService;
import com.growthmul.app.lawnmover_fs.service.BakeryMenuService;
import com.growthmul.app.lawnmover_fs.service.BakeryOrderService;
import com.growthmul.app.lawnmover_fs.service.BakerySettingsService;
import com.growthmul.app.lawnmover_fs.service.NewsletterSubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Public storefront endpoints for bakery tenants.
 * Resolves the active business strictly from the browser's Origin header
 * via PublicTenantResolver — identical to how security/lawn storefronts work.
 */
@RestController
public class BakeryPublicController {

    @Autowired private BakeryMenuService menuService;
    @Autowired private BakeryCategoryService categoryService;
    @Autowired private BakeryOrderService orderService;
    @Autowired private BakeryBusinessService businessService;
    @Autowired private BakerySettingsService settingsService;
    @Autowired private NewsletterSubscriberService subscriberService;

    @GetMapping("/bakery/settings")
    public BakerySettingsDto getSettings(
            @RequestHeader(value = "Origin", required = false) String origin) {
        return settingsService.getPublicSettings(origin);
    }

    @GetMapping("/bakery/categories")
    public List<BakeryCategoryDto> getCategories(
            @RequestHeader(value = "Origin", required = false) String origin) {
        return categoryService.getPublicCategories(origin);
    }

    @GetMapping("/bakery/menu")
    public List<BakeryMenuItemDto> getMenu(
            @RequestHeader(value = "Origin", required = false) String origin) {
        return menuService.getPublicMenu(origin);
    }

    @PostMapping("/bakery/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public BakeryOrderDto submitOrder(
            @RequestHeader(value = "Origin", required = false) String origin,
            @RequestBody BakeryOrderSubmitRequest req) {
        return orderService.submitOrder(origin, req);
    }

    @GetMapping("/bakery/business")
    public BakeryBusinessDto getBusinessInfo(
            @RequestHeader(value = "Origin", required = false) String origin) {
        return businessService.getPublicBusiness(origin);
    }

    @PostMapping("/subscribers")
    @ResponseStatus(HttpStatus.CREATED)
    public void subscribe(
            @RequestHeader(value = "Origin", required = false) String origin,
            @RequestBody SubscriberRequest req) {
        subscriberService.subscribe(origin, req != null ? req.getEmail() : null);
    }
}
