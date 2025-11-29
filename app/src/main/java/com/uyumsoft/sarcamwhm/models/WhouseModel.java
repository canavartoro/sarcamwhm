package com.uyumsoft.sarcamwhm.models;

public class WhouseModel {

    public int whouse_id;
    public String whouse_code;
    public String whouse_desc;
    public Boolean is_passive;

    public WhouseModel(int whouse_id, String whouse_code, String whouse_desc, Boolean is_passive) {
        this.whouse_id = whouse_id;
        this.whouse_code = whouse_code;
        this.whouse_desc = whouse_desc;
        this.is_passive = is_passive;
    }

    public int getWhouse_id() {
        return whouse_id;
    }

    public void setWhouse_id(int whouse_id) {
        this.whouse_id = whouse_id;
    }

    public String getWhouse_code() {
        return whouse_code;
    }

    public void setWhouse_code(String whouse_code) {
        this.whouse_code = whouse_code;
    }

    public String getWhouse_desc() {
        return whouse_desc;
    }

    public void setWhouse_desc(String whouse_desc) {
        this.whouse_desc = whouse_desc;
    }

    public Boolean getIs_passive() {
        return is_passive;
    }

    public void setIs_passive(Boolean is_passive) {
        this.is_passive = is_passive;
    }
}
