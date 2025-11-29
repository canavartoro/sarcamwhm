package com.uyumsoft.sarcamwhm.models;

import java.util.Date;

public class TempDocumentMModel {

    public int DOCUMENT_M_ID;
    public int DOCUMENT_TYPE;
    public int USER_ID;
    public String DOC_DATE;
    public String DOC_NO;
    public int WHOUSE_ID;
    public int WHOUSE_ID2;
    public int PROJECT_M_ID;
    public int BRANCH_ID;
    public String SERIAL_NUMBER;
    public String SORT_NO;
    public int TRANSACTION_ID;
    public int ENTITY_ID;
    public int ASSET_LOCATION_ID;
    public String NOTE_LARGE;
    public String LOCATION_CODE;
    public String LOCATION_NAME;
    public String BRANCH_NAME;
    public String WHOUSE_NAME;
    public int CO_ID;
    public String DOC_TRA_CODE;
    public String DOC_TRA_NAME;
    public int VEHICLE_ID;
    public String LICENSE_PLATE;

    public String SHIPPINGDESC1;
    public String DRIVERIDENTIFYNO;
    public String DRIVERNAME;
    public String DRIVERFAMILYNAME;
    public String DRIVERGSMNO;
    public String TRANSPORTEQUIPMENT;

    public String ISSUETIME;
    public String REGISTERNAME;
    public int DOC_NO_ID = 0;
    public Boolean COUNT_WITH_LOCATION = false;

    public TempDocumentMModel(int DOCUMENT_M_ID, int DOCUMENT_TYPE, int USER_ID, String DOC_DATE, String DOC_NO, int WHOUSE_ID, int WHOUSE_ID2,
                              int PROJECT_M_ID, int BRANCH_ID, String SERIAL_NUMBER, String SORT_NO, int TRANSACTION_ID, int ENTITY_ID,
                              int ASSET_LOCATION_ID, String NOTE_LARGE, int vEHICLE_ID, String lICENSE_PLATE, Boolean cOUNT_WITH_LOCATION) {
        this.DOCUMENT_M_ID = DOCUMENT_M_ID;
        this.DOCUMENT_TYPE = DOCUMENT_TYPE;
        this.USER_ID = USER_ID;
        this.DOC_DATE = DOC_DATE;
        this.DOC_NO = DOC_NO;
        this.WHOUSE_ID = WHOUSE_ID;
        this.WHOUSE_ID2 = WHOUSE_ID2;
        this.PROJECT_M_ID = PROJECT_M_ID;
        this.BRANCH_ID = BRANCH_ID;
        this.SERIAL_NUMBER = SERIAL_NUMBER;
        this.SORT_NO = SORT_NO;
        this.TRANSACTION_ID = TRANSACTION_ID;
        this.ENTITY_ID = ENTITY_ID;
        this.ASSET_LOCATION_ID = ASSET_LOCATION_ID;
        this.NOTE_LARGE = NOTE_LARGE;
        this.VEHICLE_ID = vEHICLE_ID;
        this.LICENSE_PLATE = lICENSE_PLATE;
        this.COUNT_WITH_LOCATION = cOUNT_WITH_LOCATION;
    }

    public int getASSET_LOCATION_ID() {
        return ASSET_LOCATION_ID;
    }

    public void setASSET_LOCATION_ID(int i) {
        this.ASSET_LOCATION_ID = i;
    }

    public String getNOTE_LARGE() {
        return NOTE_LARGE;
    }

    public void setNOTE_LARGE(String s) {
        this.NOTE_LARGE = s;
    }

    public int getENTITY_ID() {
        return ENTITY_ID;
    }

    public void setENTITY_ID(int i) {
        this.ENTITY_ID = i;
    }

    public int getDOCUMENT_M_ID() {
        return DOCUMENT_M_ID;
    }

    public void setDOCUMENT_M_ID(int i) {
        this.DOCUMENT_M_ID = i;
    }

    public int getDOCUMENT_TYPE() {
        return DOCUMENT_TYPE;
    }

    public void setDOCUMENT_TYPE(int i) {
        this.DOCUMENT_TYPE = i;
    }

    public int getUSER_ID() {
        return USER_ID;
    }

    public void setUSER_ID(int i) {
        this.USER_ID = i;
    }

    public String getDOC_DATE() {
        return DOC_DATE;
    }

    public void setDOC_DATE(String s) {
        this.DOC_DATE = s;
    }

    public String getDOC_NO() {
        return DOC_NO;
    }

    public void setDOC_NO(String s) {
        this.DOC_NO = s;
    }

    public int getWHOUSE_ID() {
        return WHOUSE_ID;
    }

    public void setWHOUSE_ID(int i) {
        this.WHOUSE_ID = i;
    }

    public int getWHOUSE_ID2() {
        return WHOUSE_ID2;
    }

    public void setWHOUSE_ID2(int i) {
        this.WHOUSE_ID2 = i;
    }

    public int getPROJECT_M_ID() {
        return PROJECT_M_ID;
    }

    public void setPROJECT_M_ID(int i) {
        this.PROJECT_M_ID = i;
    }

    public int getBRANCH_ID() {
        return BRANCH_ID;
    }

    public void setBRANCH_ID(int i) {
        this.BRANCH_ID = i;
    }

    public String getSERIAL_NUMBER() {
        return SERIAL_NUMBER;
    }

    public void setSERIAL_NUMBER(String s) {
        this.SERIAL_NUMBER = s;
    }

    public String getSORT_NO() {
        return SORT_NO;
    }

    public void setSORT_NO(String s) {
        this.SORT_NO = s;
    }

    public int getTRANSACTION_ID() {
        return TRANSACTION_ID;
    }

    public void setTRANSACTION_ID(int i) {
        this.TRANSACTION_ID = i;
    }

    public Boolean getCOUNT_WITH_LOCATION() {
        return COUNT_WITH_LOCATION;
    }

    public void setCOUNT_WITH_LOCATION(Boolean COUNT_WITH_LOCATION) {
        this.COUNT_WITH_LOCATION = COUNT_WITH_LOCATION;
    }
}
