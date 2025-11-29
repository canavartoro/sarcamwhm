package com.uyumsoft.sarcamwhm.models;

public class ReferralOrderDetail {

    public int SourceDId = 0;

    public int SourceMId = 0;

    public Integer EntityId = 0;

    public String EntityName = null;

    public String DocNo = null;

    public String DocDate = null;

    public Float Qty = null;

    public Float QtyShipping = null;


    public ReferralOrderDetail() {}

    public int getSourceDId() {
        return SourceDId;
    }

    public void setSourceDId(int i) {
        SourceMId = i;
    }

    public int getSourceMId() {
        return SourceMId;
    }

    public void setSourceMId(int i) {
        SourceMId = i;
    }

    public String getDocNo() {
        return DocNo;
    }

    public void setDocNo(String s) {
        DocNo = s;
    }

    public String getDocDate() {
        return DocDate;
    }

    public void setDocDate(String s) {
        DocDate = s;
    }

    public Integer getEntityId() {
        return EntityId;
    }

    public void setEntityId(Integer i) {
        EntityId = i;
    }

    public String getEntityName() {
        return EntityName;
    }

    public void setEntityName(String s) {
        EntityName = s;
    }

    public Float getQty() {
        return Qty;
    }

    public void setQty(Float f) {
        Qty = f;
    }

    public Float getQtyShipping() {
        return QtyShipping;
    }

    public void setQtyShipping(Float f) {
        QtyShipping = f;
    }

}
