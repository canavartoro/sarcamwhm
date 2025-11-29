package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.PackageCreateOrderShippingOrderOut;
import com.uyumsoft.sarcamwhm.models.PackageCreateOrderShippingPackageDetailOut;
import com.uyumsoft.sarcamwhm.models.PackageCreateOrderShippingPackageOut;

import java.util.Date;
import java.util.List;

public class PackageCreateOrderShippingParam extends restParam {

    private String Note1 = ""; //İrsaliye Açıklama-1
    private String Note2 = ""; //İrsaliye Açıklama-2
    private String Note3 = ""; //İrsaliye Açıklama-3

    //public int OrderMId { get; set; }
    private int NakliyeSekliId = 0;
    private int NakliyeKoduId = 0;
    private int IrsaliyeKoduId = 0;
    private Date IrsaliyeTarihi = null;
    private String IrsaliyeNo = "";
    private String IrsaliyeSeri = "";
    private String IrsaliyeSiraNo = "";
    private Boolean IsMixedPalet = false; //Karma Palet
    private int SalesPersonId = 0; //Satış Temsilcisi



    //public string IssueTime { get; set; } //E-İrsaliye Düzenleme saati
    //public string StartTime { get; set; } //Fiili Sevk Saati
    //public DateTime ActualDespatchDate { get; set; } //Fiili Sevk Tarihi
    //public string RegisterName { get; set; } //Teslim Eden
    private int VehicleId = 0; //Araç Kodu Id
    private String LicencePlate = ""; //Plaka

    private String DriverName = ""; //Ad
    private String DriverFamilyName = ""; //Soyad
    private String DriverIdentifyNo = ""; //Tckn
    private String DriverGsmNo = ""; //Gsm
    private String TransportEquipment = ""; //Dorse plaka
    private String ShippingDesc1 = ""; //Araç Açıklama
    private int AgainstWhouseId = 0; //Transfer İrsaliyesinde Hedef Depo
    private List<PackageCreateOrderShippingOrderOut> Orders = null;
    private List<PackageCreateOrderShippingPackageOut> Packages = null;
    private List<PackageCreateOrderShippingPackageDetailOut> PackageDetails = null;

    private int SourceMId = 0;
    private int SourceDId = 0;
    private int SourceApp = 0;

    public PackageCreateOrderShippingParam(){
        setAction("PackageCreateOrderShippingMethod");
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

    public int getNakliyeSekliId() {
        return NakliyeSekliId;
    }

    public void setNakliyeSekliId(int i) {
        NakliyeSekliId = i;
    }

    public int getNakliyeKoduId() {
        return NakliyeKoduId;
    }

    public void setNakliyeKoduId(int i) {
        NakliyeKoduId = i;
    }

    public int getIrsaliyeKoduId() {
        return IrsaliyeKoduId;
    }

    public void setIrsaliyeKoduId(int i) {
        IrsaliyeKoduId = i;
    }

    public Date getIrsaliyeTarihi() {
        return IrsaliyeTarihi;
    }

    public void setIrsaliyeTarihi(Date date) {
        IrsaliyeTarihi = date;
    }

    public String getIrsaliyeNo() {
        return IrsaliyeNo;
    }

    public void setIrsaliyeNo(String s) {
        IrsaliyeNo = s;
    }

    public String getIrsaliyeSeri() {
        return IrsaliyeSeri;
    }

    public void setIrsaliyeSeri(String s) {
        IrsaliyeSeri = s;
    }

    public String getIrsaliyeSiraNo() {
        return IrsaliyeSiraNo;
    }

    public void setIrsaliyeSiraNo(String s) {
        IrsaliyeSiraNo = s;
    }

    public Boolean getMixedPalet() {
        return IsMixedPalet;
    }

    public void setMixedPalet(Boolean b) {
        IsMixedPalet = b;
    }

    public int getSalesPersonId() {
        return SalesPersonId;
    }

    public void setSalesPersonId(int i) {
        SalesPersonId = i;
    }

    public int getVehicleId() {
        return VehicleId;
    }

    public void setVehicleId(int i) {
        VehicleId = i;
    }

    public String getLicencePlate() {
        return LicencePlate;
    }

    public void setLicencePlate(String s) {
        LicencePlate = s;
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

    public String getDriverIdentifyNo() {
        return DriverIdentifyNo;
    }

    public void setDriverIdentifyNo(String s) {
        DriverIdentifyNo = s;
    }

    public String getDriverGsmNo() {
        return DriverGsmNo;
    }

    public void setDriverGsmNo(String s) {
        DriverGsmNo = s;
    }

    public String getTransportEquipment() {
        return TransportEquipment;
    }

    public void setTransportEquipment(String s) {
        TransportEquipment = s;
    }

    public String getShippingDesc1() {
        return ShippingDesc1;
    }

    public void setShippingDesc1(String s) {
        ShippingDesc1 = s;
    }

    public int getAgainstWhouseId() {
        return AgainstWhouseId;
    }

    public void setAgainstWhouseId(int i) {
        AgainstWhouseId = i;
    }

    public List<PackageCreateOrderShippingOrderOut> getOrders() {
        return Orders;
    }

    public void setOrders(List<PackageCreateOrderShippingOrderOut> orders) {
        Orders = orders;
    }

    public List<PackageCreateOrderShippingPackageOut> getPackages() {
        return Packages;
    }

    public void setPackages(List<PackageCreateOrderShippingPackageOut> l) {
        Packages = l;
    }

    public List<PackageCreateOrderShippingPackageDetailOut> getPackageDetails() {
        return PackageDetails;
    }

    public void setPackageDetails(List<PackageCreateOrderShippingPackageDetailOut> l) {
        PackageDetails = l;
    }

    public int getSourceMId() {
        return SourceMId;
    }

    public void setSourceMId(int i) {
        SourceMId = i;
    }

    public int getSourceDId() {
        return SourceDId;
    }

    public void setSourceDId(int i) {
        SourceDId = i;
    }

    public int getSourceApp() {
        return SourceApp;
    }

    public void setSourceApp(int i) {
        SourceApp = i;
    }
}
