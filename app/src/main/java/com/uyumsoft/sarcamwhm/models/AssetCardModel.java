package com.uyumsoft.sarcamwhm.models;

public class AssetCardModel {
    public int ASSET_CARD_ID;
    public int ASSET_GNL_CARD_ID;
    public String SERIAL_NO;
    public String ASSET_GNL_CODE;
    public String ASSET_GNL_DESC;
    public int ASSET_LOCATION_ID;
    public String LOCATION_CODE;
    public String LOCATION_NAME;

    public AssetCardModel(int ASSET_CARD_ID, int ASSET_GNL_CARD_ID, String SERIAL_NO, String ASSET_GNL_CODE, String ASSET_GNL_DESC, int ASSET_LOCATION_ID, String LOCATION_CODE, String LOCATION_NAME) {

        this.ASSET_CARD_ID = ASSET_CARD_ID;
        this.ASSET_GNL_CARD_ID = ASSET_GNL_CARD_ID;
        this.SERIAL_NO = SERIAL_NO;
        this.ASSET_GNL_CODE = ASSET_GNL_CODE;
        this.ASSET_GNL_DESC = ASSET_GNL_DESC;
        this.ASSET_LOCATION_ID = ASSET_LOCATION_ID;
        this.LOCATION_CODE = LOCATION_CODE;
        this.LOCATION_NAME = LOCATION_NAME;
    }

    public int getASSET_CARD_ID() {
        return ASSET_CARD_ID;
    }

    public void setASSET_CARD_ID(int ASSET_CARD_ID) {
        this.ASSET_CARD_ID = ASSET_CARD_ID;
    }

    public String getSERIAL_NO() {
        return SERIAL_NO;
    }

    public void setSERIAL_NO(String SERIAL_NO) {
        this.SERIAL_NO = SERIAL_NO;
    }

    public String getASSET_GNL_CODE() {
        return ASSET_GNL_CODE;
    }

    public void setASSET_GNL_CODE(String ASSET_GNL_CODE) {
        this.ASSET_GNL_CODE = ASSET_GNL_CODE;
    }

    public String getASSET_GNL_DESC() {
        return ASSET_GNL_DESC;
    }

    public void setASSET_GNL_DESC(String ASSET_GNL_DESC) {
        this.ASSET_GNL_DESC = ASSET_GNL_DESC;
    }

    public int getASSET_LOCATION_ID() {
        return ASSET_LOCATION_ID;
    }

    public void setASSET_LOCATION_ID(int ASSET_LOCATION_ID) {
        this.ASSET_LOCATION_ID = ASSET_LOCATION_ID;
    }

    public String getLOCATION_CODE() {
        return LOCATION_CODE;
    }

    public void setLOCATION_CODE(String LOCATION_CODE) {
        this.LOCATION_CODE = LOCATION_CODE;
    }

    public String getLOCATION_NAME() {
        return LOCATION_NAME;
    }

    public void setLOCATION_NAME(String LOCATION_NAME) {
        this.LOCATION_NAME = LOCATION_NAME;
    }
}
