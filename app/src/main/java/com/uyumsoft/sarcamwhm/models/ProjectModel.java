package com.uyumsoft.sarcamwhm.models;

public class ProjectModel {

    public int PROJECT_M_ID;
    public String PROJECT_CODE;
    public String DESCRIPTION;
    public int CO_ID;

    public int getPROJECT_M_ID() {
        return PROJECT_M_ID;
    }

    public void setPROJECT_M_ID(int i) {
        this.PROJECT_M_ID = i;
    }

    public String getPROJECT_CODE() {
        return PROJECT_CODE;
    }

    public void setPROJECT_CODE(String s) {
        this.PROJECT_CODE = s;
    }

    public String getDESCRIPTION() {
        return DESCRIPTION;
    }

    public void setDESCRIPTION(String s) {
        this.DESCRIPTION = s;
    }

    public int getCO_ID() {
        return CO_ID;
    }

    public void setCO_ID(int i) {
        this.CO_ID = i;
    }
}
