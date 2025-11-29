package com.uyumsoft.sarcamwhm.models;

public class PackageCreateOrderShippingOrderOut {
    private int ReadLocationId = 0; //Okuma Raf Id
    private int ReferralOrdersDId = 0;
    private int LineNo = 0;
    private int ItemId = 0;
    private int WhouseId = 0;
    private Double QtyOrder = 0.0;
    private Double QtyReferral = 0.0;
    private int QualityId = 0;
    private int LotId = 0;
    private int ColorId = 0;
    private int ItemAttribute1Id = 0;
    private int ItemAttribute2Id = 0;
    private int ItemAttribute3Id = 0;

    private int OrderMId = 0;
    private Boolean CreateWaybill = false; /*İrsaliye Kesilecek-Stok Dışındaki Satırlar için-Tüm miktar için İrsaliye kesilir.*/

    public int getReadLocationId() {
        return ReadLocationId;
    }

    public void setReadLocationId(int i) {
        ReadLocationId = i;
    }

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

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public Double getQtyOrder() {
        return QtyOrder;
    }

    public void setQtyOrder(Double d) {
        QtyOrder = d;
    }

    public Double getQtyReferral() {
        return QtyReferral;
    }

    public void setQtyReferral(Double d) {
        QtyReferral = d;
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

    public int getOrderMId() {
        return OrderMId;
    }

    public void setOrderMId(int i) {
        OrderMId = i;
    }

    public Boolean getCreateWaybill() {
        return CreateWaybill;
    }

    public void setCreateWaybill(Boolean b) {
        CreateWaybill = b;
    }
}
