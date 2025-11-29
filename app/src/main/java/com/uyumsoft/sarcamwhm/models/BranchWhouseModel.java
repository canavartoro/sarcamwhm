package com.uyumsoft.sarcamwhm.models;

public class BranchWhouseModel {
    public int WhouseId;
    public int BranchId;
    public String WhouseCode;
    public String WhouseName;

    public BranchWhouseModel(int wid, int bid, String wcode, String wname) {
        WhouseId = wid;
        BranchId = bid;
        WhouseCode = wcode;
        WhouseName = wname;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public int getBranchId() {
        return BranchId;
    }

    public void setBranchId(int i) {
        BranchId = i;
    }

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String s) {
        WhouseCode = s;
    }

    public String getWhouseName() {
        return WhouseName;
    }

    public void setWhouseName(String s) {
        WhouseName = s;
    }
}
