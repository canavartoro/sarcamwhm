package com.uyumsoft.sarcamwhm.enums;

public enum DocumentType {

    KABUL(20),
    SAYIM(30),
    SEVK(50);

    private int documentType;

    DocumentType(int t) {
        this.documentType = t;
    }

    public int getDocumentType() {
        return documentType;
    }

}
