package com.uyumsoft.sarcamwhm.rest;

public class ItemSubQuality {
    public ItemSubQuality() {
    }

    private int SubQualityId = 0; //Alt Kalite Id
    private String SubQualityCode = ""; //Alt Kalite Kod

    public int getSubQualityId() {
        return SubQualityId;
    }

    public void setSubQualityId(int subQualityId) {
        SubQualityId = subQualityId;
    }

    public String getSubQualityCode() {
        return SubQualityCode;
    }

    public void setSubQualityCode(String subQualityCode) {
        SubQualityCode = subQualityCode;
    }
}
