package com.uyumsoft.sarcamwhm.models;

public class OrderInfo implements Cloneable {

    private int LINE_NO = 0;
    private String ITEM_CODE = "";
    private String ITEM_NAME = "";
    private int ITEM_ID = 0;
    private String WAREHOUSE_CODE = "";
    private int WAREHOUSE_ID = 0;
    private Double QTY = 0d;
    private Double READ_QTY = 0d;
    private Double SALES_TOLERANCE_MAX_SO = 0d;
    private Double QTY_MAX_SO = 0d;
    private String NOTE1 = "";
    private String QUALITY_CODE = "";
    private int QUALITY_ID = 0;
    private String LOT_CODE = "";
    private int LOT_ID = 0;
    private String COLOR_CODE = "";
    private int COLOR_ID = 0;
    private String ITEM_ATTRIBUTE1_CODE = "";
    private int ITEM_ATTRIBUTE1_ID = 0;
    private String ITEM_ATTRIBUTE2_CODE = "";
    private int ITEM_ATTRIBUTE2_ID = 0;
    private String ITEM_ATTRIBUTE3_CODE = "";
    private int ITEM_ATTRIBUTE3_ID = 0;
    private Double QTY_FREE_PRM = 0d;
    private String FREE_PRM_CODE = "";
    private int FREE_PRMM_ID = 0;
    private int REFERRAL_DTL_ID = 0;
    private int SOURCE_D_ID = 0;
    private int SOURCE_M_ID = 0;
    private String REFEREL_ORDER_CODE = "";
    private String LINE_TYPE = "";
    private Boolean CREATE_WAYBILL = false;
    private String INCOTERMS_NAME = "";
    private String PAYMENT_METHOD_DESC = "";
    private String ITEM_ADDSTRING01 = "";
    private Boolean IS_SERIALTRACK = false;

    public OrderInfo() {
    }

    public OrderInfo clone() {
        OrderInfo neworderinf = new OrderInfo();
        neworderinf.setLINE_NO(this.getLINE_NO());
        neworderinf.setITEM_CODE(this.getITEM_CODE());
        neworderinf.setITEM_NAME(this.getITEM_NAME());
        neworderinf.setITEM_ID(this.getITEM_ID());
        neworderinf.setWAREHOUSE_CODE(this.getWAREHOUSE_CODE());
        neworderinf.setWAREHOUSE_ID(this.getWAREHOUSE_ID());
        neworderinf.setQTY(this.getQTY());
        neworderinf.setREAD_QTY(this.getREAD_QTY());
        neworderinf.setSALES_TOLERANCE_MAX_SO(this.getSALES_TOLERANCE_MAX_SO());
        neworderinf.setQTY_MAX_SO(this.getQTY_MAX_SO());
        neworderinf.setNOTE1(this.getNOTE1());
        neworderinf.setQUALITY_CODE(this.getQUALITY_CODE());
        neworderinf.setQUALITY_ID(this.getQUALITY_ID());
        neworderinf.setLOT_CODE(this.getLOT_CODE());
        neworderinf.setLOT_ID(this.getLOT_ID());
        neworderinf.setCOLOR_CODE(this.getCOLOR_CODE());
        neworderinf.setCOLOR_ID(this.getCOLOR_ID());
        neworderinf.setITEM_ATTRIBUTE3_CODE(this.getITEM_ATTRIBUTE3_CODE());
        neworderinf.setITEM_ATTRIBUTE3_ID(this.getITEM_ATTRIBUTE3_ID());
        neworderinf.setITEM_ATTRIBUTE2_CODE(this.getITEM_ATTRIBUTE2_CODE());
        neworderinf.setITEM_ATTRIBUTE2_ID(this.getITEM_ATTRIBUTE2_ID());
        neworderinf.setITEM_ATTRIBUTE1_CODE(this.getITEM_ATTRIBUTE1_CODE());
        neworderinf.setITEM_ATTRIBUTE1_ID(this.getITEM_ATTRIBUTE1_ID());
        neworderinf.setQTY_FREE_PRM(this.getQTY_FREE_PRM());
        neworderinf.setFREE_PRM_CODE(this.getFREE_PRM_CODE());
        neworderinf.setFREE_PRMM_ID(this.getFREE_PRMM_ID());
        neworderinf.setREFERRAL_DTL_ID(this.getREFERRAL_DTL_ID());
        neworderinf.setSOURCE_D_ID(this.getSOURCE_D_ID());
        neworderinf.setSOURCE_M_ID(this.getSOURCE_M_ID());
        neworderinf.setREFEREL_ORDER_CODE(this.getREFEREL_ORDER_CODE());
        neworderinf.setLINE_TYPE(this.getLINE_TYPE());
        neworderinf.setCREATE_WAYBILL(this.getCREATE_WAYBILL());
        neworderinf.setINCOTERMS_NAME(this.getINCOTERMS_NAME());
        neworderinf.setPAYMENT_METHOD_DESC(this.getPAYMENT_METHOD_DESC());
        neworderinf.setITEM_ADDSTRING01(this.getITEM_ADDSTRING01());
        neworderinf.setIS_SERIALTRACK(this.getIS_SERIALTRACK());
        return neworderinf;
    }

    public int getLINE_NO() {
        return LINE_NO;
    }

    public void setLINE_NO(int i) {
        this.LINE_NO = i;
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

    public int getITEM_ID() {
        return ITEM_ID;
    }

    public void setITEM_ID(int i) {
        this.ITEM_ID = i;
    }

    public String getWAREHOUSE_CODE() {
        return WAREHOUSE_CODE;
    }

    public void setWAREHOUSE_CODE(String s) {
        this.WAREHOUSE_CODE = s;
    }

    public int getWAREHOUSE_ID() {
        return WAREHOUSE_ID;
    }

    public void setWAREHOUSE_ID(int i) {
        this.WAREHOUSE_ID = i;
    }

    public Double getQTY() {
        return QTY;
    }

    public void setQTY(Double d) {
        this.QTY = d;
    }

    public Double getREAD_QTY() {
        return READ_QTY;
    }

    public void setREAD_QTY(Double d) {
        this.READ_QTY = d;
    }

    public Double getSALES_TOLERANCE_MAX_SO() {
        return SALES_TOLERANCE_MAX_SO;
    }

    public void setSALES_TOLERANCE_MAX_SO(Double d) {
        this.SALES_TOLERANCE_MAX_SO = d;
    }

    public Double getQTY_MAX_SO() {
        return QTY_MAX_SO;
    }

    public void setQTY_MAX_SO(Double d) {
        this.QTY_MAX_SO = d;
    }

    public String getNOTE1() {
        return NOTE1;
    }

    public void setNOTE1(String s) {
        this.NOTE1 = s;
    }

    public String getQUALITY_CODE() {
        return QUALITY_CODE;
    }

    public void setQUALITY_CODE(String s) {
        this.QUALITY_CODE = s;
    }

    public int getQUALITY_ID() {
        return QUALITY_ID;
    }

    public void setQUALITY_ID(int i) {
        this.QUALITY_ID = i;
    }

    public String getLOT_CODE() {
        return LOT_CODE;
    }

    public void setLOT_CODE(String s) {
        this.LOT_CODE = s;
    }

    public int getLOT_ID() {
        return LOT_ID;
    }

    public void setLOT_ID(int i) {
        this.LOT_ID = i;
    }

    public String getCOLOR_CODE() {
        return COLOR_CODE;
    }

    public void setCOLOR_CODE(String s) {
        this.COLOR_CODE = s;
    }

    public int getCOLOR_ID() {
        return COLOR_ID;
    }

    public void setCOLOR_ID(int i) {
        this.COLOR_ID = i;
    }

    public String getITEM_ATTRIBUTE1_CODE() {
        return ITEM_ATTRIBUTE1_CODE;
    }

    public void setITEM_ATTRIBUTE1_CODE(String s) {
        this.ITEM_ATTRIBUTE1_CODE = s;
    }

    public int getITEM_ATTRIBUTE1_ID() {
        return ITEM_ATTRIBUTE1_ID;
    }

    public void setITEM_ATTRIBUTE1_ID(int i) {
        this.ITEM_ATTRIBUTE1_ID = i;
    }

    public String getITEM_ATTRIBUTE2_CODE() {
        return ITEM_ATTRIBUTE2_CODE;
    }

    public void setITEM_ATTRIBUTE2_CODE(String s) {
        this.ITEM_ATTRIBUTE2_CODE = s;
    }

    public int getITEM_ATTRIBUTE2_ID() {
        return ITEM_ATTRIBUTE2_ID;
    }

    public void setITEM_ATTRIBUTE2_ID(int i) {
        this.ITEM_ATTRIBUTE2_ID = i;
    }

    public String getITEM_ATTRIBUTE3_CODE() {
        return ITEM_ATTRIBUTE3_CODE;
    }

    public void setITEM_ATTRIBUTE3_CODE(String s) {
        this.ITEM_ATTRIBUTE3_CODE = s;
    }

    public int getITEM_ATTRIBUTE3_ID() {
        return ITEM_ATTRIBUTE3_ID;
    }

    public void setITEM_ATTRIBUTE3_ID(int i) {
        this.ITEM_ATTRIBUTE3_ID = i;
    }

    public Double getQTY_FREE_PRM() {
        return QTY_FREE_PRM;
    }

    public void setQTY_FREE_PRM(Double d) {
        this.QTY_FREE_PRM = d;
    }

    public String getFREE_PRM_CODE() {
        return FREE_PRM_CODE;
    }

    public void setFREE_PRM_CODE(String s) {
        this.FREE_PRM_CODE = s;
    }

    public int getFREE_PRMM_ID() {
        return FREE_PRMM_ID;
    }

    public void setFREE_PRMM_ID(int i) {
        this.FREE_PRMM_ID = i;
    }

    public int getREFERRAL_DTL_ID() {
        return REFERRAL_DTL_ID;
    }

    public void setREFERRAL_DTL_ID(int i) {
        this.REFERRAL_DTL_ID = i;
    }

    public int getSOURCE_D_ID() {
        return SOURCE_D_ID;
    }

    public void setSOURCE_D_ID(int i) {
        this.SOURCE_D_ID = i;
    }

    public int getSOURCE_M_ID() {
        return SOURCE_M_ID;
    }

    public void setSOURCE_M_ID(int i) {
        this.SOURCE_M_ID = i;
    }

    public String getREFEREL_ORDER_CODE() {
        return REFEREL_ORDER_CODE;
    }

    public void setREFEREL_ORDER_CODE(String s) {
        this.REFEREL_ORDER_CODE = s;
    }

    public String getLINE_TYPE() {
        return LINE_TYPE;
    }

    public void setLINE_TYPE(String s) {
        this.LINE_TYPE = s;
    }

    public Boolean getCREATE_WAYBILL() {
        return CREATE_WAYBILL;
    }

    public void setCREATE_WAYBILL(Boolean b) {
        this.CREATE_WAYBILL = b;
    }

    public String getINCOTERMS_NAME() {
        return INCOTERMS_NAME;
    }

    public void setINCOTERMS_NAME(String s) {
        this.INCOTERMS_NAME = s;
    }

    public String getPAYMENT_METHOD_DESC() {
        return PAYMENT_METHOD_DESC;
    }

    public void setPAYMENT_METHOD_DESC(String s) {
        this.PAYMENT_METHOD_DESC = s;
    }

    public String getITEM_ADDSTRING01() {
        return ITEM_ADDSTRING01;
    }

    public void setITEM_ADDSTRING01(String s) {
        this.ITEM_ADDSTRING01 = s;
    }

    public Boolean getIS_SERIALTRACK() {
        return IS_SERIALTRACK;
    }

    public void setIS_SERIALTRACK(Boolean b) {
        this.IS_SERIALTRACK = b;
    }
}
