package com.growthmul.app.lawnmover_fs.dto;

public class BakeryBusinessRequest {
    private Boolean promoEnabled;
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

    public Boolean getPromoEnabled() { return promoEnabled; }
    public void setPromoEnabled(Boolean promoEnabled) { this.promoEnabled = promoEnabled; }
    public String getPromoText() { return promoText; }
    public void setPromoText(String promoText) { this.promoText = promoText; }
    public String getAboutSubtitle() { return aboutSubtitle; }
    public void setAboutSubtitle(String aboutSubtitle) { this.aboutSubtitle = aboutSubtitle; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getInstagram() { return instagram; }
    public void setInstagram(String instagram) { this.instagram = instagram; }
    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }
    public String getWeekdayHours() { return weekdayHours; }
    public void setWeekdayHours(String weekdayHours) { this.weekdayHours = weekdayHours; }
    public String getWeekendHours() { return weekendHours; }
    public void setWeekendHours(String weekendHours) { this.weekendHours = weekendHours; }
    public String getClosedNote() { return closedNote; }
    public void setClosedNote(String closedNote) { this.closedNote = closedNote; }
    public Integer getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(Integer deliveryFee) { this.deliveryFee = deliveryFee; }
    public Integer getLeadTimeHours() { return leadTimeHours; }
    public void setLeadTimeHours(Integer leadTimeHours) { this.leadTimeHours = leadTimeHours; }
}
