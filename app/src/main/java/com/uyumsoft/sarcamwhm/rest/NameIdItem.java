package com.uyumsoft.sarcamwhm.rest;

public class NameIdItem {

    private int Id = 0;
    private String Name = "";
    private int UnitId = 0;
    private String UnitCode = "";
    private int InventoryStatus = 0;
    private double ToleranceMaxPo = 0d;
    private double QtyMaxInv = 0;
    private int SerialMId = 0;
    private String SerialNo = "";
    private Boolean IsIsLocNegative = false;

    public NameIdItem() {
    }

    public int getId() {
        return Id;
    }

    public void setId(int i) {
        Id = i;
    }

    public String getName() {
        return Name;
    }

    public void setName(String s) {
        Name = s;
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

    public int getInventoryStatus() {
        return InventoryStatus;
    }

    public void setInventoryStatus(int i) {
        InventoryStatus = i;
    }

    public double getToleranceMaxPo() {
        return ToleranceMaxPo;
    }

    public void setToleranceMaxPo(double d) {
        ToleranceMaxPo = d;
    }

    public double getQtyMaxInv() {
        return QtyMaxInv;
    }

    public void setQtyMaxInv(double d) {
        QtyMaxInv = d;
    }

    public int getSerialMId() {
        return SerialMId;
    }

    public void setSerialMId(int i) {
        SerialMId = i;
    }

    public String getSerialNo() {
        return SerialNo;
    }

    public void setSerialNo(String s) {
        SerialNo = s;
    }

    public Boolean getIsLocNegative() {
        return IsIsLocNegative;
    }

    public void setIsLocNegative(Boolean b) {
        IsIsLocNegative = b;
    }
}
