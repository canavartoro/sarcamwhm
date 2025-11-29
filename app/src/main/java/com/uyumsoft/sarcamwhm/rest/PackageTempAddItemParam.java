package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.MobileToken;

public class PackageTempAddItemParam extends restParam {

    private int SourceApp = 0;
    private int SourceApp2 = 0;
    private int SourceMId = 0;
    private int SourceDId = 0;
    private int SourceM1Id = 0;
    private String Barcode = "";
    private String SerialNo = "";
    private Double MultiplierBarcodeQty = 0d;
    private int ReadLocationId = 0;

    public PackageTempAddItemParam() {
    }

    public int getSourceApp() {
        return SourceApp;
    }

    public void setSourceApp(int i) {
        SourceApp = i;
    }

    public int getSourceApp2() {
        return SourceApp2;
    }

    public void setSourceApp2(int i) {
        SourceApp2 = i;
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

    public int getSourceM1Id() {
        return SourceM1Id;
    }

    public void setSourceM1Id(int i) {
        SourceM1Id = i;
    }

    public String getBarcode() {
        return Barcode;
    }

    public void setBarcode(String s) {
        Barcode = s;
    }

    public String getSerialNo() {
        return SerialNo;
    }

    public void setSerialNo(String s) {
        SerialNo = s;
    }

    public Double getMultiplierBarcodeQty() {
        return MultiplierBarcodeQty;
    }

    public void setMultiplierBarcodeQty(Double d) {
        MultiplierBarcodeQty = d;
    }

    public int getReadLocationId() {
        return ReadLocationId;
    }

    public void setReadLocationId(int i) {
        ReadLocationId = i;
    }


}
