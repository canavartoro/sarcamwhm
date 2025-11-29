package com.uyumsoft.sarcamwhm.common;

public class ParamValue {
    private String value;

    public ParamValue(){}

    public ParamValue(String v){
        value = v;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String s) {
        this.value = s;
    }

    public Boolean ToBool() {
        Boolean result = false;
        try {
            result = Boolean.parseBoolean(value);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return result;
    }

    public int ToInt() {
        int result = 0;
        try {
            result = Integer.parseInt(value);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return result;
    }
}