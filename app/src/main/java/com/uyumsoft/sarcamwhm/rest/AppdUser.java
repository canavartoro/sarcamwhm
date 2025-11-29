package com.uyumsoft.sarcamwhm.rest;

public class AppdUser {

    private Integer us_id;
    private String us_name;
    private String us_surname;
    private String us_username;
    private String txt;

    public AppdUser() {
    }

    public Integer getUs_id() {
        return us_id;
    }

    public void setUs_id(Integer i) {
        this.us_id = i;
    }

    public String getUs_name() {
        return us_name;
    }

    public void setUs_name(String s) {
        this.us_name = s;
    }

    public String getUs_surname() {
        return us_surname;
    }

    public void setUs_surname(String s) {
        this.us_surname = s;
    }

    public String getUs_username() {
        return us_username;
    }

    public void setUs_username(String s) {
        this.us_username = s;
    }

    public String getTxt() {
        return txt;
    }

    public void setTxt(String s) {
        this.txt = s;
    }
}
