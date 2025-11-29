package com.uyumsoft.sarcamwhm.helper;

public class StaticConfig {

    /*
    * ermas
    * 195.175.49.218:85
192.168.3.216:85
    * */

    private static final Boolean _manuelInput = true;
    private static final Boolean _useItemProperty = true;
    private static final Boolean _useItemQuality = true;
    private static final Boolean _useItemLot = true;
    private static final Boolean _eIrsaliye = false;


    public static Boolean getManuelInput() {
        return _manuelInput;
    }

    public static Boolean getUseItemProperty() {
        return _useItemProperty;
    }

    public static Boolean getUseItemQuality() {
        return _useItemQuality;
    }

    public static Boolean getUseItemLot() {
        return _useItemLot;
    }

    public static Boolean getEIrsaliye() {
        return _eIrsaliye;
    }
}
