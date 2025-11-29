package com.uyumsoft.sarcamwhm.models;

import java.util.Date;

public class OrderM {

    public int OrderMId = 0;

    public String DocNo = null;

    public String DocDate = null;

    public String DueDate = null;

    public String Note1 = null;

    public String Note2 = null;

    public String Note3 = null;

    private Boolean isSelect = false;

    public OrderM() {}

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

    public Boolean getSelect() {
        return isSelect;
    }

    public void setSelect(Boolean b) {
        isSelect = b;
    }
}
