package com.uyumsoft.sarcamwhm.models;

public class HandsetParamModel {

    public String PageCode;
    public String KeyCode;
    public String Value;

    public HandsetParamModel(String PageCode, String KeyCode, String Value) {
        this.PageCode = PageCode;
        this.KeyCode = KeyCode;
        this.Value = Value;
    }
    
    public String getPageCode() {
        return PageCode;
    }

    public void setPageCode(String s) {
        this.PageCode = s;
    }

    public String getKeyCode() {
        return KeyCode;
    }

    public void setKeyCode(String s) {
        this.KeyCode = s;
    }

    public String getValue() {
        return Value;
    }

    public void setValue(String s) {
        this.Value = s;
    }

}
