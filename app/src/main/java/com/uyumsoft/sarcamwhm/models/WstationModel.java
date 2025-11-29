package com.uyumsoft.sarcamwhm.models;

public class WstationModel {

    private int Id = 0;
    private String WstationCode = "";
    private String Description = "";
    private int WcenterId = 0;
    private String WcenterCode = "";
    private String WcenterDesc = "";
    private int MaterialOutputWhouseId = 0;
    private String MaterialOutputWhouseCode = "";

    public int getId() {
        return Id;
    }

    public void setId(int i) {
        Id = i;
    }

    public String getWstationCode() {
        return WstationCode;
    }

    public void setWstationCode(String s) {
        WstationCode = s;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String s) {
        Description = s;
    }

    public int getWcenterId() {
        return WcenterId;
    }

    public void setWcenterId(int i) {
        WcenterId = i;
    }

    public String getWcenterCode() {
        return WcenterCode;
    }

    public void setWcenterCode(String s) {
        WcenterCode = s;
    }

    public String getWcenterDesc() {
        return WcenterDesc;
    }

    public void setWcenterDesc(String s) {
        WcenterDesc = s;
    }

    public int getMaterialOutputWhouseId() {
        return MaterialOutputWhouseId;
    }

    public void setMaterialOutputWhouseId(int i) {
        MaterialOutputWhouseId = i;
    }

    public String getMaterialOutputWhouseCode() {
        return MaterialOutputWhouseCode;
    }

    public void setMaterialOutputWhouseCode(String s) {
        MaterialOutputWhouseCode = s;
    }
}
