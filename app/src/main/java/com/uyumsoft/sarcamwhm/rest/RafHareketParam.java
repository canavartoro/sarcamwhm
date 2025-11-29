package com.uyumsoft.sarcamwhm.rest;

import com.uyumsoft.sarcamwhm.models.RafHareketD;

import java.util.Date;

public class RafHareketParam extends restParam {

    public RafHareketParam() {
        setAction("InsertRafHareketFisiDevam");
    }

    private RafHareketD RafHareketDetail = null;
    private int RafHareketMId = 0;
    private int WhouseId = 0;
    private int Whouse2Id = 0;
    private Date DocDate = null;

    private int ItemId = 0;
    private int UnitId = 0;
    private int LocationId = 0;
    private int LocationId2 = 0;
    private double QtyPrm = 0;

    public RafHareketD getRafHareketDetail() {
        return RafHareketDetail;
    }

    public void setRafHareketDetail(RafHareketD detail) {
        RafHareketDetail = detail;
    }

    public int getRafHareketMId() {
        return RafHareketMId;
    }

    public void setRafHareketMId(int i) {
        RafHareketMId = i;
    }

    public int getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(int i) {
        WhouseId = i;
    }

    public int getWhouse2Id() {
        return Whouse2Id;
    }

    public void setWhouse2Id(int i) {
        Whouse2Id = i;
    }

    public Date getDocDate() {
        return DocDate;
    }

    public void setDocDate(Date date) {
        DocDate = date;
    }

    public int getItemId() {
        return ItemId;
    }

    public void setItemId(int i) {
        ItemId = i;
    }

    public int getUnitId() {
        return UnitId;
    }

    public void setUnitId(int i) {
        UnitId = i;
    }

    public int getLocationId() {
        return LocationId;
    }

    public void setLocationId(int i) {
        LocationId = i;
    }

    public int getLocationId2() {
        return LocationId2;
    }

    public void setLocationId2(int i) {
        LocationId2 = i;
    }

    public double getQtyPrm() {
        return QtyPrm;
    }

    public void setQtyPrm(double d) {
        QtyPrm = d;
    }

}
