package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.MobileToken;

public class restParam {

    private MobileToken Token = null;
    private String action = null;

    public restParam() {}

    public MobileToken getToken() {
        return Token;
    }

    public void setToken(MobileToken t) {
        Token = t;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String s) {
        this.action = s;
    }
}
