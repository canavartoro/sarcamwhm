package com.uyumsoft.sarcamwhm.rest;

public class FindPrdWorderParam extends restParam {

    public FindPrdWorderParam(){
        setAction("FindPrdWorderMethod");
    }

    private int WstationId  = 0;

    private String WorderNo = "";

    public int getWstationId() {
        return WstationId;
    }

    public void setWstationId(int i) {
        WstationId = i;
    }

    public String getWorderNo() {
        return WorderNo;
    }

    public void setWorderNo(String s) {
        WorderNo = s;
    }
}
