package com.uyumsoft.sarcamwhm.models;

public class ReferralOrder {

    public int OrderMId = 0;

    public String DocNo = null;

    public String DocDate = null;

    public String DueDate = null;

    public Integer EntityId = 0;

    public String EntityCode = null;

    public String EntityName = null;

    public String ShippingAddress1 = null;

    public String ShippingAddress2 = null;

    public String ShippingAddress3 = null;

    public String TransportTypeCode = null;

    public String TransportTypeDesc = null;

    public String TransporterCode = null;

    public String TransporterDesc = null;

    public String Note1 = null;

    public String Note2 = null;

    public String Note3 = null;

    private Boolean isSelect = false;

    public ReferralOrder() {}

    public int getOrderMId() {
        return OrderMId;
    }

    public void setOrderMId(int i) {
        OrderMId = i;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String s) {
        DocNo = s;
    }

    public String getDocDate() {
        return DocDate;
    }

    public void setDocDate(String s) {
        DocDate = s;
    }

    public String getDueDate() {
        return DueDate;
    }

    public void setDueDate(String s) {
        DueDate = s;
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

    public String getNote3() {
        return Note3;
    }

    public void setNote3(String s) {
        Note3 = s;
    }

    public Integer getEntityId() {
        return EntityId;
    }

    public void setEntityId(Integer i) {
        EntityId = i;
    }

    public String getEntityCode() {
        return EntityCode;
    }

    public void setEntityCode(String s) {
        EntityCode = s;
    }

    public String getEntityName() {
        return EntityName;
    }

    public void setEntityName(String s) {
        EntityName = s;
    }

    public String getShippingAddress1() {
        return ShippingAddress1;
    }

    public void setShippingAddress1(String s) {
        ShippingAddress1 = s;
    }

    public String getShippingAddress2() {
        return ShippingAddress2;
    }

    public void setShippingAddress2(String s) {
        ShippingAddress2 = s;
    }

    public String getShippingAddress3() {
        return ShippingAddress3;
    }

    public void setShippingAddress3(String s) {
        ShippingAddress3 = s;
    }

    public String getTransportTypeCode() {
        return TransportTypeCode;
    }

    public void setTransportTypeCode(String s) {
        TransportTypeCode = s;
    }

    public String getTransportTypeDesc() {
        return TransportTypeDesc;
    }

    public void setTransportTypeDesc(String s) {
        TransportTypeDesc = s;
    }

    public String getTransporterCode() {
        return TransporterCode;
    }

    public void setTransporterCode(String s) {
        TransporterCode = s;
    }

    public String getTransporterDesc() {
        return TransporterDesc;
    }

    public void setTransporterDesc(String s) {
        TransporterDesc = s;
    }

    public Boolean getSelect() {
        return isSelect;
    }

    public void setSelect(Boolean b) {
        isSelect = b;
    }
}
