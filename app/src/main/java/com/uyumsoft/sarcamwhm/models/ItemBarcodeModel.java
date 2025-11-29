package com.uyumsoft.sarcamwhm.models;

import java.net.PortUnreachableException;

public class ItemBarcodeModel {

    public int BWH_ITEM_ID;
    public int ITEM_ID;
    public int WHOUSE_ID;
    public String ITEM_CODE;
    public String ITEM_NAME;
    public int UNIT_ID;
    public String UNIT_CODE;
    public String DESCRIPTION;
    public String WHOUSE_CODE;
    public int BARCODE_TYPE_ID;
    public String QTY;
    public String QTY_PRM;
    private String QTY_READ;
    public String BARCODE;
    public int READ_UNIT_ID;

    public int ATTRIBUTE1_ID;
    public String ATTRIBUTE1_CODE;
    public int ATTRIBUTE2_ID;
    public String ATTRIBUTE2_CODE;
    public int ATTRIBUTE3_ID;
    public String ATTRIBUTE3_CODE;
    public int QUALITY_ID;
    public String QUALITY_CODE;
    public int LOT_ID;
    public String LOT_CODE;


    public ItemBarcodeModel(int bWH_ITEM_ID, int iTEM_ID, int wHOUSE_ID, String iTEM_CODE, String iTEM_NAME,
                            int uNIT_ID, String uNIT_CODE, String dESCRIPTION, String wHOUSE_CODE,
                            int bARCODE_TYPE_ID, String qTY, String qTY_PRM, String bARCODE, int rEAD_UNIT_ID,
                            int attribute1Id, String attribute1Code,int attribute2Id, String attribute2Code, int attribute3Id, String attribute3Code,
                            int qualityId, String qualityCode, int lotId, String lotCode) {
        setBWH_ITEM_ID(bWH_ITEM_ID);
        setITEM_ID(iTEM_ID);
        setWHOUSE_ID(wHOUSE_ID);
        setITEM_CODE(iTEM_CODE);
        setITEM_NAME(iTEM_NAME);
        setUNIT_ID(uNIT_ID);
        setUNIT_CODE(uNIT_CODE);
        setDESCRIPTION(dESCRIPTION);
        setWHOUSE_CODE(wHOUSE_CODE);
        setBARCODE_TYPE_ID(bARCODE_TYPE_ID);
        setQTY(qTY);
        setQTY_PRM(qTY_PRM);
        setBARCODE(bARCODE);
        setREAD_UNIT_ID(rEAD_UNIT_ID);
        setATTRIBUTE1_ID(attribute1Id);
        setATTRIBUTE1_CODE(attribute1Code);
        setATTRIBUTE2_ID(attribute2Id);
        setATTRIBUTE2_CODE(attribute2Code);
        setATTRIBUTE3_ID(attribute3Id);
        setATTRIBUTE3_CODE(attribute3Code);
        setQUALITY_ID(qualityId);
        setQUALITY_CODE(qualityCode);
        setLOT_ID(lotId);
        setLOT_CODE(lotCode);
    }

    public int getBWH_ITEM_ID() {
        return BWH_ITEM_ID;
    }

    public void setBWH_ITEM_ID(int i) {
        this.BWH_ITEM_ID = i;
    }

    public int getITEM_ID() {
        return ITEM_ID;
    }

    public void setITEM_ID(int i) {
        this.ITEM_ID = i;
    }

    public int getWHOUSE_ID() {
        return WHOUSE_ID;
    }

    public void setWHOUSE_ID(int i) {
        this.WHOUSE_ID = i;
    }

    public String getITEM_CODE() {
        return ITEM_CODE;
    }

    public void setITEM_CODE(String s) {
        this.ITEM_CODE = s;
    }

    public String getITEM_NAME() {
        return ITEM_NAME;
    }

    public void setITEM_NAME(String s) {
        this.ITEM_NAME = s;
    }

    public int getUNIT_ID() {
        return UNIT_ID;
    }

    public void setUNIT_ID(int i) {
        this.UNIT_ID = i;
    }

    public String getUNIT_CODE() {
        return UNIT_CODE;
    }

    public void setUNIT_CODE(String s) {
        this.UNIT_CODE = s;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }

    public void setDESCRIPTION(String s) {
        this.DESCRIPTION = s;
    }

    public String getWHOUSE_CODE() {
        return WHOUSE_CODE;
    }

    public void setWHOUSE_CODE(String s) {
        this.WHOUSE_CODE = s;
    }

    public int getBARCODE_TYPE_ID() {
        return BARCODE_TYPE_ID;
    }

    public void setBARCODE_TYPE_ID(int i) {
        this.BARCODE_TYPE_ID = i;
    }

    public String getQTY() {
        return QTY;
    }

    public void setQTY(String s) {
        this.QTY = s;
    }

    public String getQTY_PRM() {
        return QTY_PRM;
    }

    public void setQTY_PRM(String s) {
        this.QTY_PRM = s;
    }

    public String getBARCODE() {
        return BARCODE;
    }

    public void setBARCODE(String s) {
        this.BARCODE = s;
    }

    public int getREAD_UNIT_ID() {
        return READ_UNIT_ID;
    }

    public void setREAD_UNIT_ID(int i) {
        this.READ_UNIT_ID = i;
    }

    public int getATTRIBUTE1_ID() {
        return ATTRIBUTE1_ID;
    }

    public void setATTRIBUTE1_ID(int i) {
        this.ATTRIBUTE1_ID = i;
    }

    public String getATTRIBUTE1_CODE() {
        return ATTRIBUTE1_CODE;
    }

    public void setATTRIBUTE1_CODE(String s) {
        this.ATTRIBUTE1_CODE = s;
    }

    public int getATTRIBUTE2_ID() {
        return ATTRIBUTE2_ID;
    }

    public void setATTRIBUTE2_ID(int i) {
        this.ATTRIBUTE2_ID = i;
    }

    public String getATTRIBUTE2_CODE() {
        return ATTRIBUTE2_CODE;
    }

    public void setATTRIBUTE2_CODE(String s) {
        this.ATTRIBUTE2_CODE = s;
    }

    public int getATTRIBUTE3_ID() {
        return ATTRIBUTE3_ID;
    }

    public void setATTRIBUTE3_ID(int i) {
        this.ATTRIBUTE3_ID = i;
    }

    public String getATTRIBUTE3_CODE() {
        return ATTRIBUTE3_CODE;
    }

    public void setATTRIBUTE3_CODE(String s) {
        this.ATTRIBUTE3_CODE = s;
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

    public int getLOT_ID() {
        return LOT_ID;
    }

    public void setLOT_ID(int i) {
        this.LOT_ID = i;
    }

    public String getLOT_CODE() {
        return LOT_CODE;
    }

    public void setLOT_CODE(String s) {
        this.LOT_CODE = s;
    }

    public String getQTY_READ() {
        return QTY_READ;
    }

    public void setQTY_READ(String s) {
        this.QTY_READ = s;
    }
}
