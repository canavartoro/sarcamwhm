package com.uyumsoft.sarcamwhm.models;

import java.util.Date;

public class TempDocumentDModel {

    public int DOCUMENT_D_ID;
    public int DOCUMENT_M_ID;
    public int USER_ID;
    public int SOURCE_M_ID;
    public int SOURCE_D_ID;
    public int ORDER_M_ID;
    public int ORDER_D_ID;
    public Date DOC_DATE;
    public String DOC_NO;
    public int ITEM_ID;
    public String ITEM_NAME;
    public String ITEM_CODE;
    public int UNIT_ID;
    public String UNIT_NAME;
    public int LOT_ID;
    public String LOT_CODE;
    public String LOT_NAME;
    public String QTY_READ;
    public String QTY;
    public int BRANCH_ID;
    public int ASSET_GNL_CARD_ID;
    public int ASSET_LOCATION_ID;
    public String BARCODE_NO;
    public Float QTY_PRM;
    public String NOTE;
    public String ASSET_GNL_CODE;
    public String ASSET_GNL_DESC;
    public String LOCATION_CODE;
    public String LOCATION_NAME;

    private int ATTRIBUTE1_ID;
    private String ATTRIBUTE1_CODE;
    private int ATTRIBUTE2_ID;
    private String ATTRIBUTE2_CODE;
    private int ATTRIBUTE3_ID;
    private String ATTRIBUTE3_CODE;
    private int QUALITY_ID;
    private String QUALITY_CODE;
    private int COLOR_ID;
    private String COLOR_CODE;


    public TempDocumentDModel(int dOCUMENT_D_ID, int dOCUMENT_M_ID, int uSER_ID, int sOURCE_M_ID, int sOURCE_D_ID, int oRDER_M_ID, int oRDER_D_ID, Date dOC_DATE,
                              String dOC_NO, int iTEM_ID, String iTEM_NAME, String iTEM_CODE, int uNIT_ID, String uNIT_NAME,
                              int lOT_ID, String lOT_CODE, String lOT_NAME, String qTY_READ, String qTY, int bRANCH_ID,
                              int aSSET_GNL_CARD_ID, int aSSET_LOCATION_ID, String bARCODE_NO, Float qTY_PRM, String nOTE,
                              int aTTRIBUTE1_ID, String aTTRIBUTE1_CODE, int aTTRIBUTE2_ID, String aTTRIBUTE2_CODE, int aTTRIBUTE3_ID, String aTTRIBUTE3_CODE,
                              int qUALITY_ID, String qUALITY_CODE) {
        this.DOCUMENT_D_ID = dOCUMENT_D_ID;
        this.DOCUMENT_M_ID = dOCUMENT_M_ID;
        this.USER_ID = uSER_ID;
        this.SOURCE_M_ID = sOURCE_M_ID;
        this.SOURCE_D_ID = sOURCE_D_ID;
        this.ORDER_M_ID = oRDER_M_ID;
        this.ORDER_D_ID = oRDER_D_ID;
        this.DOC_DATE = dOC_DATE;
        this.DOC_NO = dOC_NO;
        this.ITEM_ID = iTEM_ID;
        this.ITEM_NAME = iTEM_NAME;
        this.ITEM_CODE = iTEM_CODE;
        this.UNIT_ID = uNIT_ID;
        this.UNIT_NAME = uNIT_NAME;
        this.LOT_ID = lOT_ID;
        this.LOT_CODE = lOT_CODE;
        this.LOT_NAME = lOT_NAME;
        this.QTY_READ = qTY_READ;
        this.QTY = qTY;
        this.BRANCH_ID = bRANCH_ID;
        this.ASSET_GNL_CARD_ID = aSSET_GNL_CARD_ID;
        this.ASSET_LOCATION_ID = aSSET_LOCATION_ID;
        this.BARCODE_NO = bARCODE_NO;
        this.QTY_PRM = qTY_PRM;
        this.NOTE = nOTE;
        this.setATTRIBUTE1_ID(aTTRIBUTE1_ID);
        this.setATTRIBUTE1_CODE(aTTRIBUTE1_CODE);
        this.setATTRIBUTE2_ID(aTTRIBUTE2_ID);
        this.setATTRIBUTE2_CODE(aTTRIBUTE2_CODE);
        this.setATTRIBUTE3_ID(aTTRIBUTE3_ID);
        this.setATTRIBUTE3_CODE(aTTRIBUTE3_CODE);
        this.setQUALITY_ID(qUALITY_ID);
        this.setQUALITY_CODE(qUALITY_CODE);
    }

    public int getASSET_GNL_CARD_ID() {
        return ASSET_GNL_CARD_ID;
    }

    public void setASSET_GNL_CARD_ID(int i) {
        this.ASSET_GNL_CARD_ID = i;
    }

    public int getASSET_LOCATION_ID() {
        return ASSET_LOCATION_ID;
    }

    public void setASSET_LOCATION_ID(int i) {
        this.ASSET_LOCATION_ID = i;
    }

    public String getBARCODE_NO() {
        return BARCODE_NO;
    }

    public void setBARCODE_NO(String s) {
        this.BARCODE_NO = s;
    }

    public Float getQTY_PRM() {
        return QTY_PRM;
    }

    public void setQTY_PRM(Float f) {
        this.QTY_PRM = f;
    }

    public String getNOTE() {
        return NOTE;
    }

    public void setNOTE(String s) {
        this.NOTE = s;
    }

    public int getDOCUMENT_D_ID() {
        return DOCUMENT_D_ID;
    }

    public void setDOCUMENT_D_ID(int i) {
        this.DOCUMENT_D_ID = i;
    }

    public int getDOCUMENT_M_ID() {
        return DOCUMENT_M_ID;
    }

    public void setDOCUMENT_M_ID(int i) {
        this.DOCUMENT_M_ID = i;
    }

    public int getUSER_ID() {
        return USER_ID;
    }

    public void setUSER_ID(int i) {
        this.USER_ID = i;
    }

    public int getSOURCE_M_ID() {
        return SOURCE_M_ID;
    }

    public void setSOURCE_M_ID(int i) {
        this.SOURCE_M_ID = i;
    }

    public int getSOURCE_D_ID() {
        return SOURCE_D_ID;
    }

    public void setSOURCE_D_ID(int i) {
        this.SOURCE_D_ID = i;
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

    public Date getDOC_DATE() {
        return DOC_DATE;
    }

    public void setDOC_DATE(Date date) {
        this.DOC_DATE = date;
    }

    public String getDOC_NO() {
        return DOC_NO;
    }

    public void setDOC_NO(String s) {
        this.DOC_NO = s;
    }

    public int getITEM_ID() {
        return ITEM_ID;
    }

    public void setITEM_ID(int i) {
        this.ITEM_ID = i;
    }

    public String getITEM_NAME() {
        return ITEM_NAME;
    }

    public void setITEM_NAME(String s) {
        this.ITEM_NAME = s;
    }

    public String getITEM_CODE() {
        return ITEM_CODE;
    }

    public void setITEM_CODE(String s) {
        this.ITEM_CODE = s;
    }

    public int getUNIT_ID() {
        return UNIT_ID;
    }

    public void setUNIT_ID(int i) {
        this.UNIT_ID = i;
    }

    public String getUNIT_NAME() {
        return UNIT_NAME;
    }

    public void setUNIT_NAME(String s) {
        this.UNIT_NAME = s;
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

    public String getLOT_NAME() {
        return LOT_NAME;
    }

    public void setLOT_NAME(String s) {
        this.LOT_NAME = s;
    }

    public String getQTY_READ() {
        return QTY_READ;
    }

    public void setQTY_READ(String s) {
        this.QTY_READ = s;
    }

    public String getQTY() {
        return QTY;
    }

    public void setQTY(String s) {
        this.QTY = s;
    }

    public int getBRANCH_ID() {
        return BRANCH_ID;
    }

    public void setBRANCH_ID(int i) {
        this.BRANCH_ID = i;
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
