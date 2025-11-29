package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;

import java.util.ArrayList;
import java.util.List;

public class RafSayimDetay {
    public RafSayimDetay() {
    }

    private int CycleCountMId = 0;
    private int CycleCountDId = 0;
    private int LocationId = 0;
    private String LocationCode = "";
    private int ItemId = 0;
    private String ItemCode = "";
    private String ItemName = "";
    private double QtyPrm = 0;
    private String UnitCode = "";

    private int ItemAttribute1Id = 0;
    private String ItemAttributeCode1 = "";
    private int ItemAttribute2Id = 0;
    private String ItemAttributeCode2 = "";
    private int ItemAttribute3Id = 0;
    private String ItemAttributeCode3 = "";
    private int QualityId = 0;
    private String QualityCode = "";
    private int ColorId = 0;
    private String ColorCode = "";
    private int LotId = 0;
    private String LotCode = "";
    private String Note1 = "";
    private String Barcode = ""; //barcode yazılacak.
    private String SerialNo = "";

    public static ArrayList<BranchWhouseModel> toWhouseList(List<RafSayimDetay> rafSayimDetays) {
        ArrayList<BranchWhouseModel> whouseList = new ArrayList<>();
        if (rafSayimDetays != null && rafSayimDetays.size() > 0) {
            for (int i = 0; i < rafSayimDetays.size(); i++) {

                BranchWhouseModel referralOrder = new BranchWhouseModel(
                        rafSayimDetays.get(i).getLocationId(),0,
                        rafSayimDetays.get(i).getLocationCode(),
                        StringHelper.numberFormat(rafSayimDetays.get(i).getQtyPrm()));

                whouseList.add(referralOrder);
            }
        }
        return whouseList;
    }

    public int getCycleCountMId() {
        return CycleCountMId;
    }

    public void setCycleCountMId(int cycleCountMId) {
        CycleCountMId = cycleCountMId;
    }

    public int getCycleCountDId() {
        return CycleCountDId;
    }

    public void setCycleCountDId(int cycleCountDId) {
        CycleCountDId = cycleCountDId;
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

    public int getItemId() {
        return ItemId;
    }

    public void setItemId(int itemId) {
        ItemId = itemId;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String s) {
        ItemName = s;
    }

    public double getQtyPrm() {
        return QtyPrm;
    }

    public void setQtyPrm(double qtyPrm) {
        QtyPrm = qtyPrm;
    }

    public String getUnitCode() {
        return UnitCode;
    }

    public void setUnitCode(String unitCode) {
        UnitCode = unitCode;
    }

    public int getItemAttribute1Id() {
        return ItemAttribute1Id;
    }

    public void setItemAttribute1Id(int itemAttribute1Id) {
        ItemAttribute1Id = itemAttribute1Id;
    }

    public String getItemAttributeCode1() {
        return ItemAttributeCode1;
    }

    public void setItemAttributeCode1(String itemAttributeCode1) {
        ItemAttributeCode1 = itemAttributeCode1;
    }

    public int getItemAttribute2Id() {
        return ItemAttribute2Id;
    }

    public void setItemAttribute2Id(int itemAttribute2Id) {
        ItemAttribute2Id = itemAttribute2Id;
    }

    public String getItemAttributeCode2() {
        return ItemAttributeCode2;
    }

    public void setItemAttributeCode2(String itemAttributeCode2) {
        ItemAttributeCode2 = itemAttributeCode2;
    }

    public int getItemAttribute3Id() {
        return ItemAttribute3Id;
    }

    public void setItemAttribute3Id(int itemAttribute3Id) {
        ItemAttribute3Id = itemAttribute3Id;
    }

    public String getItemAttributeCode3() {
        return ItemAttributeCode3;
    }

    public void setItemAttributeCode3(String itemAttributeCode3) {
        ItemAttributeCode3 = itemAttributeCode3;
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

    public String getNote1() {
        return Note1;
    }

    public void setNote1(String note1) {
        Note1 = note1;
    }

    public String getBarcode() {
        return Barcode;
    }

    public void setBarcode(String barcode) {
        Barcode = barcode;
    }

    public String getSerialNo() {
        return SerialNo;
    }

    public void setSerialNo(String serialNo) {
        SerialNo = serialNo;
    }
}
