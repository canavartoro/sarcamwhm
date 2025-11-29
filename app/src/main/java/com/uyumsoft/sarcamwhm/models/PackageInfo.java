package com.uyumsoft.sarcamwhm.models;

import com.uyumsoft.sarcamwhm.interfaces.IPackageInfo;

public class PackageInfo implements IPackageInfo {

    private int LINE_NO = 0;
    private String PACKAGE_NO = "";
    private int PACKAGE_M_ID = 0;
    private int ITEM_ID = 0;
    private String ITEM_CODE = "";
    private String ITEM_NAME = "";
    private Double QTY = 0d;
    private int FREE_PRMM_ID = 0;
    private String FREE_PRM_CODE = "";
    private Double QTY_FREE_PRM = 0d;
    private int REFERRAL_DTL_ID = 0;
    private int UNIT_ID = 0;
    private int QUALITY_ID = 0;
    private int LOT_ID = 0;
    private int COLOR_ID = 0;
    private int ITEM_ATTRIBUTE1_ID = 0;
    private int ITEM_ATTRIBUTE2_ID = 0;
    private int ITEM_ATTRIBUTE3_ID = 0;
    private String QUALITY_CODE = "";
    private String LOT_CODE = "";
    private String COLOR_CODE = "";
    private String ITEM_ATTRIBUTE1_CODE = "";
    private String ITEM_ATTRIBUTE2_CODE = "";
    private String ITEM_ATTRIBUTE3_CODE = "";
    private int ENTITY_ID = 0;
    private String ENTITY_NAME = "";
    private int SOURCE_D_ID = 0;
    private int SOURCE_M_ID = 0;
    private int SOURCE_APP2 = 0;
    private String BARCODE = "";
    private String SERIAL_NO = "";
    private int READ_LOCATION_ID = 0;
    private Double TOLERANCE_MAX_SO = 0d;
    private Double TOLERANCE_MIN_SO = 0d;

    public PackageInfo() {
    }


    public PackageItemInf cloneToPackageItem() {
        PackageItemInf obj = new PackageItemInf();
        obj.setLOT_ID(this.getLINE_NO());
        obj.setPACKAGE_NO(this.getPACKAGE_NO());
        obj.setPACKAGE_M_ID(this.getPACKAGE_M_ID());
        obj.setITEM_ID(this.getITEM_ID());
        obj.setITEM_CODE(this.getITEM_CODE());
        obj.setITEM_NAME(this.getITEM_NAME());
        obj.setQTY(this.getQTY());
        obj.setFREE_PRMM_ID(this.getFREE_PRMM_ID());
        obj.setFREE_PRM_CODE(this.getFREE_PRM_CODE());
        obj.setQTY_FREE_PRM(this.getQTY_FREE_PRM());
        obj.setREFERRAL_DTL_ID(this.getREFERRAL_DTL_ID());
        obj.setUNIT_ID(this.getUNIT_ID());
        obj.setQUALITY_ID(this.getQUALITY_ID());
        obj.setLOT_ID(this.getLOT_ID());
        obj.setCOLOR_ID(this.getCOLOR_ID());
        obj.setITEM_ATTRIBUTE1_ID(this.getITEM_ATTRIBUTE1_ID());
        obj.setITEM_ATTRIBUTE2_ID(this.getITEM_ATTRIBUTE2_ID());
        obj.setITEM_ATTRIBUTE3_ID(this.getITEM_ATTRIBUTE3_ID());
        obj.setQUALITY_CODE(this.getQUALITY_CODE());
        obj.setLOT_CODE(this.getLOT_CODE());
        obj.setCOLOR_CODE(this.getCOLOR_CODE());
        obj.setITEM_ATTRIBUTE3_CODE(this.getITEM_ATTRIBUTE3_CODE());
        obj.setITEM_ATTRIBUTE2_CODE(this.getITEM_ATTRIBUTE2_CODE());
        obj.setITEM_ATTRIBUTE1_CODE(this.getITEM_ATTRIBUTE1_CODE());
        obj.setSOURCE_D_ID(this.getSOURCE_D_ID());
        obj.setSOURCE_M_ID(this.getSOURCE_M_ID());
        obj.setTOLERANCE_MAX_SO(this.getTOLERANCE_MAX_SO());
        obj.setTOLERANCE_MIN_SO(this.getTOLERANCE_MIN_SO());
        return obj;
    }

    public int getLINE_NO() {
        return LINE_NO;
    }

    public void setLINE_NO(int i) {
        this.LINE_NO = i;
    }

    public String getPACKAGE_NO() {
        return PACKAGE_NO;
    }

    public void setPACKAGE_NO(String s) {
        this.PACKAGE_NO = s;
    }

    public int getPACKAGE_M_ID() {
        return PACKAGE_M_ID;
    }

    public void setPACKAGE_M_ID(int i) {
        this.PACKAGE_M_ID = i;
    }

    public int getITEM_ID() {
        return ITEM_ID;
    }

    public void setITEM_ID(int i) {
        this.ITEM_ID = i;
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

    public Double getQTY() {
        return QTY;
    }

    public void setQTY(Double d) {
        this.QTY = d;
    }

    public int getFREE_PRMM_ID() {
        return FREE_PRMM_ID;
    }

    public void setFREE_PRMM_ID(int i) {
        this.FREE_PRMM_ID = i;
    }

    public String getFREE_PRM_CODE() {
        return FREE_PRM_CODE;
    }

    public void setFREE_PRM_CODE(String s) {
        this.FREE_PRM_CODE = s;
    }

    public Double getQTY_FREE_PRM() {
        return QTY_FREE_PRM;
    }

    public void setQTY_FREE_PRM(Double d) {
        this.QTY_FREE_PRM = d;
    }

    public int getREFERRAL_DTL_ID() {
        return REFERRAL_DTL_ID;
    }

    public void setREFERRAL_DTL_ID(int i) {
        this.REFERRAL_DTL_ID = i;
    }

    public int getUNIT_ID() {
        return UNIT_ID;
    }

    public void setUNIT_ID(int i) {
        this.UNIT_ID = i;
    }

    public int getQUALITY_ID() {
        return QUALITY_ID;
    }

    public void setQUALITY_ID(int i) {
        this.QUALITY_ID = i;
    }

    public int getLOT_ID() {
        return LOT_ID;
    }

    public void setLOT_ID(int i) {
        this.LOT_ID = i;
    }

    public int getCOLOR_ID() {
        return COLOR_ID;
    }

    public void setCOLOR_ID(int i) {
        this.COLOR_ID = i;
    }

    public int getITEM_ATTRIBUTE1_ID() {
        return ITEM_ATTRIBUTE1_ID;
    }

    public void setITEM_ATTRIBUTE1_ID(int i) {
        this.ITEM_ATTRIBUTE1_ID = i;
    }

    public int getITEM_ATTRIBUTE2_ID() {
        return ITEM_ATTRIBUTE2_ID;
    }

    public void setITEM_ATTRIBUTE2_ID(int ITEM_ATTRIBUTE2_ID) {
        this.ITEM_ATTRIBUTE2_ID = ITEM_ATTRIBUTE2_ID;
    }

    public int getITEM_ATTRIBUTE3_ID() {
        return ITEM_ATTRIBUTE3_ID;
    }

    public void setITEM_ATTRIBUTE3_ID(int i) {
        this.ITEM_ATTRIBUTE3_ID = i;
    }

    public String getQUALITY_CODE() {
        return QUALITY_CODE;
    }

    public void setQUALITY_CODE(String s) {
        this.QUALITY_CODE = s;
    }

    public String getLOT_CODE() {
        return LOT_CODE;
    }

    public void setLOT_CODE(String s) {
        this.LOT_CODE = s;
    }

    public String getCOLOR_CODE() {
        return COLOR_CODE;
    }

    public void setCOLOR_CODE(String s) {
        this.COLOR_CODE = s;
    }

    public String getITEM_ATTRIBUTE1_CODE() {
        return ITEM_ATTRIBUTE1_CODE;
    }

    public void setITEM_ATTRIBUTE1_CODE(String s) {
        this.ITEM_ATTRIBUTE1_CODE = s;
    }

    public String getITEM_ATTRIBUTE2_CODE() {
        return ITEM_ATTRIBUTE2_CODE;
    }

    public void setITEM_ATTRIBUTE2_CODE(String s) {
        this.ITEM_ATTRIBUTE2_CODE = s;
    }

    public String getITEM_ATTRIBUTE3_CODE() {
        return ITEM_ATTRIBUTE3_CODE;
    }

    public void setITEM_ATTRIBUTE3_CODE(String s) {
        this.ITEM_ATTRIBUTE3_CODE = s;
    }

    public int getENTITY_ID() {
        return ENTITY_ID;
    }

    public void setENTITY_ID(int i) {
        this.ENTITY_ID = i;
    }

    public String getENTITY_NAME() {
        return ENTITY_NAME;
    }

    public void setENTITY_NAME(String s) {
        this.ENTITY_NAME = s;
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

    public int getSOURCE_APP2() {
        return SOURCE_APP2;
    }

    public void setSOURCE_APP2(int i) {
        this.SOURCE_APP2 = i;
    }

    public String getBARCODE() {
        return BARCODE;
    }

    public void setBARCODE(String s) {
        this.BARCODE = s;
    }

    public String getSERIAL_NO() {
        return SERIAL_NO;
    }

    public void setSERIAL_NO(String s) {
        this.SERIAL_NO = s;
    }

    public int getREAD_LOCATION_ID() {
        return READ_LOCATION_ID;
    }

    public void setREAD_LOCATION_ID(int READ_LOCATION_ID) {
        this.READ_LOCATION_ID = READ_LOCATION_ID;
    }

    public Double getTOLERANCE_MAX_SO() {
        return TOLERANCE_MAX_SO;
    }

    public void setTOLERANCE_MAX_SO(Double d) {
        this.TOLERANCE_MAX_SO = d;
    }

    public Double getTOLERANCE_MIN_SO() {
        return TOLERANCE_MIN_SO;
    }

    public void setTOLERANCE_MIN_SO(Double d) {
        this.TOLERANCE_MIN_SO = d;
    }
}
