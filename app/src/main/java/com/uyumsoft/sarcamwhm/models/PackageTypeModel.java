package com.uyumsoft.sarcamwhm.models;

public class PackageTypeModel {
    public int PackageTypeId;
    public String PackageTypeCode;
    public String PackageTypeDesc;

    public PackageTypeModel(int packageTypeId, String packageTypeCode, String packageTypeDesc) {
        PackageTypeId = packageTypeId;
        PackageTypeCode = packageTypeCode;
        PackageTypeDesc = packageTypeDesc;
    }

    public int getPackageTypeId() {
        return PackageTypeId;
    }

    public void setPackageTypeId(int i) {
        PackageTypeId = i;
    }

    public String getPackageTypeCode() {
        return PackageTypeCode;
    }

    public void setPackageTypeCode(String s) {
        PackageTypeCode = s;
    }

    public String getPackageTypeDesc() {
        return PackageTypeDesc;
    }

    public void setPackageTypeDesc(String s) {
        PackageTypeDesc = s;
    }
}
