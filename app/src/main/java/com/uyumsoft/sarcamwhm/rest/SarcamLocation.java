package com.uyumsoft.sarcamwhm.rest;

public class SarcamLocation {
    public SarcamLocation() {
    }

    private Integer sarcam_location_id;
    private String location_code;
    private String description;
    private Integer whouse_id;
    private String whouse_code;
    private String whouse_desc;

    public Integer getSarcam_location_id() {
        return sarcam_location_id;
    }

    public void setSarcam_location_id(Integer i) {
        this.sarcam_location_id = i;
    }

    public String getLocation_code() {
        return location_code;
    }

    public void setLocation_code(String s) {
        this.location_code = s;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String s) {
        this.description = s;
    }

    public Integer getWhouse_id() {
        return whouse_id;
    }

    public void setWhouse_id(Integer i) {
        this.whouse_id = i;
    }

    public String getWhouse_code() {
        return whouse_code;
    }

    public void setWhouse_code(String s) {
        this.whouse_code = s;
    }

    public String getWhouse_desc() {
        return whouse_desc;
    }

    public void setWhouse_desc(String s) {
        this.whouse_desc = s;
    }
}
