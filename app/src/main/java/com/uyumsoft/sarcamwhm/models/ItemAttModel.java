package com.uyumsoft.sarcamwhm.models;

public class ItemAttModel {

    private int ITEM_ATTRIBUTE_ID;
    private String ITEM_ATTRIBUTE_CODE;
    private String DESCRIPTION;
    private int ATTRIBUTE_GRP;

    public ItemAttModel(int iTEMATTRIBUTEID, String iTEMATTRIBUTECODE,String descrıptıon,int aTTRIBUTE_GRP) {
        this.ITEM_ATTRIBUTE_ID = iTEMATTRIBUTEID;
        this.ITEM_ATTRIBUTE_CODE = iTEMATTRIBUTECODE;
        this.DESCRIPTION = descrıptıon;
        this.setATTRIBUTE_GRP(aTTRIBUTE_GRP);
    }

    public int getITEM_ATTRIBUTE_ID() {
        return this.ITEM_ATTRIBUTE_ID;
    }

    public void setITEM_ATTRIBUTE_ID(int i) {
        this.ITEM_ATTRIBUTE_ID = i;
    }

    public String getITEM_ATTRIBUTE_CODE() {
        return ITEM_ATTRIBUTE_CODE;
    }

    public void setITEM_ATTRIBUTE_CODE(String s) {
        this.ITEM_ATTRIBUTE_CODE = s;
    }


    public int getATTRIBUTE_GRP() {
        return ATTRIBUTE_GRP;
    }

    public void setATTRIBUTE_GRP(int i) {
        this.ATTRIBUTE_GRP = i;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }

    public void setDESCRIPTION(String s) {
        this.DESCRIPTION = s;
    }
}
