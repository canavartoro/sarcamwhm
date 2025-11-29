package com.uyumsoft.sarcamwhm.rest;

public class WorderInf {

    public WorderInf() {
    }

    private int WORDER_AC_OP_ID = 0;
    private int WORDER_M_ID = 0;
    private String WORDER_NO = "";
    private String ITEM_CODE = "";
    private String ITEM_NAME = "";
    private String UNIT_CODE = "";
    private Double QTY = 0d;

    public int getWORDER_AC_OP_ID() {
        return WORDER_AC_OP_ID;
    }

    public void setWORDER_AC_OP_ID(int i) {
        this.WORDER_AC_OP_ID = i;
    }

    public int getWORDER_M_ID() {
        return WORDER_M_ID;
    }

    public void setWORDER_M_ID(int i) {
        this.WORDER_M_ID = i;
    }

    public String getWORDER_NO() {
        return WORDER_NO;
    }

    public void setWORDER_NO(String s) {
        this.WORDER_NO = s;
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

    public String getUNIT_CODE() {
        return UNIT_CODE;
    }

    public void setUNIT_CODE(String s) {
        this.UNIT_CODE = s;
    }

    public Double getQTY() {
        return QTY;
    }

    public void setQTY(Double QTY) {
        this.QTY = QTY;
    }
}
