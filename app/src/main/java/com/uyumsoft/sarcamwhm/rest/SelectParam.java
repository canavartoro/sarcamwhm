package com.uyumsoft.sarcamwhm.rest;

import java.util.Date;

public class SelectParam extends restParam {

    private String Filter = "";
    private int DepotId  = 0;
    private int InfoId = 0;
    private Date SearchDate  = null;
    private String SearchEntity  = "";
    private int IsItemPicking = 0;
    private Boolean GetBaseInfo = false;

    public SelectParam() {}

    public String getFilter() {
        return Filter;
    }

    public void setFilter(String s) {
        Filter = s;
    }

    public int getDepotId() {
        return DepotId;
    }

    public void setDepotId(int i) {
        DepotId = i;
    }

    public int getInfoId() {
        return InfoId;
    }

    public void setInfoId(int i) {
        InfoId = i;
    }

    public Date getSearchDate() {
        return SearchDate;
    }

    public void setSearchDate(Date date) {
        SearchDate = date;
    }

    public String getSearchEntity() {
        return SearchEntity;
    }

    public void setSearchEntity(String s) {
        SearchEntity = s;
    }

    public int getIsItemPicking() {
        return IsItemPicking;
    }

    public void setIsItemPicking(int i) {
        IsItemPicking = i;
    }

    public Boolean getGetBaseInfo() {
        return GetBaseInfo;
    }

    public void setGetBaseInfo(Boolean b) {
        GetBaseInfo = b;
    }
}
