package com.uyumsoft.sarcamwhm.models;

import java.util.Date;
import java.util.List;

public class RafHareketM {

    public RafHareketM(){}

    private DocTra DocTra = null;
    private RafHareketD RafHareketDetay =null;
    private List<RafHareketD> RafHareketDetayList =null;
    private int Id = 0;
    private Date DocDate = null;
    private String DocNo = "";
    private int WhouseId = 0;
    private String WhouseCode = "";
    private int Whouse2Id = 0;
    private String Whouse2Code = "";
    private int UserId = 0;

    private int Branch2Id = 0;
    private int Co2Id = 0;
    private String Note1 = "";
    private String Note2 = "";
    private String Note3 = "";

    public DocTra getDocTra() {
        return DocTra;
    }

    public void setDocTra(DocTra tra) {
        DocTra = tra;
    }

    public RafHareketD getRafHareketDetay() {
        return RafHareketDetay;
    }

    public void setRafHareketDetay(RafHareketD r) {
        RafHareketDetay = r;
    }

    public List<RafHareketD> getRafHareketDetayList() {
        return RafHareketDetayList;
    }

    public void setRafHareketDetayList(List<RafHareketD> l) {
        RafHareketDetayList = l;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public Date getDocDate() {
        return DocDate;
    }

    public void setDocDate(Date date) {
        DocDate = date;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String s) {
        DocNo = s;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public String getWhouseCode() {
        return WhouseCode;
    }

    public void setWhouseCode(String s) {
        WhouseCode = s;
    }

    public int getWhouse2Id() {
        return Whouse2Id;
    }

    public void setWhouse2Id(int i) {
        Whouse2Id = i;
    }

    public String getWhouse2Code() {
        return Whouse2Code;
    }

    public void setWhouse2Code(String s) {
        Whouse2Code = s;
    }

    public int getUserId() {
        return UserId;
    }

    public void setUserId(int i) {
        UserId = i;
    }

    public int getBranch2Id() {
        return Branch2Id;
    }

    public void setBranch2Id(int i) {
        Branch2Id = i;
    }

    public int getCo2Id() {
        return Co2Id;
    }

    public void setCo2Id(int i) {
        Co2Id = i;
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
}
