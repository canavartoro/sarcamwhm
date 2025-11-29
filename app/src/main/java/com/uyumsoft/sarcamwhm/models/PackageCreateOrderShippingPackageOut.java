package com.uyumsoft.sarcamwhm.models;

public class PackageCreateOrderShippingPackageOut {
    private int ReferralOrdersDId = 0;
    private int LineNo = 0;
    private int ItemId = 0;
    private int PackageMid = 0;
    private Double Qty = 0.0;
    private Double QtyFreePrm = 0.0;
    private int FreePrmMId = 0;
    private int QualityId = 0;
    private int LotId = 0;
    private int ColorId = 0;
    private int ItemAttribute1Id = 0;
    private int ItemAttribute2Id = 0;
    private int ItemAttribute3Id = 0;

    private int SourceApp2 = 0; //Amb : 212, Ser
    private String Barcode = ""; //Barkod - Ean Barkod
    private String SerialNo = ""; //Seri Bilgisi.
    private int ReadLocationId = 0; //Okuma Raf Id

    public int getReferralOrdersDId() {
        return ReferralOrdersDId;
    }

    public void setReferralOrdersDId(int i) {
        ReferralOrdersDId = i;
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

    public int getPackageMid() {
        return PackageMid;
    }

    public void setPackageMid(int i) {
        PackageMid = i;
    }

    public Double getQty() {
        return Qty;
    }

    public void setQty(Double d) {
        Qty = d;
    }

    public Double getQtyFreePrm() {
        return QtyFreePrm;
    }

    public void setQtyFreePrm(Double d) {
        QtyFreePrm = d;
    }

    public int getFreePrmMId() {
        return FreePrmMId;
    }

    public void setFreePrmMId(int i) {
        FreePrmMId = i;
    }

    public int getQualityId() {
        return QualityId;
    }

    public void setQualityId(int i) {
        QualityId = i;
    }

    public int getLotId() {
        return LotId;
    }

    public void setLotId(int i) {
        LotId = i;
    }

    public int getColorId() {
        return ColorId;
    }

    public void setColorId(int i) {
        ColorId = i;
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

    public int getSourceApp2() {
        return SourceApp2;
    }

    public void setSourceApp2(int i) {
        SourceApp2 = i;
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

    public int getReadLocationId() {
        return ReadLocationId;
    }

    public void setReadLocationId(int i) {
        ReadLocationId = i;
    }
}
