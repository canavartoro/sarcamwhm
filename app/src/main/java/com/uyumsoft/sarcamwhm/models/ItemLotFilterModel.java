package com.uyumsoft.sarcamwhm.models;

public class ItemLotFilterModel {
    public String LOT_CODE;
    public String DESCRIPTION;
    public int ITEM_ID;
    public String BARCODE;

    public ItemLotFilterModel(){};

    public String getLOT_CODE() {
        return LOT_CODE;
    }

    public void setLOT_CODE(String s) {
        this.LOT_CODE = s;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }

    public void setDESCRIPTION(String s) {
        this.DESCRIPTION = s;
    }

    public int getITEM_ID() {
        return ITEM_ID;
    }

    public void setITEM_ID(int i) {
        this.ITEM_ID = i;
    }

    public String getBARCODE() {
        return BARCODE;
    }

    public void setBARCODE(String s) {
        this.BARCODE = s;
    }
}
