package com.uyumsoft.sarcamwhm.rest;

import java.util.List;

public class PackageTempAddItemInParam extends restParam {

    public PackageTempAddItemInParam() {
        setAction("PackageTempDeleteItemMethod");
    }

    private int SourceApp = 0;
    private int SourceApp2 = 0;
    private int SourceMId = 0;

    private int SourceDId = 0;
    private int SourceM1Id = 0;
    private int WhouseId = 0;
    private List<String> Ids = null;

    private String Barcode = ""; //Barcode
    private String SerialNo = ""; //Seri No
    private Double MultiplierBarcodeQty = 0.0; //Barkod Miktarı Çarpanı - El İle girilen

    private Boolean BomPacKageTraMGetItems = false;
    private int ReadLocationId = 0; //Okuma Raf Id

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

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public List<String> getIds() {
        return Ids;
    }

    public void setIds(List<String> l) {
        Ids = l;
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

    public Boolean getBomPacKageTraMGetItems() {
        return BomPacKageTraMGetItems;
    }

    public void setBomPacKageTraMGetItems(Boolean b) {
        BomPacKageTraMGetItems = b;
    }

    public int getReadLocationId() {
        return ReadLocationId;
    }

    public void setReadLocationId(int i) {
        ReadLocationId = i;
    }
}
