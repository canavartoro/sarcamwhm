package com.uyumsoft.sarcamwhm.rest;

public class GetPackageMInfoParam extends restParam {
    public GetPackageMInfoParam() {
        setAction("GetPackageMInfoMethod");
    }

    private int WhouseId = 0;

    private String PackageNo = "";

    private Boolean BomPacKageTraMGetItems = false;

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public String getPackageNo() {
        return PackageNo;
    }

    public void setPackageNo(String s) {
        PackageNo = s;
    }

    public Boolean getBomPacKageTraMGetItems() {
        return BomPacKageTraMGetItems;
    }

    public void setBomPacKageTraMGetItems(Boolean b) {
        BomPacKageTraMGetItems = b;
    }
}
