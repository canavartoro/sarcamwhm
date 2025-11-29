package com.uyumsoft.sarcamwhm.rest;

public class SaveItemPickingDetailParam extends restParam {

    public SaveItemPickingDetailParam() {
        setAction("SaveItemPickingDetailMethod");
    }

    private int MasterId  = 0;
    private ItemPickingDetail Detail  = null;
    private int DepotId = 0;
    private int PackageTraMId = 0;
    private int PackageMId = 0;

    private Boolean DeleteReadAllRecord =false;

    public int getMasterId() {
        return MasterId;
    }

    public void setMasterId(int masterId) {
        MasterId = masterId;
    }

    public ItemPickingDetail getDetail() {
        return Detail;
    }

    public void setDetail(ItemPickingDetail detail) {
        Detail = detail;
    }

    public int getDepotId() {
        return DepotId;
    }

    public void setDepotId(int i) {
        DepotId = i;
    }

    public int getPackageTraMId() {
        return PackageTraMId;
    }

    public void setPackageTraMId(int i) {
        PackageTraMId = i;
    }

    public int getPackageMId() {
        return PackageMId;
    }

    public void setPackageMId(int i) {
        PackageMId = i;
    }

    public Boolean getDeleteReadAllRecord() {
        return DeleteReadAllRecord;
    }

    public void setDeleteReadAllRecord(Boolean b) {
        DeleteReadAllRecord = b;
    }
}
