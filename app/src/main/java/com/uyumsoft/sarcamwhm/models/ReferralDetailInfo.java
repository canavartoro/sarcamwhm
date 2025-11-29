package com.uyumsoft.sarcamwhm.models;

import java.util.Date;

public class ReferralDetailInfo {

    private int ReferralDetailId = 0;
    private int ItemId  = 0;
    private String ItemCode  = "";
    private String ItemName  = "";
    private Double QtyOrder  = 0.0;

    private Double QtyRemainder  = 0.0;
    private Double QtyReferral  = 0.0;
    private Double QtyReferralTotal  = 0.0;
    private Double QtyShipping  = 0.0; // Sevk Emri Miktarı

    private Double QtySum  = 0.0;
    private int WhouseId  = 0;
    private String WhouseCode  = "";
    private Date ArrivalDate  = null;
    private int PackageTypeId  = 0;
    private String PackageTypeCode  = "";
    private String OrderNo  = "";
    private int LotId  = 0;
    private String LotCode  = "";
    private int QtyRead  = 0;
    private int ReferralMasterId  = 0;
    private String Note1  = "";
    private String Note2  = "";
    private String Linetype  = ""; /*   S = 1,M = 2,H = 3*/
    private Double UnitPriceTra  = 0.0;
    private int UnitId = 0;
    private String VatCode= "";
    private String VatStatus = ""; /*Dahil = 1, Hariç = 2*/

    private String QualityCode = "";
    private int QualityId = 0;

    private String ColorCode = "";
    private int ColorId = 0;

    private String ItemAttribute1Code = "";
    private int ItemAttribute1Id = 0;

    private String ItemAttribute2Code = "";
    private int ItemAttribute2Id = 0;

    private String ItemAttribute3Code = "";
    private int ItemAttribute3Id = 0;

    private int SourceDId = 0;

    private String IncotermsName = "";
    private String PaymentMethodDesc = "";

    private String ItemAddString01 = ""; //Stok Kart Ek alan-01

    private int TempCoDocTraIdWaybill = 0; //Satış Siparişi Varsayılan İrsaliye Hareket Id
    private String TempCoDocTraCodeWaybill = ""; //Satış Siparişi Varsayılan İrsaliye Hareket Kodu
    private Boolean IsserialTrack = false; //Seri Takibi

    private Double SalesToleranceMaxSo = 0.0; //Satış Fazla Sevk Yüzdesi.
    private Double UnitFactor = 0.0; //Birim Hassasiyet

    private Boolean TempCoDocTraIsTransfer = false; //Satış Siparişi Varsayılan İrsaliye Transfer mi?

    public int getReferralDetailId() {
        return ReferralDetailId;
    }

    public void setReferralDetailId(int i) {
        ReferralDetailId = i;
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

    public Double getQtyOrder() {
        return QtyOrder;
    }

    public void setQtyOrder(Double d) {
        QtyOrder = d;
    }

    public Double getQtyRemainder() {
        return QtyRemainder;
    }

    public void setQtyRemainder(Double d) {
        QtyRemainder = d;
    }

    public Double getQtyReferral() {
        return QtyReferral;
    }

    public void setQtyReferral(Double d) {
        QtyReferral = d;
    }

    public Double getQtyReferralTotal() {
        return QtyReferralTotal;
    }

    public void setQtyReferralTotal(Double d) {
        QtyReferralTotal = d;
    }

    public Double getQtyShipping() {
        return QtyShipping;
    }

    public void setQtyShipping(Double d) {
        QtyShipping = d;
    }

    public Double getQtySum() {
        return QtySum;
    }

    public void setQtySum(Double d) {
        QtySum = d;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String s) {
        WhouseCode = s;
    }

    public Date getArrivalDate() {
        return ArrivalDate;
    }

    public void setArrivalDate(Date date) {
        ArrivalDate = date;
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

    public String getOrderNo() {
        return OrderNo;
    }

    public void setOrderNo(String s) {
        OrderNo = s;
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

    public int getQtyRead() {
        return QtyRead;
    }

    public void setQtyRead(int i) {
        QtyRead = i;
    }

    public int getReferralMasterId() {
        return ReferralMasterId;
    }

    public void setReferralMasterId(int referralMasterId) {
        ReferralMasterId = referralMasterId;
    }

    public String getNote1() {
        return Note1;
    }

    public void setNote1(String s) {
        Note1 = s;
    }

    public String getNote2() {
        return Note2;
    }

    public void setNote2(String s) {
        Note2 = s;
    }

    public String getLinetype() {
        return Linetype;
    }

    public void setLinetype(String s) {
        Linetype = s;
    }

    public Double getUnitPriceTra() {
        return UnitPriceTra;
    }

    public void setUnitPriceTra(Double d) {
        UnitPriceTra = d;
    }

    public int getUnitId() {
        return UnitId;
    }

    public void setUnitId(int i) {
        UnitId = i;
    }

    public String getVatCode() {
        return VatCode;
    }

    public void setVatCode(String vatCode) {
        VatCode = vatCode;
    }

    public String getVatStatus() {
        return VatStatus;
    }

    public void setVatStatus(String s) {
        VatStatus = s;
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

    public void setColorCode(String colorCode) {
        ColorCode = colorCode;
    }

    public int getColorId() {
        return ColorId;
    }

    public void setColorId(int i) {
        ColorId = i;
    }

    public String getItemAttribute1Code() {
        return ItemAttribute1Code;
    }

    public void setItemAttribute1Code(String s) {
        ItemAttribute1Code = s;
    }

    public int getItemAttribute1Id() {
        return ItemAttribute1Id;
    }

    public void setItemAttribute1Id(int i) {
        ItemAttribute1Id = i;
    }

    public String getItemAttribute2Code() {
        return ItemAttribute2Code;
    }

    public void setItemAttribute2Code(String s) {
        ItemAttribute2Code = s;
    }

    public int getItemAttribute2Id() {
        return ItemAttribute2Id;
    }

    public void setItemAttribute2Id(int i) {
        ItemAttribute2Id = i;
    }

    public String getItemAttribute3Code() {
        return ItemAttribute3Code;
    }

    public void setItemAttribute3Code(String s) {
        ItemAttribute3Code = s;
    }

    public int getItemAttribute3Id() {
        return ItemAttribute3Id;
    }

    public void setItemAttribute3Id(int i) {
        ItemAttribute3Id = i;
    }

    public int getSourceDId() {
        return SourceDId;
    }

    public void setSourceDId(int i) {
        SourceDId = i;
    }

    public String getIncotermsName() {
        return IncotermsName;
    }

    public void setIncotermsName(String s) {
        IncotermsName = s;
    }

    public String getPaymentMethodDesc() {
        return PaymentMethodDesc;
    }

    public void setPaymentMethodDesc(String s) {
        PaymentMethodDesc = s;
    }

    public String getItemAddString01() {
        return ItemAddString01;
    }

    public void setItemAddString01(String s) {
        ItemAddString01 = s;
    }

    public int getTempCoDocTraIdWaybill() {
        return TempCoDocTraIdWaybill;
    }

    public void setTempCoDocTraIdWaybill(int i) {
        TempCoDocTraIdWaybill = i;
    }

    public String getTempCoDocTraCodeWaybill() {
        return TempCoDocTraCodeWaybill;
    }

    public void setTempCoDocTraCodeWaybill(String s) {
        TempCoDocTraCodeWaybill = s;
    }

    public Boolean getIsserialTrack() {
        return IsserialTrack;
    }

    public void setIsserialTrack(Boolean b) {
        IsserialTrack = b;
    }

    public Double getSalesToleranceMaxSo() {
        return SalesToleranceMaxSo;
    }

    public void setSalesToleranceMaxSo(Double d) {
        SalesToleranceMaxSo = d;
    }

    public Double getUnitFactor() {
        return UnitFactor;
    }

    public void setUnitFactor(Double d) {
        UnitFactor = d;
    }

    public Boolean getTempCoDocTraIsTransfer() {
        return TempCoDocTraIsTransfer;
    }

    public void setTempCoDocTraIsTransfer(Boolean b) {
        TempCoDocTraIsTransfer = b;
    }
}
