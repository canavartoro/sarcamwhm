package com.uyumsoft.sarcamwhm.models;

import java.util.List;

public class PackageTempAddItemInModel {

    public List<String> Ids  = null;
    public Boolean BomPacKageTraMGetItems = false;
    public Integer WhouseId = 0;

    public List<String> getIds() {
        return Ids;
    }

    public void setIds(List<String> l) {
        Ids = l;
    }

    public Boolean getBomPacKageTraMGetItems() {
        return BomPacKageTraMGetItems;
    }

    public void setBomPacKageTraMGetItems(Boolean b) {
        BomPacKageTraMGetItems = b;
    }

    public Integer getWhouseId() {
        return WhouseId;
    }

    public void setWhouseId(Integer i) {
        WhouseId = i;
    }
}
