package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.BwhItemModel;

import java.util.ArrayList;
import java.util.List;


public class ItemPickingDetail {

    public ItemPickingDetail() {
    }

    private int Id = 0;
    private int StokId = 0;
    private String StokKod = "";
    private String StokAd = "";
    private int LocationId = 0;
    private String LocationCode = "";
    private double Qty = 0;
    private double QtyShipping = 0;
    private int SourceDId = 0;
    private double QtyRead = 0;
    private Boolean IsReal = false;
    private int ReadUnitId = 0;
    private String ReadUnitCode = "";
    private int UnitId = 0;
    private String UnitCode = "";
    private double QtyReadPrm = 0;
    private int PackageTraDId = 0;
    private int PackageTraMId = 0;
    private Boolean IsFantom = false;
    //private int MyProperty { get; set; }
    private int StokTip = 0; // 1=A, 2=S
    private int ItemAttr1Id = 0;
    private String ItemAttr1Code = ""; //Megasan
    private int ItemAttr2Id = 0;
    private String ItemAttr2Code = ""; //Megasan
    private int ItemAttr3Id = 0;
    private String ItemAttr3Code = ""; //Megasan
    private int QualityId = 0;
    private String QualityCode = ""; //Soybaş
    private int LotId = 0;
    private String LotCode = "";  //Megasan
    private int ColorId = 0;
    private String ColorCode = "";  //Soybaş
    private int PackageTypeId = 0;
    private int SerialMId = 0;
    private int WhouseId = 0; //Megasan
    private String WhouseCode = ""; //Megasan


    private double QtyFreePrm = 0;  //Soybaş
    private double QtyFreeSec = 0; //Soybaş
    private Boolean FreePrmImportant = false; //Önemli Bağ. Birim-1 Soybaş
    private int FreePrmMId = 0;  //Soybaş

    private String Note1 = ""; //Soybaş
    private String Note2 = "";  //Soybaş
    private String Note3 = "";  //Soybaş
    private Boolean IsSubQuality = false;  //Soybaş - Alt Kalite Mi ?
    private List<ItemSubQuality> SubQualityList = null;  //Soybaş -Mal Hazırlama Ana Kalite İse Alt Kalite Listesi.

    private int ParentItemPickingDId = 0;  //Okutma Satırları için Bağlı Olduğu satır numarası.
    private int TempCoDocTraIdWaybill = 0; //Satış Siparişi Varsayılan İrsaliye Hareket Id
    private String TempCoDocTraCodeWaybill =""; //Satış Siparişi Varsayılan İrsaliye Hareket Kodu
    private Boolean TempCoDocTraCodeIsTransfer = false; //Satış Siparişi Varsayılan İrsaliye Hareket Kodu Transfer Mi

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public int getStokId() {
        return StokId;
    }

    public void setStokId(int stokId) {
        StokId = stokId;
    }

    public String getStokKod() {
        return StokKod;
    }

    public void setStokKod(String stokKod) {
        StokKod = stokKod;
    }

    public String getStokAd() {
        return StokAd;
    }

    public void setStokAd(String stokAd) {
        StokAd = stokAd;
    }

    public int getLocationId() {
        return LocationId;
    }

    public void setLocationId(int locationId) {
        LocationId = locationId;
    }

    public String getLocationCode() {
        return LocationCode;
    }

    public void setLocationCode(String locationCode) {
        LocationCode = locationCode;
    }

    public double getQty() {
        return Qty;
    }

    public void setQty(double qty) {
        Qty = qty;
    }

    public double getQtyShipping() {
        return QtyShipping;
    }

    public void setQtyShipping(double qtyShipping) {
        QtyShipping = qtyShipping;
    }

    public int getSourceDId() {
        return SourceDId;
    }

    public void setSourceDId(int sourceDId) {
        SourceDId = sourceDId;
    }

    public double getQtyRead() {
        return QtyRead;
    }

    public void setQtyRead(double qtyRead) {
        QtyRead = qtyRead;
    }

    public Boolean getReal() {
        return IsReal;
    }

    public void setReal(Boolean real) {
        IsReal = real;
    }

    public int getReadUnitId() {
        return ReadUnitId;
    }

    public void setReadUnitId(int readUnitId) {
        ReadUnitId = readUnitId;
    }

    public String getReadUnitCode() {
        return ReadUnitCode;
    }

    public void setReadUnitCode(String readUnitCode) {
        ReadUnitCode = readUnitCode;
    }

    public int getUnitId() {
        return UnitId;
    }

    public void setUnitId(int unitId) {
        UnitId = unitId;
    }

    public String getUnitCode() {
        return UnitCode;
    }

    public void setUnitCode(String unitCode) {
        UnitCode = unitCode;
    }

    public double getQtyReadPrm() {
        return QtyReadPrm;
    }

    public void setQtyReadPrm(double qtyReadPrm) {
        QtyReadPrm = qtyReadPrm;
    }

    public int getPackageTraDId() {
        return PackageTraDId;
    }

    public void setPackageTraDId(int packageTraDId) {
        PackageTraDId = packageTraDId;
    }

    public int getPackageTraMId() {
        return PackageTraMId;
    }

    public void setPackageTraMId(int packageTraMId) {
        PackageTraMId = packageTraMId;
    }

    public Boolean getFantom() {
        return IsFantom;
    }

    public void setFantom(Boolean fantom) {
        IsFantom = fantom;
    }

    public int getStokTip() {
        return StokTip;
    }

    public void setStokTip(int stokTip) {
        StokTip = stokTip;
    }

    public int getItemAttr1Id() {
        return ItemAttr1Id;
    }

    public void setItemAttr1Id(int itemAttr1Id) {
        ItemAttr1Id = itemAttr1Id;
    }

    public String getItemAttr1Code() {
        return ItemAttr1Code;
    }

    public void setItemAttr1Code(String itemAttr1Code) {
        ItemAttr1Code = itemAttr1Code;
    }

    public int getItemAttr2Id() {
        return ItemAttr2Id;
    }

    public void setItemAttr2Id(int itemAttr2Id) {
        ItemAttr2Id = itemAttr2Id;
    }

    public String getItemAttr2Code() {
        return ItemAttr2Code;
    }

    public void setItemAttr2Code(String itemAttr2Code) {
        ItemAttr2Code = itemAttr2Code;
    }

    public int getItemAttr3Id() {
        return ItemAttr3Id;
    }

    public void setItemAttr3Id(int itemAttr3Id) {
        ItemAttr3Id = itemAttr3Id;
    }

    public String getItemAttr3Code() {
        return ItemAttr3Code;
    }

    public void setItemAttr3Code(String itemAttr3Code) {
        ItemAttr3Code = itemAttr3Code;
    }

    public int getQualityId() {
        return QualityId;
    }

    public void setQualityId(int qualityId) {
        QualityId = qualityId;
    }

    public String getQualityCode() {
        return QualityCode;
    }

    public void setQualityCode(String qualityCode) {
        QualityCode = qualityCode;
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

    public void setLotCode(String lotCode) {
        LotCode = lotCode;
    }

    public int getColorId() {
        return ColorId;
    }

    public void setColorId(int colorId) {
        ColorId = colorId;
    }

    public String getColorCode() {
        return ColorCode;
    }

    public void setColorCode(String colorCode) {
        ColorCode = colorCode;
    }

    public int getPackageTypeId() {
        return PackageTypeId;
    }

    public void setPackageTypeId(int packageTypeId) {
        PackageTypeId = packageTypeId;
    }

    public int getSerialMId() {
        return SerialMId;
    }

    public void setSerialMId(int serialMId) {
        SerialMId = serialMId;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int whouseId) {
        WhouseId = whouseId;
    }

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String s) {
        WhouseCode = s;
    }

    public double getQtyFreePrm() {
        return QtyFreePrm;
    }

    public void setQtyFreePrm(double qtyFreePrm) {
        QtyFreePrm = qtyFreePrm;
    }

    public double getQtyFreeSec() {
        return QtyFreeSec;
    }

    public void setQtyFreeSec(double qtyFreeSec) {
        QtyFreeSec = qtyFreeSec;
    }

    public Boolean getFreePrmImportant() {
        return FreePrmImportant;
    }

    public void setFreePrmImportant(Boolean freePrmImportant) {
        FreePrmImportant = freePrmImportant;
    }

    public int getFreePrmMId() {
        return FreePrmMId;
    }

    public void setFreePrmMId(int freePrmMId) {
        FreePrmMId = freePrmMId;
    }

    public String getNote1() {
        return Note1;
    }

    public void setNote1(String note1) {
        Note1 = note1;
    }

    public String getNote2() {
        return Note2;
    }

    public void setNote2(String note2) {
        Note2 = note2;
    }

    public String getNote3() {
        return Note3;
    }

    public void setNote3(String note3) {
        Note3 = note3;
    }

    public Boolean getSubQuality() {
        return IsSubQuality;
    }

    public void setSubQuality(Boolean subQuality) {
        IsSubQuality = subQuality;
    }

    public List<ItemSubQuality> getSubQualityList() {
        return SubQualityList;
    }

    public void setSubQualityList(List<ItemSubQuality> subQualityList) {
        SubQualityList = subQualityList;
    }

    public int getParentItemPickingDId() {
        return ParentItemPickingDId;
    }

    public void setParentItemPickingDId(int parentItemPickingDId) {
        ParentItemPickingDId = parentItemPickingDId;
    }

    public int getTempCoDocTraIdWaybill() {
        return TempCoDocTraIdWaybill;
    }

    public void setTempCoDocTraIdWaybill(int tempCoDocTraIdWaybill) {
        TempCoDocTraIdWaybill = tempCoDocTraIdWaybill;
    }

    public String getTempCoDocTraCodeWaybill() {
        return TempCoDocTraCodeWaybill;
    }

    public void setTempCoDocTraCodeWaybill(String tempCoDocTraCodeWaybill) {
        TempCoDocTraCodeWaybill = tempCoDocTraCodeWaybill;
    }

    public Boolean getTempCoDocTraCodeIsTransfer() {
        return TempCoDocTraCodeIsTransfer;
    }

    public void setTempCoDocTraCodeIsTransfer(Boolean tempCoDocTraCodeIsTransfer) {
        TempCoDocTraCodeIsTransfer = tempCoDocTraCodeIsTransfer;
    }

    public static ArrayList<BwhItemModel> toBwhItemModel(List<ItemPickingDetail> detailList) {
        ArrayList<BwhItemModel> records = new ArrayList<>();
        if (detailList != null && detailList.size() > 0) {
            for (int loop=0;loop<detailList.size();loop++) {
                BwhItemModel model = new BwhItemModel();
                model.ItemCode = detailList.get(loop).getStokKod();
                model.ItemCode = detailList.get(loop).getStokKod();
                model.UnitName = detailList.get(loop).getUnitCode();
                model.Qty = new Float(detailList.get(loop).getQty());
                model.setAddStrin01(detailList.get(loop).LocationCode);
                records.add(model);
            }
        }
        return records;
    }
}
