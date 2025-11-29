package com.uyumsoft.sarcamwhm.common;

import android.annotation.SuppressLint;
import android.icu.text.SymbolTable;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class UserParamUtility {

    private static UserParamUtility instance = new UserParamUtility(null);

    public static UserParamUtility getInstance() {
        return instance;
    }

    public static void setInstance(String p) {
        instance = new UserParamUtility(p);
    }

    public UserParamUtility(String userparams) {
        if (userparams == null) return;
        String[] datalines = userparams.split("\n");
        if (datalines != null && datalines.length > 0) {
            for (String line : datalines) {
                String[] data = line.split(";");
                if (data != null) {
                    ParamValue paramValue = new ParamValue();
                    KeyParam keyParam = new KeyParam();
                    if (data.length > 0)
                        keyParam.setPageCode(data[0].trim().toUpperCase());
                    if (data.length > 1)
                        keyParam.setKeyCode(data[1].trim().toUpperCase());
                    if (data.length > 2)
                        paramValue.setValue(data[2].trim().toUpperCase());
                    keyValues.put(keyParam, paramValue);
                }
            }
        }
    }

    public ParamValue get(String page, String key) {
        KeyParam o = new KeyParam(page.toUpperCase(), key.toUpperCase());
        if (keyValues.containsKey(o))
            return keyValues.get(o);
        else
            return new ParamValue("");
    }

    HashMap<KeyParam, ParamValue> keyValues = new HashMap<KeyParam, ParamValue>();

}


class KeyParam {
    private String pageCode;
    private String keyCode;

    public KeyParam() {
    }

    public KeyParam(String p, String k) {
        pageCode = p;
        keyCode = k;
    }

    public String getPageCode() {
        return pageCode;
    }

    public void setPageCode(String s) {
        this.pageCode = s;
    }

    public String getKeyCode() {
        return keyCode;
    }

    public void setKeyCode(String keyCode) {
        this.keyCode = keyCode;
    }

    @SuppressLint("NewApi")
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KeyParam keyParam = (KeyParam) o;
        return Objects.equals(pageCode, keyParam.pageCode) && Objects.equals(keyCode, keyParam.keyCode);
    }

    @Override
    public int hashCode() {
        return (pageCode + "-" + keyCode).hashCode();
    }
}
