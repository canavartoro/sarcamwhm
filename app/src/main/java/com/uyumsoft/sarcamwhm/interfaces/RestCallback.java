package com.uyumsoft.sarcamwhm.interfaces;

public interface RestCallback {

    void onFailure(Exception e);

    void onResponse(Object jsonresult);
}
