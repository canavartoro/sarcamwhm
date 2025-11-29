package com.uyumsoft.sarcamwhm.models;

public class ItemLotModel {
    private int LOT_ID;
    private String LOT_CODE;
    private String DESCRIPTION;
    private String ITEM_NAME;
    private int ITEM_ID;
    private String ITEM_CODE;
    private String BARCODE;

    public ItemLotModel() {
    }

    public int getITEM_ID() {
        return ITEM_ID;
    }

    public int getLOT_ID() {
        return LOT_ID;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }

    public String getBARCODE() {
        return BARCODE;
    }

    public String getITEM_NAME() {
        return ITEM_NAME;
    }

    public String getITEM_CODE() {
        return ITEM_CODE;
    }

    public String getLOT_CODE() {
        return LOT_CODE;
    }

    public void setBARCODE(String s) {
        this.BARCODE = s;
    }

    public void setDESCRIPTION(String s) {
        this.DESCRIPTION = s;
    }

    public void setITEM_CODE(String s) {
        this.ITEM_CODE = s;
    }

    public void setITEM_ID(int i) {
        this.ITEM_ID = i;
    }

    public void setITEM_NAME(String s) {
        this.ITEM_NAME = s;
    }

    public void setLOT_CODE(String s) {
        this.LOT_CODE = s;
    }

    public void setLOT_ID(int i) {
        this.LOT_ID = i;
    }
}
