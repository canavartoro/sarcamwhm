package com.uyumsoft.sarcamwhm.models;

public class AssetLocationModel {

    public int ASSET_LOCATION_ID;
    public String LOCATION_CODE ;
    public String LOCATION_NAME;
    public String BARCODE_NO;
    public float LOCATION_SIZE;
    public int EMPLOYEES_NUMBER;
    public int REGISTER_ID;

    public AssetLocationModel() {}

    public int getASSET_LOCATION_ID() {
        return ASSET_LOCATION_ID;
    }

    public void setASSET_LOCATION_ID(int i) {
        this.ASSET_LOCATION_ID = i;
    }

    public String getLOCATION_CODE() {
        return LOCATION_CODE;
    }

    public void setLOCATION_CODE(String s) {
        this.LOCATION_CODE = s;
    }

    public String getLOCATION_NAME() {
        return LOCATION_NAME;
    }

    public void setLOCATION_NAME(String s) {
        this.LOCATION_NAME = s;
    }

    public String getBARCODE_NO() {
        return BARCODE_NO;
    }

    public void setBARCODE_NO(String s) {
        this.BARCODE_NO = s;
    }

    public float getLOCATION_SIZE() {
        return LOCATION_SIZE;
    }

    public void setLOCATION_SIZE(float f) {
        this.LOCATION_SIZE = f;
    }

    public int getEMPLOYEES_NUMBER() {
        return EMPLOYEES_NUMBER;
    }

    public void setEMPLOYEES_NUMBER(int i) {
        this.EMPLOYEES_NUMBER = i;
    }

    public int getREGISTER_ID() {
        return REGISTER_ID;
    }

    public void setREGISTER_ID(int i) {
        this.REGISTER_ID = i;
    }
}
