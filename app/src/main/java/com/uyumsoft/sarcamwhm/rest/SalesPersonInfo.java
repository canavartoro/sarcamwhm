package com.uyumsoft.sarcamwhm.rest;

public class SalesPersonInfo {
    private int Id =0;
    private String SalesPersonCode ="";
    private String ContactName ="";

    public SalesPersonInfo() {}

    public int getId() {
        return Id;
    }

    public void setId(int i) {
        Id = i;
    }

    public String getSalesPersonCode() {
        return SalesPersonCode;
    }

    public void setSalesPersonCode(String s) {
        SalesPersonCode = s;
    }

    public String getContactName() {
        return ContactName;
    }

    public void setContactName(String s) {
        ContactName = s;
    }
}
