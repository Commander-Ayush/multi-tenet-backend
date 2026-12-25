package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.Company;

public class BakeryBusinessDto {
    private boolean promoEnabled;
    private String promoText;
    private String aboutSubtitle;
    private String phone;
    private String email;
    private String instagram;
    private String addressLine1;
    private String addressLine2;
    private String weekdayHours;
    private String weekendHours;
    private String closedNote;
    private Integer deliveryFee;
    private Integer leadTimeHours;
    private long seasonalCakeCount;

    public static BakeryBusinessDto from(Company c, long seasonalCakeCount) {
        BakeryBusinessDto dto = new BakeryBusinessDto();
        dto.promoEnabled = c.getPromoEnabled() == null || c.getPromoEnabled();
        dto.promoText = c.getPromoText();
        dto.aboutSubtitle = c.getAboutText();
        dto.phone = c.getPhone();
        dto.email = c.getEmail();
        dto.instagram = c.getInstagram();
        dto.addressLine1 = c.getAddress();
        dto.addressLine2 = c.getAddressLine2();
        dto.weekdayHours = c.getWeekdayHours();
        dto.weekendHours = c.getWeekendHours();
        dto.closedNote = c.getClosedNote();
        dto.deliveryFee = c.getDeliveryFee() != null ? c.getDeliveryFee() : 12;
        dto.leadTimeHours = c.getLeadTimeHours() != null ? c.getLeadTimeHours() : 48;
        dto.seasonalCakeCount = seasonalCakeCount;
        return dto;
    }

    public boolean isPromoEnabled() { return promoEnabled; }
    public String getPromoText() { return promoText; }
    public String getAboutSubtitle() { return aboutSubtitle; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getInstagram() { return instagram; }
    public String getAddressLine1() { return addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public String getWeekdayHours() { return weekdayHours; }
    public String getWeekendHours() { return weekendHours; }
    public String getClosedNote() { return closedNote; }
    public Integer getDeliveryFee() { return deliveryFee; }
    public Integer getLeadTimeHours() { return leadTimeHours; }
    public long getSeasonalCakeCount() { return seasonalCakeCount; }
}
