package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;

import java.util.ArrayList;
import java.util.Date;

public class KmkTransferParam extends restParam {

    private Date DocDate = null;
    private String DocNo = "";
    private int DocTraId = 0;
    private String DocTraCode = "";
    private int WstationId  = 0;
    private String WstationCode = "";
    private int MaterialOutputWhouseId = 0;
    private String MaterialOutputWhouseCode = "";
    private int OutputWhouseId = 0;
    private String OutputWhouseCode = "";
    private String Note1 = "";
    private String Note2 = "";

    private ArrayList<KmkTransferDInfo> Details = null;

    public KmkTransferParam(){
        setAction("KMKTransferMethod");
    }

    public Date getDocDate() {
        return DocDate;
    }

    public void setDocDate(Date docDate) {
        DocDate = docDate;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String docNo) {
        DocNo = docNo;
    }

    public int getDocTraId() {
        return DocTraId;
    }

    public void setDocTraId(int docTraId) {
        DocTraId = docTraId;
    }

    public String getDocTraCode() {
        return DocTraCode;
    }

    public void setDocTraCode(String docTraCode) {
        DocTraCode = docTraCode;
    }

    public int getWstationId() {
        return WstationId;
    }

    public void setWstationId(int wstationId) {
        WstationId = wstationId;
    }

    public String getWstationCode() {
        return WstationCode;
    }

    public void setWstationCode(String wstationCode) {
        WstationCode = wstationCode;
    }

    public int getMaterialOutputWhouseId() {
        return MaterialOutputWhouseId;
    }

    public void setMaterialOutputWhouseId(int materialOutputWhouseId) {
        MaterialOutputWhouseId = materialOutputWhouseId;
    }

    public String getMaterialOutputWhouseCode() {
        return MaterialOutputWhouseCode;
    }

    public void setMaterialOutputWhouseCode(String materialOutputWhouseCode) {
        MaterialOutputWhouseCode = materialOutputWhouseCode;
    }

    public int getOutputWhouseId() {
        return OutputWhouseId;
    }

    public void setOutputWhouseId(int outputWhouseId) {
        OutputWhouseId = outputWhouseId;
    }

    public String getOutputWhouseCode() {
        return OutputWhouseCode;
    }

    public void setOutputWhouseCode(String outputWhouseCode) {
        OutputWhouseCode = outputWhouseCode;
    }

    public String getNote1() {
        return Note1;
    }

    public void setNote1(String note1) {
        Note1 = note1;
    }

    public String getNote2() {
        return Note2;
    }

    public void setNote2(String note2) {
        Note2 = note2;
    }

    public ArrayList<KmkTransferDInfo> getDetails() {
        return Details;
    }

    public void setDetails(ArrayList<KmkTransferDInfo> details) {
        Details = details;
    }
}
