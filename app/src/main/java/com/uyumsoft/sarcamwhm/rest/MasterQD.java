package com.uyumsoft.sarcamwhm.rest;

import android.widget.ArrayAdapter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class MasterQD {

    private Integer id;
    private Integer lqc_master_id;
    private Integer lqc_d_id;
    private Integer doc_id;
    private String doc_rev_no;
    private Integer point_detail_id;
    private Integer point_detail_id2;
    private Integer control_point_id;
    public String control_point_code;
    public String control_point_desc;
    private Integer point_type;
    private String point_type_desc;
    private Integer unit_id;
    private String unit_code;
    private Double nominal_point_qty;
    private Double utolerance_qty;
    private Double dtolerance_qty;
    private Double max_point_qty;
    private Double max_point_tqty;
    private Double point_qty;
    private Double min_point_qty;
    private Double min_point_tqty;
    private Integer point_result;
    private String sample;
    private Integer sample_no;
    private Integer equipment_id;
    private Integer line_no;
    private List<String> nitel_deger;

    public MasterQD() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer i) {
        this.id = i;
    }

    public Integer getLqc_master_id() {
        return lqc_master_id;
    }

    public void setLqc_master_id(Integer i) {
        this.lqc_master_id = i;
    }

    public Integer getLqc_d_id() {
        return lqc_d_id;
    }

    public void setLqc_d_id(Integer i) {
        this.lqc_d_id = i;
    }

    public Integer getDoc_id() {
        return doc_id;
    }

    public void setDoc_id(Integer i) {
        this.doc_id = i;
    }

    public String getDoc_rev_no() {
        return doc_rev_no;
    }

    public void setDoc_rev_no(String s) {
        this.doc_rev_no = s;
    }

    public Integer getPoint_detail_id() {
        return point_detail_id;
    }

    public void setPoint_detail_id(Integer i) {
        this.point_detail_id = i;
    }

    public Integer getPoint_detail_id2() {
        return point_detail_id2;
    }

    public void setPoint_detail_id2(Integer i) {
        this.point_detail_id2 = i;
    }

    public Integer getControl_point_id() {
        return control_point_id;
    }

    public void setControl_point_id(Integer i) {
        this.control_point_id = i;
    }

    public String getControl_point_code() {
        return control_point_code;
    }

    public void setControl_point_code(String s) {
        this.control_point_code = s;
    }

    public String getControl_point_desc() {
        return control_point_desc;
    }

    public void setControl_point_desc(String s) {
        this.control_point_desc = s;
    }

    public Integer getPoint_type() {
        return point_type;
    }

    public void setPoint_type(Integer i) {
        this.point_type = i;
    }

    public String getPoint_type_desc() {
        return point_type_desc;
    }

    public void setPoint_type_desc(String s) {
        this.point_type_desc = s;
    }

    public Integer getUnit_id() {
        return unit_id;
    }

    public void setUnit_id(Integer i) {
        this.unit_id = i;
    }

    public String getUnit_code() {
        return unit_code;
    }

    public void setUnit_code(String s) {
        this.unit_code = s;
    }

    public Double getNominal_point_qty() {
        return nominal_point_qty;
    }

    public void setNominal_point_qty(Double d) {
        this.nominal_point_qty = d;
    }

    public Double getUtolerance_qty() {
        return utolerance_qty;
    }

    public void setUtolerance_qty(Double d) {
        this.utolerance_qty = d;
    }

    public Double getDtolerance_qty() {
        return dtolerance_qty;
    }

    public void setDtolerance_qty(Double d) {
        this.dtolerance_qty = d;
    }

    public Double getMax_point_qty() {
        return max_point_qty;
    }

    public void setMax_point_qty(Double d) {
        this.max_point_qty = d;
    }

    public Double getMax_point_tqty() {
        return max_point_tqty;
    }

    public void setMax_point_tqty(Double d) {
        this.max_point_tqty = d;
    }

    public Double getPoint_qty() {
        return point_qty;
    }

    public void setPoint_qty(Double d) {
        this.point_qty = d;
    }

    public Double getMin_point_qty() {
        return min_point_qty;
    }

    public void setMin_point_qty(Double d) {
        this.min_point_qty = d;
    }

    public Double getMin_point_tqty() {
        return min_point_tqty;
    }

    public void setMin_point_tqty(Double d) {
        this.min_point_tqty = d;
    }

    public Integer getPoint_result() {
        return point_result;
    }

    public void setPoint_result(Integer i) {
        this.point_result = i;
    }

    public String getSample() {
        return sample;
    }

    public void setSample(String s) {
        this.sample = s;
    }

    public Integer getSample_no() {
        return sample_no;
    }

    public void setSample_no(Integer i) {
        this.sample_no = i;
    }

    public Integer getEquipment_id() {
        return equipment_id;
    }

    public void setEquipment_id(Integer i) {
        this.equipment_id = i;
    }

    public Integer getLine_no() {
        return line_no;
    }

    public void setLine_no(Integer i) {
        this.line_no = i;
    }

    public List<String> getNitel_deger() {
        return nitel_deger;
    }

    public void setNitel_deger(List<String> arr) {
        this.nitel_deger = arr;
    }

    List<String> nameList;
    private int selectedIndex = -1;
    List<PointDetail> pointDetailArrayList = null;

    public List<PointDetail> getNitelDeger() {
        if (pointDetailArrayList == null && nitel_deger != null && nitel_deger.size() > 0) {
            nameList = new ArrayList<>();
            pointDetailArrayList = new ArrayList<>();
            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();

            for (int loop = 0; loop < nitel_deger.size(); loop++) {
                PointDetail p = gson.fromJson(nitel_deger.get(loop), PointDetail.class);
                if (getPoint_result() == p.getPoint_detail_id()) selectedIndex = loop;
                nameList.add(p.getPoint_detail_code());
                pointDetailArrayList.add(p);
            }
        }
        return pointDetailArrayList;
    }

    public List<String> getNameList() {
        return nameList;
    }

    public void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }
}
