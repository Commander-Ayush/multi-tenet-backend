package com.growthmul.app.lawnmover_fs.dto;

import com.growthmul.app.lawnmover_fs.entity.BakerySettings;

public class BakerySettingsDto {
    private String cateringJson;
    private String customCakeJson;
    private String faqsJson;
    private String socialsJson;
    private String cakeBoxJson;

    public static BakerySettingsDto from(BakerySettings e) {
        BakerySettingsDto dto = new BakerySettingsDto();
        if (e != null) {
            dto.cateringJson = e.getCateringJson();
            dto.customCakeJson = e.getCustomCakeJson();
            dto.faqsJson = e.getFaqsJson();
            dto.socialsJson = e.getSocialsJson();
            dto.cakeBoxJson = e.getCakeBoxJson();
        }
        return dto;
    }

    public String getCateringJson() { return cateringJson; }
    public void setCateringJson(String cateringJson) { this.cateringJson = cateringJson; }
    public String getCustomCakeJson() { return customCakeJson; }
    public void setCustomCakeJson(String customCakeJson) { this.customCakeJson = customCakeJson; }
    public String getFaqsJson() { return faqsJson; }
    public void setFaqsJson(String faqsJson) { this.faqsJson = faqsJson; }
    public String getSocialsJson() { return socialsJson; }
    public void setSocialsJson(String socialsJson) { this.socialsJson = socialsJson; }
    public String getCakeBoxJson() { return cakeBoxJson; }
    public void setCakeBoxJson(String cakeBoxJson) { this.cakeBoxJson = cakeBoxJson; }
}
