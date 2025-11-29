package com.uyumsoft.sarcamwhm.models;

import java.util.Date;

public class PurchaseOrderDModel {

    public Boolean IsSelected;
    public int ORDER_M_ID;
    public int ORDER_D_ID;
    public String ITEM_CODE;
    public String ITEM_NAME;
    public int ITEM_ID;
    public Float QTY;
    public int UNIT_ID;
    public String UNIT_DESC;
    public Float QTY_READ;
    public int BRANCH_ID;
    public String DOC_NO;
    public Date DOC_DATE;
    public String DOC_DATE_S;
    public String ENTITY_NAME;
    public int ENTITY_ID;
    public int CUR_TRA_ID;
    private int ITEM_ATTRIBUTE1_ID;
    private String ITEM_ATTRIBUTE1_CODE;
    private int ITEM_ATTRIBUTE2_ID;
    private String ITEM_ATTRIBUTE2_CODE;
    private int ITEM_ATTRIBUTE3_ID;
    private String ITEM_ATTRIBUTE3_CODE;

    private int LOT_ID;
    private String LOT_CODE;
    private int QUALITY_ID;
    private String QUALITY_CODE;
    private int COLOR_ID;
    private String COLOR_CODE;

    public PurchaseOrderDModel() {}

    public PurchaseOrderDModel(Boolean isSelected, int ORDER_M_ID, int ORDER_D_ID, String ITEM_CODE, String ITEM_NAME, int ITEM_ID, Float QTY, int UNIT_ID, String UNIT_DESC, Float QTY_READ, int BRANCH_ID, String DOC_NO, Date DOC_DATE, String DOC_DATE_S, String ENTITY_NAME, int ENTITY_ID, int CUR_TRA_ID) {
        IsSelected = isSelected;
        this.ORDER_M_ID = ORDER_M_ID;
        this.ORDER_D_ID = ORDER_D_ID;
        this.ITEM_CODE = ITEM_CODE;
        this.ITEM_NAME = ITEM_NAME;
        this.ITEM_ID = ITEM_ID;
        this.QTY = QTY;
        this.UNIT_ID = UNIT_ID;
        this.UNIT_DESC = UNIT_DESC;
        this.QTY_READ = QTY_READ;
        this.BRANCH_ID = BRANCH_ID;
        this.DOC_NO = DOC_NO;
        this.DOC_DATE = DOC_DATE;
        this.DOC_DATE_S = DOC_DATE_S;
        this.ENTITY_NAME = ENTITY_NAME;
        this.ENTITY_ID = ENTITY_ID;
        this.CUR_TRA_ID = CUR_TRA_ID;
    }

    public Boolean getSelected() {
        return IsSelected;
    }

    public void setSelected(Boolean b) {
        IsSelected = b;
    }

    public int getORDER_M_ID() {
        return ORDER_M_ID;
    }

    public void setORDER_M_ID(int i) {
        this.ORDER_M_ID = i;
    }

    public int getORDER_D_ID() {
        return ORDER_D_ID;
    }

    public void setORDER_D_ID(int i) {
        this.ORDER_D_ID = i;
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

    public Float getQTY() {
        return QTY;
    }

    public void setQTY(Float f) {
        this.QTY = f;
    }

    public int getUNIT_ID() {
        return UNIT_ID;
    }

    public void setUNIT_ID(int i) {
        this.UNIT_ID = i;
    }

    public String getUNIT_DESC() {
        return UNIT_DESC;
    }

    public void setUNIT_DESC(String s) {
        this.UNIT_DESC = s;
    }

    public Float getQTY_READ() {
        return QTY_READ;
    }

    public void setQTY_READ(Float f) {
        this.QTY_READ = f;
    }

    public int getBRANCH_ID() {
        return BRANCH_ID;
    }

    public void setBRANCH_ID(int i) {
        this.BRANCH_ID = i;
    }

    public String getDOC_NO() {
        return DOC_NO;
    }

    public void setDOC_NO(String s) {
        this.DOC_NO = s;
    }

    public Date getDOC_DATE() {
        return DOC_DATE;
    }

    public void setDOC_DATE(Date date) {
        this.DOC_DATE = date;
    }

    public String getDOC_DATE_S() {
        return DOC_DATE_S;
    }

    public void setDOC_DATE_S(String s) {
        this.DOC_DATE_S = s;
    }

    public String getENTITY_NAME() {
        return ENTITY_NAME;
    }

    public void setENTITY_NAME(String s) {
        this.ENTITY_NAME = s;
    }

    public int getENTITY_ID() {
        return ENTITY_ID;
    }

    public void setENTITY_ID(int i) {
        this.ENTITY_ID = i;
    }

    public int getCUR_TRA_ID() {
        return CUR_TRA_ID;
    }

    public void setCUR_TRA_ID(int i) {
        this.CUR_TRA_ID = i;
    }

    public int getITEM_ATTRIBUTE1_ID() {
        return ITEM_ATTRIBUTE1_ID;
    }

    public void setITEM_ATTRIBUTE1_ID(int i) {
        this.ITEM_ATTRIBUTE1_ID = i;
    }

    public String getITEM_ATTRIBUTE1_CODE() {
        return ITEM_ATTRIBUTE1_CODE;
    }

    public void setITEM_ATTRIBUTE1_CODE(String s) {
        this.ITEM_ATTRIBUTE1_CODE = s;
    }

    public int getITEM_ATTRIBUTE2_ID() {
        return ITEM_ATTRIBUTE2_ID;
    }

    public void setITEM_ATTRIBUTE2_ID(int i) {
        this.ITEM_ATTRIBUTE2_ID = i;
    }

    public String getITEM_ATTRIBUTE2_CODE() {
        return ITEM_ATTRIBUTE2_CODE;
    }

    public void setITEM_ATTRIBUTE2_CODE(String s) {
        this.ITEM_ATTRIBUTE2_CODE = s;
    }

    public int getITEM_ATTRIBUTE3_ID() {
        return ITEM_ATTRIBUTE3_ID;
    }

    public void setITEM_ATTRIBUTE3_ID(int i) {
        this.ITEM_ATTRIBUTE3_ID = i;
    }

    public String getITEM_ATTRIBUTE3_CODE() {
        return ITEM_ATTRIBUTE3_CODE;
    }

    public void setITEM_ATTRIBUTE3_CODE(String s) {
        this.ITEM_ATTRIBUTE3_CODE = s;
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

    public int getCOLOR_ID() {
        return COLOR_ID;
    }

    public void setCOLOR_ID(int i) {
        this.COLOR_ID = i;
    }

    public String getCOLOR_CODE() {
        return COLOR_CODE;
    }

    public void setCOLOR_CODE(String s) {
        this.COLOR_CODE = s;
    }
}
