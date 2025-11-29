package com.uyumsoft.sarcamwhm.models;

public class BranchModel {

    public int BranchId;
    public int CoId;
    public String BranchCode;
    public String BranchDesc;

    public BranchModel(int bid, int cid, String bcode, String bdesc) {
        BranchId = bid;
        CoId = cid;
        BranchCode = bcode;
        BranchDesc = bdesc;
    }

    public int getBranchId() {
        return BranchId;
    }

    public void setBranchId(int i) {
        BranchId = i;
    }

    public int getCoId() {
        return CoId;
    }

    public void setCoId(int i) {
        CoId = i;
    }

    public String getBranchCode() {
        return BranchCode;
    }

    public void setBranchCode(String s) {
        BranchCode = s;
    }

    public String getBranchDesc() {
        return BranchDesc;
    }

    public void setBranchDesc(String s) {
        BranchDesc = s;
    }
}
