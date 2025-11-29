package com.uyumsoft.sarcamwhm.models;

import com.uyumsoft.sarcamwhm.interfaces.IPackageInfo;

public class PackageItemInf implements IPackageInfo {

    private String ITEM_CODE = "";          //Stok Kodu
    private String ITEM_NAME = "";          //Stok Adı
    private int ITEM_ID = 0;
    private String PACKAGE_NO = "";          //Ambalaj No
    private int PACKAGE_M_ID = 0;
    private Double QTY = 0.0;            //Miktar
    private String UNIT_CODE = "";          //Birim Kodu
    private Double QTY_FREE_PRM = 0.0;            //Serbest Miktar
    private String FREE_PRM_CODE = "";          //Serbest Birim Kodu
    private String QUALITY_CODE = "";
    private int QUALITY_ID = 0;
    private String COLOR_CODE = "";
    private int COLOR_ID = 0;
    private String LOT_CODE = "";
    private int LOT_ID = 0;
    private String ITEM_ATTRIBUTE1_CODE = "";
    private int ITEM_ATTRIBUTE1_ID = 0;
    private String ITEM_ATTRIBUTE2_CODE = "";
    private int ITEM_ATTRIBUTE2_ID = 0;
    private String ITEM_ATTRIBUTE3_CODE = "";
    private int ITEM_ATTRIBUTE3_ID = 0;
    private int UNIT_ID = 0;
    private int FREE_PRMM_ID = 0;
    private Double TOLERANCE_MAX_SO = 0.0;
    private Double TOLERANCE_MIN_SO = 0.0;
    private int MASTER_PACKAGE_M_ID = 0;
    private int SOURCE_D_ID = 0;
    private int SOURCE_M_ID = 0;
    private int REFERRAL_DTL_ID = 0;

    public PackageItemInf(){}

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

    public Double getQTY() {
        return QTY;
    }

    public void setQTY(Double d) {
        this.QTY = d;
    }

    public String getUNIT_CODE() {
        return UNIT_CODE;
    }

    public void setUNIT_CODE(String s) {
        this.UNIT_CODE = s;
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

    public int getUNIT_ID() {
        return UNIT_ID;
    }

    public void setUNIT_ID(int i) {
        this.UNIT_ID = i;
    }

    public int getFREE_PRMM_ID() {
        return FREE_PRMM_ID;
    }

    public void setFREE_PRMM_ID(int i) {
        this.FREE_PRMM_ID = i;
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

    public int getMASTER_PACKAGE_M_ID() {
        return MASTER_PACKAGE_M_ID;
    }

    public void setMASTER_PACKAGE_M_ID(int i) {
        this.MASTER_PACKAGE_M_ID = i;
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

    public int getREFERRAL_DTL_ID() {
        return REFERRAL_DTL_ID;
    }

    public void setREFERRAL_DTL_ID(int i) {
        this.REFERRAL_DTL_ID = i;
    }

    public PackageItemInf cloneItem() {
        PackageItemInf cln = new PackageItemInf();
        cln.setITEM_CODE(ITEM_CODE);
        cln.setITEM_NAME(ITEM_NAME);
        cln.setITEM_ID(ITEM_ID);
        cln.setPACKAGE_NO(PACKAGE_NO);
        cln.setPACKAGE_M_ID(PACKAGE_M_ID);
        cln.setQTY(QTY);
        cln.setUNIT_CODE(UNIT_CODE);
        cln.setUNIT_ID(UNIT_ID);
        cln.setQTY_FREE_PRM(QTY_FREE_PRM);
        cln.setFREE_PRM_CODE(FREE_PRM_CODE);
        cln.setQUALITY_CODE(QUALITY_CODE);
        cln.setQUALITY_ID(QUALITY_ID);
        cln.setCOLOR_CODE(COLOR_CODE);
        cln.setCOLOR_ID(COLOR_ID);
        cln.setLOT_CODE(LOT_CODE);
        cln.setLOT_ID(LOT_ID);
        cln.setITEM_ATTRIBUTE1_ID(ITEM_ATTRIBUTE1_ID);
        cln.setITEM_ATTRIBUTE1_CODE(ITEM_ATTRIBUTE1_CODE);
        cln.setITEM_ATTRIBUTE2_ID(ITEM_ATTRIBUTE2_ID);
        cln.setITEM_ATTRIBUTE2_CODE(ITEM_ATTRIBUTE2_CODE);
        cln.setITEM_ATTRIBUTE3_ID(ITEM_ATTRIBUTE3_ID);
        cln.setITEM_ATTRIBUTE3_CODE(ITEM_ATTRIBUTE3_CODE);
        cln.setFREE_PRMM_ID(FREE_PRMM_ID);
        cln.setTOLERANCE_MAX_SO(TOLERANCE_MAX_SO);
        cln.setTOLERANCE_MIN_SO(TOLERANCE_MIN_SO);
        cln.setMASTER_PACKAGE_M_ID(MASTER_PACKAGE_M_ID);
        cln.setSOURCE_D_ID(SOURCE_D_ID);
        cln.setSOURCE_M_ID(SOURCE_M_ID);
        cln.setREFERRAL_DTL_ID(REFERRAL_DTL_ID);
        return cln;
    }
}
