package com.uyumsoft.sarcamwhm.models;

import java.util.Date;

public class RecordModel {
    public int RecordModelId = 0;

    public String DocNo = null;

    public Date DocDate = null;

    public String EntityCode = null;
    public String EntityName = null;

    public String WarehouseCode = null;

    public String WarehouseName = null;

    private int DocumentType = 0;

    public RecordModel() {

    }

    public int getRecordModelId() {
        return RecordModelId;
    }

    public void setRecordModelId(int i) {
        RecordModelId = i;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String s) {
        DocNo = s;
    }

    public Date getDocDate() {
        return DocDate;
    }

    public void setDocDate(Date date) {
        DocDate = date;
    }

    public String getEntityCode() {
        return EntityCode;
    }

    public void setEntityCode(String s) {
        EntityCode = s;
    }

    public String getEntityName() {
        return EntityName;
    }

    public void setEntityName(String s) {
        EntityName = s;
    }

    public String getWarehouseCode() {
        return WarehouseCode;
    }

    public void setWarehouseCode(String s) {
        WarehouseCode = s;
    }

    public String getWarehouseName() {
        return WarehouseName;
    }

    public void setWarehouseName(String s) {
        WarehouseName = s;
    }

    public int getDocumentType() {
        return DocumentType;
    }

    public void setDocumentType(int i) {
        DocumentType = i;
    }
}
