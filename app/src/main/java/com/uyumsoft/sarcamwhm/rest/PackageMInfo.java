package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;

import java.util.ArrayList;
import java.util.List;

public class PackageMInfo {

    public PackageMInfo() {
    }

    private int PackageTraMId = 0;
    private String PackageNo = "";
    private int PackageMId = 0;

    public int getPackageTraMId() {
        return PackageTraMId;
    }

    public void setPackageTraMId(int packageTraMId) {
        PackageTraMId = packageTraMId;
    }

    public String getPackageNo() {
        return PackageNo;
    }

    public void setPackageNo(String packageNo) {
        PackageNo = packageNo;
    }

    public int getPackageMId() {
        return PackageMId;
    }

    public void setPackageMId(int packageMId) {
        PackageMId = packageMId;
    }

    public static ArrayList<BranchWhouseModel> toWhouseList(List<PackageMInfo> packageInfos) {
        ArrayList<BranchWhouseModel> whouseList = new ArrayList<>();
        if (packageInfos != null && packageInfos.size() > 0) {
            for (int i = 0; i < packageInfos.size(); i++) {

                BranchWhouseModel referralOrder = new BranchWhouseModel(
                        packageInfos.get(i).getPackageMId(), 0,
                        packageInfos.get(i).getPackageNo(),
                        "");

                whouseList.add(referralOrder);
            }
        }
        return whouseList;
    }
}
