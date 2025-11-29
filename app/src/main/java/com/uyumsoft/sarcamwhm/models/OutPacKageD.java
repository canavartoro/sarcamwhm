package com.uyumsoft.sarcamwhm.models;

import java.util.List;

public class OutPacKageD {

    private int ReadLocationId = 0;

    private int ReadSequenceId = 0;

    private int PackageMId = 0;

    private String PackageNo = "";

    private int ItemId = 0;

    private String ItemCode = "";

    private String ItemName = "";

    private int UnitId = 0;

    private String UnitCode = "";

    private double Qty = 0;

    private int LotId = 0;

    private String LotCode = "";

    private int BranchUnitId = 0;

    private String BranchUnitCode = "";

    private double BranchUnitQty = 0;

    private double GrossWeight = 0;

    private double NetWeight = 0;

    private Boolean HasDetail = false;

    private int InputOutput = 0;

    private Boolean Revort = false;

    private String QualityCode = "";

    private int QualityId = 0;

    private String ColorCode = "";

    private int ColorId = 0;

    private String PackageTypeCode = "";

    private int PackageTypeId = 0;

    private int ItemAttribute1Id = 0;

    private int ItemAttribute2Id = 0;

    private int ItemAttribute3Id = 0;

    private String ItemAttribute1Code = "";

    private String ItemAttribute2Code = "";

    private String ItemAttribute3Code = "";

    private double QtyFreePrm = 0;

    private int FreePrmMId = 0;

    private String FreePrmMCode = "";

    private String WhouseCode = "";

    private int WhouseId = 0;

    private String LocationCode = "";

    private int LocationId = 0;

    private double PurchaseToleranceMax = 0;

    private double SalesToleranceMax = 0;

    private double PurchaseToleranceMin = 0;

    private double SalesToleranceMin = 0;

    private int SourceDId = 0;

    private int SourceMId = 0;

    private String ItemAddString01 = "";

    private int EntityId = 0;

    private String EntityName = "";

    private String Barcode = "";

    private String SerialNo = "";

    private double MultiplierBarcodeQty = 0;

    private int SourceApp2 = 0;

    private int PackageDId = 0;

    private List<OutPacKageDBomItem> BomItems;

    private List<SerialMList> SerialMList;

    public int getReadLocationId() {
        return ReadLocationId;
    }

    public void setReadLocationId(int i) {
        ReadLocationId = i;
    }

    public int getReadSequenceId() {
        return ReadSequenceId;
    }

    public void setReadSequenceId(int i) {
        ReadSequenceId = i;
    }

    public int getPackageMId() {
        return PackageMId;
    }

    public void setPackageMId(int i) {
        PackageMId = i;
    }

    public String getPackageNo() {
        return PackageNo;
    }

    public void setPackageNo(String s) {
        PackageNo = s;
    }

    public int getItemId() {
        return ItemId;
    }

    public void setItemId(int i) {
        ItemId = i;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String s) {
        ItemCode = s;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String s) {
        ItemName = s;
    }

    public int getUnitId() {
        return UnitId;
    }

    public void setUnitId(int i) {
        UnitId = i;
    }

    public String getUnitCode() {
        return UnitCode;
    }

    public void setUnitCode(String s) {
        UnitCode = s;
    }

    public double getQty() {
        return Qty;
    }

    public void setQty(double d) {
        Qty = d;
    }

    public int getLotId() {
        return LotId;
    }

    public void setLotId(int lotId) {
        LotId = lotId;
    }

    public String getLotCode() {
        return LotCode;
    }

    public void setLotCode(String s) {
        LotCode = s;
    }

    public int getBranchUnitId() {
        return BranchUnitId;
    }

    public void setBranchUnitId(int i) {
        BranchUnitId = i;
    }

    public String getBranchUnitCode() {
        return BranchUnitCode;
    }

    public void setBranchUnitCode(String s) {
        BranchUnitCode = s;
    }

    public double getBranchUnitQty() {
        return BranchUnitQty;
    }

    public void setBranchUnitQty(double d) {
        BranchUnitQty = d;
    }

    public double getGrossWeight() {
        return GrossWeight;
    }

    public void setGrossWeight(double d) {
        GrossWeight = d;
    }

    public double getNetWeight() {
        return NetWeight;
    }

    public void setNetWeight(double d) {
        NetWeight = d;
    }

    public Boolean getHasDetail() {
        return HasDetail;
    }

    public void setHasDetail(Boolean b) {
        HasDetail = b;
    }

    public int getInputOutput() {
        return InputOutput;
    }

    public void setInputOutput(int i) {
        InputOutput = i;
    }

    public Boolean getRevort() {
        return Revort;
    }

    public void setRevort(Boolean b) {
        Revort = b;
    }

    public String getQualityCode() {
        return QualityCode;
    }

    public void setQualityCode(String s) {
        QualityCode = s;
    }

    public int getQualityId() {
        return QualityId;
    }

    public void setQualityId(int i) {
        QualityId = i;
    }

    public String getColorCode() {
        return ColorCode;
    }

    public void setColorCode(String s) {
        ColorCode = s;
    }

    public int getColorId() {
        return ColorId;
    }

    public void setColorId(int i) {
        ColorId = i;
    }

    public String getPackageTypeCode() {
        return PackageTypeCode;
    }

    public void setPackageTypeCode(String s) {
        PackageTypeCode = s;
    }

    public int getPackageTypeId() {
        return PackageTypeId;
    }

    public void setPackageTypeId(int i) {
        PackageTypeId = i;
    }

    public int getItemAttribute1Id() {
        return ItemAttribute1Id;
    }

    public void setItemAttribute1Id(int i) {
        ItemAttribute1Id = i;
    }

    public int getItemAttribute2Id() {
        return ItemAttribute2Id;
    }

    public void setItemAttribute2Id(int i) {
        ItemAttribute2Id = i;
    }

    public int getItemAttribute3Id() {
        return ItemAttribute3Id;
    }

    public void setItemAttribute3Id(int i) {
        ItemAttribute3Id = i;
    }

    public String getItemAttribute1Code() {
        return ItemAttribute1Code;
    }

    public void setItemAttribute1Code(String s) {
        ItemAttribute1Code = s;
    }

    public String getItemAttribute2Code() {
        return ItemAttribute2Code;
    }

    public void setItemAttribute2Code(String s) {
        ItemAttribute2Code = s;
    }

    public String getItemAttribute3Code() {
        return ItemAttribute3Code;
    }

    public void setItemAttribute3Code(String s) {
        ItemAttribute3Code = s;
    }

    public double getQtyFreePrm() {
        return QtyFreePrm;
    }

    public void setQtyFreePrm(double d) {
        QtyFreePrm = d;
    }

    public int getFreePrmMId() {
        return FreePrmMId;
    }

    public void setFreePrmMId(int i) {
        FreePrmMId = i;
    }

    public String getFreePrmMCode() {
        return FreePrmMCode;
    }

    public void setFreePrmMCode(String s) {
        FreePrmMCode = s;
    }

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String s) {
        WhouseCode = s;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public String getLocationCode() {
        return LocationCode;
    }

    public void setLocationCode(String s) {
        LocationCode = s;
    }

    public int getLocationId() {
        return LocationId;
    }

    public void setLocationId(int i) {
        LocationId = i;
    }

    public double getPurchaseToleranceMax() {
        return PurchaseToleranceMax;
    }

    public void setPurchaseToleranceMax(double d) {
        PurchaseToleranceMax = d;
    }

    public double getSalesToleranceMax() {
        return SalesToleranceMax;
    }

    public void setSalesToleranceMax(double d) {
        SalesToleranceMax = d;
    }

    public double getPurchaseToleranceMin() {
        return PurchaseToleranceMin;
    }

    public void setPurchaseToleranceMin(double d) {
        PurchaseToleranceMin = d;
    }

    public double getSalesToleranceMin() {
        return SalesToleranceMin;
    }

    public void setSalesToleranceMin(double d) {
        SalesToleranceMin = d;
    }

    public int getSourceDId() {
        return SourceDId;
    }

    public void setSourceDId(int i) {
        SourceDId = i;
    }

    public int getSourceMId() {
        return SourceMId;
    }

    public void setSourceMId(int i) {
        SourceMId = i;
    }

    public String getItemAddString01() {
        return ItemAddString01;
    }

    public void setItemAddString01(String s) {
        ItemAddString01 = s;
    }

    public int getEntityId() {
        return EntityId;
    }

    public void setEntityId(int i) {
        EntityId = i;
    }

    public String getEntityName() {
        return EntityName;
    }

    public void setEntityName(String s) {
        EntityName = s;
    }

    public String getBarcode() {
        return Barcode;
    }

    public void setBarcode(String s) {
        Barcode = s;
    }

    public String getSerialNo() {
        return SerialNo;
    }

    public void setSerialNo(String s) {
        SerialNo = s;
    }

    public double getMultiplierBarcodeQty() {
        return MultiplierBarcodeQty;
    }

    public void setMultiplierBarcodeQty(double d) {
        MultiplierBarcodeQty = d;
    }

    public int getSourceApp2() {
        return SourceApp2;
    }

    public void setSourceApp2(int i) {
        SourceApp2 = i;
    }

    public List<OutPacKageDBomItem> getBomItems() {
        return BomItems;
    }

    public void setBomItems(List<OutPacKageDBomItem> l) {
        BomItems = l;
    }

    public List<com.uyumsoft.sarcamwhm.models.SerialMList> getSerialMList() {
        return SerialMList;
    }

    public void setSerialMList(List<com.uyumsoft.sarcamwhm.models.SerialMList> l) {
        SerialMList = l;
    }

    public int getPackageDId() {
        return PackageDId;
    }

    public void setPackageDId(int packageDId) {
        PackageDId = packageDId;
    }
}
