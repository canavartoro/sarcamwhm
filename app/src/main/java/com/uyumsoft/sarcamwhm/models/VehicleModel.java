package com.uyumsoft.sarcamwhm.models;

public class VehicleModel {

    private int VehicleId = 0;
    private String Description = "";
    private String LicensePlate = "";

    private String DriverIdentifyNo = "";
    private String DriverName = "";
    private String DriverFamilyName = "";
    private String DriverGsmNo = "";

    public int getVehicleId() {
        return VehicleId;
    }

    public void setVehicleId(int i) {
        VehicleId = i;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String s) {
        Description = s;
    }

    public String getLicensePlate() {
        return LicensePlate;
    }

    public void setLicensePlate(String s) {
        LicensePlate = s;
    }

    public String getDriverIdentifyNo() {
        return DriverIdentifyNo;
    }

    public void setDriverIdentifyNo(String s) {
        DriverIdentifyNo = s;
    }

    public String getDriverName() {
        return DriverName;
    }

    public void setDriverName(String s) {
        DriverName = s;
    }

    public String getDriverFamilyName() {
        return DriverFamilyName;
    }

    public void setDriverFamilyName(String s) {
        DriverFamilyName = s;
    }

    public String getDriverGsmNo() {
        return DriverGsmNo;
    }

    public void setDriverGsmNo(String s) {
        DriverGsmNo = s;
    }
}
