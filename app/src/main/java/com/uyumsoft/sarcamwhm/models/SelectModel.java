package com.uyumsoft.sarcamwhm.models;

public class SelectModel {
    public int id;
    public String code;
    public String description;
    public Integer master_id;


    public void setId(int i) {
        this.id = i;
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }


    public void setCode(String s) {
        this.code = s;
    }

    public Integer getMaster_id() {
        return master_id;
    }

    public void setMaster_id(Integer i) {
        this.master_id = i;
    }

    public SelectModel(int _id, String _code, String _description, Integer _master_id) {
        this.id = _id;
        this.code = _code;
        this.description = _description;
        this.master_id = _master_id;
    }
}
