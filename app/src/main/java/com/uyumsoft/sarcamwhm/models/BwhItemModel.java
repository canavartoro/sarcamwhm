package com.uyumsoft.sarcamwhm.models;

public class BwhItemModel {

    public int BhwItemId;
    public int ItemId;
    public String ItemCode;
    public String ItemName;
    public String WhouseCode;
    public String WhouseName;
    public String UnitName;
    public int UnitId;
    public Float Qty;
    public String AddStrin01;

    private int Attribute1Id;
    private String Attribute1Code;
    private int Attribute2Id;
    private String Attribute2Code;
    private int Attribute3Id;
    private String Attribute3Code;
    private int QualityId;
    private String QualityCode;
    private int LotId;
    private String LotCode;


    /*private int ITEM_COUNT;
    private String ITEM_PROPERTY_1;
    private String ITEM_PROPERTY_2;
    private String ITEM_PROPERTY_3;
    private String ITEM_QUALITY;
    private String ITEM_LOT;*/

    public BwhItemModel() {}

    public BwhItemModel(int bhwItemId, int itemId, String itemCode, String itemName, String whouseCode, String whouseName, String unitName, Float qty,
                        int attribute1Id, String attribute1Code,int attribute2Id, String attribute2Code, int attribute3Id, String attribute3Code,
                        int qualityId, String qualityCode, int lotId, String lotCode) {
        BhwItemId = bhwItemId;
        ItemId = itemId;
        ItemCode = itemCode;
        ItemName = itemName;
        WhouseCode = whouseCode;
        WhouseName = whouseName;
        UnitName = unitName;
        Qty = qty;
        Attribute1Id = attribute1Id;
        Attribute1Code = attribute1Code;
        Attribute2Id = attribute2Id;
        Attribute2Code = attribute2Code;
        Attribute3Id = attribute3Id;
        Attribute3Code = attribute3Code;
        QualityId = qualityId;
        QualityCode = qualityCode;
        LotId = lotId;
        LotCode = lotCode;
    }

    public int getBhwItemId() {
        return BhwItemId;
    }

    public void setBhwItemId(int i) {
        BhwItemId = i;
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

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String s) {
        WhouseCode = s;
    }

    public String getWhouseName() {
        return WhouseName;
    }

    public void setWhouseName(String s) {
        WhouseName = s;
    }

    public String getUnitName() {
        return UnitName;
    }

    public void setUnitName(String s) {
        UnitName = s;
    }

    public Float getQty() {
        return Qty;
    }

    public void setQty(Float f) {
        Qty = f;
    }

    public int getAttribute1Id() {
        return Attribute1Id;
    }

    public void setAttribute1Id(int i) {
        Attribute1Id = i;
    }

    public String getAttribute1Code() {
        return Attribute1Code;
    }

    public void setAttribute1Code(String s) {
        Attribute1Code = s;
    }

    public int getAttribute2Id() {
        return Attribute2Id;
    }

    public void setAttribute2Id(int i) {
        Attribute2Id = i;
    }

    public String getAttribute2Code() {
        return Attribute2Code;
    }

    public void setAttribute2Code(String s) {
        Attribute2Code = s;
    }

    public int getAttribute3Id() {
        return Attribute3Id;
    }

    public void setAttribute3Id(int id) {
        Attribute3Id = id;
    }

    public String getAttribute3Code() {
        return Attribute3Code;
    }

    public void setAttribute3Code(String s) {
        Attribute3Code = s;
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

    public int getLotId() {
        return LotId;
    }

    public void setLotId(int id) {
        LotId = id;
    }

    public String getLotCode() {
        return LotCode;
    }

    public void setLotCode(String s) {
        LotCode = s;
    }

    public String getAddStrin01() {
        return AddStrin01;
    }

    public void setAddStrin01(String s) {
        AddStrin01 = s;
    }

    /* public int getITEM_COUNT() {
        return ITEM_COUNT;
    }

    public int getUnitId() {
        return UnitId;
    }

    public String getITEM_LOT() {
        return ITEM_LOT;
    }

    public String getITEM_PROPERTY_1() {
        return ITEM_PROPERTY_1;
    }

    public String getITEM_PROPERTY_2() {
        return ITEM_PROPERTY_2;
    }

    public void setUnitId(int unitId) {
        UnitId = unitId;
    }

    public String getITEM_PROPERTY_3() {
        return ITEM_PROPERTY_3;
    }

    public String getITEM_QUALITY() {
        return ITEM_QUALITY;
    }

    public void setITEM_COUNT(int ITEM_COUNT) {
        this.ITEM_COUNT = ITEM_COUNT;
    }

    public void setITEM_LOT(String ITEM_LOT) {
        this.ITEM_LOT = ITEM_LOT;
    }

    public void setITEM_PROPERTY_1(String ITEM_PROPERTY_1) {
        this.ITEM_PROPERTY_1 = ITEM_PROPERTY_1;
    }

    public void setITEM_PROPERTY_2(String ITEM_PROPERTY_2) {
        this.ITEM_PROPERTY_2 = ITEM_PROPERTY_2;
    }

    public void setITEM_PROPERTY_3(String ITEM_PROPERTY_3) {
        this.ITEM_PROPERTY_3 = ITEM_PROPERTY_3;
    }

    public void setITEM_QUALITY(String ITEM_QUALITY) {
        this.ITEM_QUALITY = ITEM_QUALITY;
    }*/
}
