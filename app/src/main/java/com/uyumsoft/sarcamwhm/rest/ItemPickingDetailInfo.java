package com.uyumsoft.sarcamwhm.rest;

import java.util.List;

public class ItemPickingDetailInfo {

    public ItemPickingDetailInfo() {
    }

    private List<ItemPickingDetail> Details = null;

    private List<PackageMInfo> Packages = null;

    public List<ItemPickingDetail> getDetails() {
        return Details;
    }

    public void setDetails(List<ItemPickingDetail> details) {
        Details = details;
    }

    public List<PackageMInfo> getPackages() {
        return Packages;
    }

    public void setPackages(List<PackageMInfo> packages) {
        Packages = packages;
    }
}
