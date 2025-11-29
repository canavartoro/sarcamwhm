package com.uyumsoft.sarcamwhm.models;

import java.util.ArrayList;
import java.util.Date;

public class PackageFilterModel {

    public PackageFilterModel() {
        PackageDList = new ArrayList<>();
    }

    public int ProcessType = 0;
    public String PackageNo = "";
    public int PackageDId = 0;
    public int WhouseId = 0;
    public int Whouse2Id = 0;
    public int LocationId = 0;
    public int PackageTypeId;
    public String PackageTypeCode = "";
    public Date DocDate = null;
    public String DocNo = "";
    public String Note = "";
    public Boolean Print = false;
    public ArrayList<PackageDetailModel> PackageDList;
    public PackageDetailModel PackageM;

    public String getPackageNo() {
        return PackageNo;
    }

    public void setPackageNo(String s) {
        PackageNo = s;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public int getWhouse2Id() {
        return Whouse2Id;
    }

    public void setWhouse2Id(int i) {
        Whouse2Id = i;
    }

    public int getLocationId() {
        return LocationId;
    }

    public void setLocationId(int i) {
        LocationId = i;
    }

    public Date getDocDate() {
        return DocDate;
    }

    public void setDocDate(Date d) {
        DocDate = d;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String s) {
        DocNo = s;
    }

    public int getPackageTypeId() {
        return PackageTypeId;
    }

    public void setPackageTypeId(int packageTypeId) {
        PackageTypeId = packageTypeId;
    }

    public ArrayList<PackageDetailModel> getPackageDList() {
        return PackageDList;
    }

    public void setPackageDList(ArrayList<PackageDetailModel> a) {
        PackageDList = a;
    }

    public String getNote() {
        return Note;
    }

    public void setNote(String s) {
        Note = s;
    }

    public int getProcessType() {
        return ProcessType;
    }

    public void setProcessType(int processType) {
        ProcessType = processType;
    }

    public int getPackageDId() {
        return PackageDId;
    }

    public void setPackageDId(int packageDId) {
        PackageDId = packageDId;
    }

    public Boolean getPrint() {
        return Print;
    }

    public void setPrint(Boolean print) {
        Print = print;
    }

    public PackageDetailModel getPackageM() {
        return PackageM;
    }

    public void setPackageM(PackageDetailModel p) {
        PackageM = p;
    }

    public String getPackageTypeCode() {
        return PackageTypeCode;
    }

    public void setPackageTypeCode(String packageTypeCode) {
        PackageTypeCode = packageTypeCode;
    }
}
