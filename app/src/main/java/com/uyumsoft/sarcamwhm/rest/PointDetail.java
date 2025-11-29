package com.uyumsoft.sarcamwhm.rest;

public class PointDetail {

    private Integer point_detail_id;
    private Integer control_point_id;
    private  String point_detail_code;

    public PointDetail()  {}

    public Integer getPoint_detail_id() {
        return point_detail_id;
    }

    public void setPoint_detail_id(Integer i) {
        this.point_detail_id = i;
    }

    public Integer getControl_point_id() {
        return control_point_id;
    }

    public void setControl_point_id(Integer i) {
        this.control_point_id = i;
    }

    public String getPoint_detail_code() {
        return point_detail_code;
    }

    public void setPoint_detail_code(String s) {
        this.point_detail_code = s;
    }
}
