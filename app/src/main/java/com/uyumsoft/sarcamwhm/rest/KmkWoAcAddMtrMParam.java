package com.uyumsoft.sarcamwhm.rest;

import java.util.Date;
import java.util.List;

public class KmkWoAcAddMtrMParam extends restParam {
    public KmkWoAcAddMtrMParam() {
        setAction("FindBwhItemBalanceMethod");
    }

    public int WorderAcOpId = 0;
    public int WorderMId = 0;
    private int Metod = 0;
    private int MaterialOutputWhouseId = 0;
    private String MaterialOutputWhouseCode = "";
    private int TargetWhouseId = 0;
    private String TargetWhouseCode = "";
    private Date DocDate = null;
    private String Note1 = "";
    private int WstationId = 0;
    private String WstationCode = "";
    private int DocTraId = 0;
    private String DocNo = "";
    private List<KmkWoAcAddMtrD> Details = null;

    public int getWorderAcOpId() {
        return WorderAcOpId;
    }

    public void setWorderAcOpId(int i) {
        WorderAcOpId = i;
    }

    public int getWorderMId() {
        return WorderMId;
    }

    public void setWorderMId(int i) {
        WorderMId = i;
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

    public int getTargetWhouseId() {
        return TargetWhouseId;
    }

    public void setTargetWhouseId(int i) {
        TargetWhouseId = i;
    }

    public String getTargetWhouseCode() {
        return TargetWhouseCode;
    }

    public void setTargetWhouseCode(String s) {
        TargetWhouseCode = s;
    }

    public Date getDocDate() {
        return DocDate;
    }

    public void setDocDate(Date date) {
        DocDate = date;
    }

    public String getNote1() {
        return Note1;
    }

    public void setNote1(String s) {
        Note1 = s;
    }

    public int getWstationId() {
        return WstationId;
    }

    public void setWstationId(int i) {
        WstationId = i;
    }

    public String getWstationCode() {
        return WstationCode;
    }

    public void setWstationCode(String s) {
        WstationCode = s;
    }

    public int getDocTraId() {
        return DocTraId;
    }

    public void setDocTraId(int i) {
        DocTraId = i;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String s) {
        DocNo = s;
    }

    public List<KmkWoAcAddMtrD> getDetails() {
        return Details;
    }

    public void setDetails(List<KmkWoAcAddMtrD> l) {
        Details = l;
    }

    public int getMetod() {
        return Metod;
    }

    public void setMetod(int i) {
        Metod = i;
    }
}
