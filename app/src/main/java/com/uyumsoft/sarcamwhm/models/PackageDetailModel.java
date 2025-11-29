package com.uyumsoft.sarcamwhm.models;

public class PackageDetailModel {

    public static final int AMBALAJ_TRANSFER = 3;
    public static final int AMBALAJ_SAYIM = 4;
    public static final int AMBALAJ_COZ = 5;
    public static final int AMBALAJ_BUL = 6;
    public static final int AMBALAJLARI_AL = 7;
    public static final int COZ_DEPO = 8;
    public static final int AMBALAJ_OLUSTUR = 9;

    public static final int PALET_OLUSTUR = 10;

    public String PackageNo;
    public int PackageMId;
    public int PackageDId;
    public int LineNo;
    public int ItemId;
    public String ItemCode;
    public String ItemName;
    public int UnitId;
    public String UnitCode;
    public double Qty;
    public int LotId;
    public String LotCode;
    public int LocationId;
    public int Adet;
    public Boolean Selected = false;

    public int ColorId;
    public String ColorCode;
    public int QualityId;
    public String QualityCode;
    public int ItemAttribute1Id;
    public String ItemAttribute1Code;
    public int ItemAttribute2Id;
    public String ItemAttribute2Code;
    public int ItemAttribute3Id;
    public String ItemAttribute3Code;

    public Boolean HasDetail;
    public Boolean Revort;
    public int EntityId;
    public String EntityName;
    public int PackageTypeId;
    public int FreePrmMId;
    public float GrossWeight;

    public float QtyFreePrm ;
    public float QtyFreeSec;
    public float NetWeight;
    public float Tare;
    public String Note;

    public static int getAmbalajTransfer() {
        return AMBALAJ_TRANSFER;
    }

    public static int getAmbalajSayim() {
        return AMBALAJ_SAYIM;
    }

    public static int getAmbalajCoz() {
        return AMBALAJ_COZ;
    }

    public static int getAmbalajBul() {
        return AMBALAJ_BUL;
    }

    public static int getAmbalajlariAl() {
        return AMBALAJLARI_AL;
    }

    public static int getCozDepo() {
        return COZ_DEPO;
    }

    public static int getAmbalajOlustur() {
        return AMBALAJ_OLUSTUR;
    }

    public String getPackageNo() {
        return PackageNo;
    }

    public void setPackageNo(String s) {
        PackageNo = s;
    }

    public int getPackageMId() {
        return PackageMId;
    }

    public void setPackageMId(int i) {
        PackageMId = i;
    }

    public int getPackageDId() {
        return PackageDId;
    }

    public void setPackageDId(int i) {
        PackageDId = i;
    }

    public int getLineNo() {
        return LineNo;
    }

    public void setLineNo(int i) {
        LineNo = i;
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

    public void setLotId(int i) {
        LotId = i;
    }

    public String getLotCode() {
        return LotCode;
    }

    public void setLotCode(String s) {
        LotCode = s;
    }

    public int getLocationId() {
        return LocationId;
    }

    public void setLocationId(int i) {
        LocationId = i;
    }

    public Boolean getSelected() {
        return Selected;
    }

    public void setSelected(Boolean b) {
        Selected = b;
    }

    public int getColorId() {
        return ColorId;
    }

    public void setColorId(int i) {
        ColorId = i;
    }

    public String getColorCode() {
        return ColorCode;
    }

    public void setColorCode(String s) {
        ColorCode = s;
    }

    public int getQualityId() {
        return QualityId;
    }

    public void setQualityId(int i) {
        QualityId = i;
    }

    public String getQualityCode() {
        return QualityCode;
    }

    public void setQualityCode(String s) {
        QualityCode = s;
    }

    public int getItemAttribute1Id() {
        return ItemAttribute1Id;
    }

    public void setItemAttribute1Id(int i) {
        ItemAttribute1Id = i;
    }

    public String getItemAttribute1Code() {
        return ItemAttribute1Code;
    }

    public void setItemAttribute1Code(String s) {
        ItemAttribute1Code = s;
    }

    public int getItemAttribute2Id() {
        return ItemAttribute2Id;
    }

    public void setItemAttribute2Id(int i) {
        ItemAttribute2Id = i;
    }

    public String getItemAttribute2Code() {
        return ItemAttribute2Code;
    }

    public void setItemAttribute2Code(String s) {
        ItemAttribute2Code = s;
    }

    public int getItemAttribute3Id() {
        return ItemAttribute3Id;
    }

    public void setItemAttribute3Id(int i) {
        ItemAttribute3Id = i;
    }

    public String getItemAttribute3Code() {
        return ItemAttribute3Code;
    }

    public void setItemAttribute3Code(String s) {
        ItemAttribute3Code = s;
    }

    public Boolean getHasDetail() {
        return HasDetail;
    }

    public void setHasDetail(Boolean b) {
        HasDetail = b;
    }

    public Boolean getRevort() {
        return Revort;
    }

    public void setRevort(Boolean b) {
        Revort = b;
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

    public int getPackageTypeId() {
        return PackageTypeId;
    }

    public void setPackageTypeId(int i) {
        PackageTypeId = i;
    }

    public int getFreePrmMId() {
        return FreePrmMId;
    }

    public void setFreePrmMId(int i) {
        FreePrmMId = i;
    }

    public float getGrossWeight() {
        return GrossWeight;
    }

    public float getQtyFreePrm() {
        return QtyFreePrm;
    }

    public void setQtyFreePrm(float qtyFreePrm) {
        QtyFreePrm = qtyFreePrm;
    }

    public float getQtyFreeSec() {
        return QtyFreeSec;
    }

    public void setQtyFreeSec(float qtyFreeSec) {
        QtyFreeSec = qtyFreeSec;
    }

    public void setGrossWeight(float f) {
        GrossWeight = f;
    }

    public float getNetWeight() {
        return NetWeight;
    }

    public void setNetWeight(float f) {
        NetWeight = f;
    }

    public float getTare() {
        return Tare;
    }

    public void setTare(float f) {
        Tare = f;
    }

    public String getNote() {
        return Note;
    }

    public void setNote(String s) {
        Note = s;
    }

    public int getAdet() {
        return Adet;
    }

    public void setAdet(int i) {
        Adet = i;
    }
}
