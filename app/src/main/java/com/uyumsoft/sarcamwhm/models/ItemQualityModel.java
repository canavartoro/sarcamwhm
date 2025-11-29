package com.uyumsoft.sarcamwhm.models;

public class ItemQualityModel {
    private int QUALITY_ID;
    private String QUALITY_CODE;
    private String DESCRIPTION;
    private String DESCRIPTION2;


    public ItemQualityModel(int qUALITY_ID, String qUALITY_CODE, String dESCRIPTION, String dESCRIPTION2) {
        this.QUALITY_ID = qUALITY_ID;
        this.QUALITY_CODE = qUALITY_CODE;
        this.DESCRIPTION = dESCRIPTION;
        this.DESCRIPTION2 = dESCRIPTION2;
    }

    public int getQUALITY_ID() {
        return QUALITY_ID;
    }

    public void setQUALITY_ID(int i) {
        this.QUALITY_ID = i;
    }

    public String getQUALITY_CODE() {
        return QUALITY_CODE;
    }

    public void setQUALITY_CODE(String s) {
        this.QUALITY_CODE = s;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }

    public void setDESCRIPTION(String s) {
        this.DESCRIPTION = s;
    }
}
