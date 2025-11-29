package com.uyumsoft.sarcamwhm.helper;

import android.net.wifi.aware.IdentityChangedListener;
import android.os.Build;

import java.text.DecimalFormat;
import java.text.Format;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class StringHelper {

    public static String getBarcode(String value) {
        if (value == null) {
            return "";
        }

        if (value.indexOf(";") != -1) {
            return value.substring(0, value.indexOf(";"));
        }
        return value;
    }

    public static boolean stringToBoolean(String value) {
        if (value == null) {
            return false;
        }

        if (value.compareToIgnoreCase("true") == 0 ||
                value.compareToIgnoreCase("1") == 0) {
            return true;
        }

        return false;
    }

    public static float stringToFloat(String value) {
        if (!isEmpty(value)) {
            try {
                return Float.parseFloat(value);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0f;
    }

    public static double stringToDouble(String value) {
        if (!isEmpty(value)) {
            try {
                return Double.parseDouble(value);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0d;
    }

    static DecimalFormat decimalFormat = new DecimalFormat("##.####");
    static NumberFormat usFormatter = NumberFormat.getInstance(new Locale("en", "US"));

    public static double stringToDouble3(String value) {
        if (!isEmpty(value)) {
            try {
                usFormatter.setMaximumFractionDigits(3);
                return usFormatter.parse(value).doubleValue();

                //return Double.parseDouble(String.format("%.3f", Double.parseDouble(value)));
//                return Double.parseDouble(decimalFormat.format(Double.parseDouble(value)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0d;
    }

    public static boolean isEmpty(String value) {
        if (value == null) {
            return true;
        }

        if (value.compareTo("") == 0) {
            return true;
        }

        return false;
    }

    public static boolean isNull(String value) {
        if (value == null) {
            return true;
        }

        return false;
    }

    public static String numberFormat(double d) {
        return new DecimalFormat("#.##").format(d);
    }

    public static String numberFormat3(double d) {
        return String.format("%.3f", d).replace(",",".");// new DecimalFormat("#.##").format(d);
    }

    public static String convertTime(long time) {
        Date date = new Date(time);
        Format format = new SimpleDateFormat("yyyy MM dd HH:mm:ss");
        return format.format(date);
    }

    public static String convertTime(Date date) {
        Format format = new SimpleDateFormat("yyyy MM dd");
        return format.format(date);
    }

    public static String formatDateString(String date) {
        Format format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        Format format1 = new SimpleDateFormat("yyyy MM dd");

        Date date1 = new Date();
        try {
            date1 = ((SimpleDateFormat) format).parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return format1.format(date1);
    }


    public static String getDateString(int dayOfMonth, int month, int year) {
        month += 1;
        String temp = ("0" + month);
        String monthString = temp.substring(temp.length() - 2);
        temp = "0" + dayOfMonth;
        String dayString = temp.substring(temp.length() - 2);
        return dayString + "/" + monthString + "/" + year;
    }

    public static Boolean isAlphabetic(char c) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            return Character.isAlphabetic(c);
        } else {
            return (c >= 'a' && c <= 'z') ||
                    (c >= 'A' && c <= 'Z');
        }
    }

}
