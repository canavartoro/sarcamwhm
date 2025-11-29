package com.uyumsoft.sarcamwhm.models;

public class DocTra {
    public DocTra(){}

    private int Id  = 0;
    private String DocTraCode = "";
    private String DocTraDesc  = "";
    private int Status = 0;
    private int PurchaseSales = 0;
    private Boolean IsNotItemRecord = false;
    private int InvoiceType = 0;
    private Boolean IsreasonMondatory = false;
    private Boolean IsTransfer = false;

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getDocTraCode() {
        return DocTraCode;
    }

    public void setDocTraCode(String docTraCode) {
        DocTraCode = docTraCode;
    }

    public String getDocTraDesc() {
        return DocTraDesc;
    }

    public void setDocTraDesc(String docTraDesc) {
        DocTraDesc = docTraDesc;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int status) {
        Status = status;
    }

    public int getPurchaseSales() {
        return PurchaseSales;
    }

    public void setPurchaseSales(int purchaseSales) {
        PurchaseSales = purchaseSales;
    }

    public Boolean getNotItemRecord() {
        return IsNotItemRecord;
    }

    public void setNotItemRecord(Boolean notItemRecord) {
        IsNotItemRecord = notItemRecord;
    }

    public int getInvoiceType() {
        return InvoiceType;
    }

    public void setInvoiceType(int invoiceType) {
        InvoiceType = invoiceType;
    }

    public Boolean getIsreasonMondatory() {
        return IsreasonMondatory;
    }

    public void setIsreasonMondatory(Boolean isreasonMondatory) {
        IsreasonMondatory = isreasonMondatory;
    }

    public Boolean getTransfer() {
        return IsTransfer;
    }

    public void setTransfer(Boolean transfer) {
        IsTransfer = transfer;
    }
}
