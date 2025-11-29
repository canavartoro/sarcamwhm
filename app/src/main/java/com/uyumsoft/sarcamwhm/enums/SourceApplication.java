package com.uyumsoft.sarcamwhm.enums;

public enum SourceApplication {
    BAGIMSIZ_SERI("BağımsızSeri", 209),
    STOK("Stok", 210),
    AMBALAJ("Ambalaj", 212),
    SATIS_SIPARISI("SatışSiparişi", 122),
    EL_TERMINALI_READ_BARCODE("ElTerminaliReadBarcode", 110010), //El Terminali-okuma
    EL_TERMINALI_SAVE_BARCODE("ElTerminaliSaveBarcode", 110011),//El Terminali-kaydet
    EL_TERMINALI_IS_EMRI_MAL_TRANSFER("ElTerminaliIsEmriMalTalepTransfer", 110032),//El Terminali-İşEmrine Bağlı Mal Talep Transfer
    EL_TERMINALI_BOYUT_SIPARIS_MAL_HAZIRLAMA("ElTerminaliBoyutSiparisMalHazırlama", 110033);//El Terminali-BoyutSiparisMalHazırlama

    private String stringValue;
    private int intValue;

    SourceApplication(String toString, int value) {
        stringValue = toString;
        intValue = value;
    }

    @Override
    public String toString() {
        return stringValue;
    }

    public int getIntValue() {
        return intValue;
    }
}

