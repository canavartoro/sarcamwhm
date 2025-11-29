package com.uyumsoft.sarcamwhm.helper;

public class NumberHelper {

    public static float parseFloat(String number) {
        float num = number.isEmpty() ? 0 : Float.parseFloat(number);
        return num;
    }

}
