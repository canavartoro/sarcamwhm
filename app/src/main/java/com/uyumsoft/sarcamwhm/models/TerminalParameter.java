package com.uyumsoft.sarcamwhm.models;

public class TerminalParameter {

    private Integer terminal_parameters_id;
    private Boolean count_open_close;
    private Integer barcode_qty;
    private Integer ar_reason_id;
    private String procedure_name;
    private Double report_code;
    private Integer co_id;
    private Integer branch_id;
    private Integer ar_reason_id1;
    private Integer ar_reason_id2;
    private String procedure_name1;
    private String procedure_name2;
    private Double report_code1;
    private Double report_code2;
    private Integer image_qlt_rate;

    public TerminalParameter() {}

    public Integer getTerminal_parameters_id() {
        return terminal_parameters_id;
    }

    public void setTerminal_parameters_id(Integer i) {
        this.terminal_parameters_id = i;
    }

    public Boolean getCount_open_close() {
        return count_open_close;
    }

    public void setCount_open_close(Boolean b) {
        this.count_open_close = b;
    }

    public Integer getBarcode_qty() {
        return barcode_qty;
    }

    public void setBarcode_qty(Integer i) {
        this.barcode_qty = i;
    }

    public Integer getAr_reason_id() {
        return ar_reason_id;
    }

    public void setAr_reason_id(Integer i) {
        this.ar_reason_id = i;
    }

    public String getProcedure_name() {
        return procedure_name;
    }

    public void setProcedure_name(String s) {
        this.procedure_name = s;
    }

    public Double getReport_code() {
        return report_code;
    }

    public void setReport_code(Double d) {
        this.report_code = d;
    }

    public Integer getCo_id() {
        return co_id;
    }

    public void setCo_id(Integer i) {
        this.co_id = i;
    }

    public Integer getBranch_id() {
        return branch_id;
    }

    public void setBranch_id(Integer i) {
        this.branch_id = i;
    }

    public Integer getAr_reason_id1() {
        return ar_reason_id1;
    }

    public void setAr_reason_id1(Integer i) {
        this.ar_reason_id1 = i;
    }

    public Integer getAr_reason_id2() {
        return ar_reason_id2;
    }

    public void setAr_reason_id2(Integer i) {
        this.ar_reason_id2 = i;
    }

    public String getProcedure_name1() {
        return procedure_name1;
    }

    public void setProcedure_name1(String s) {
        this.procedure_name1 = s;
    }

    public String getProcedure_name2() {
        return procedure_name2;
    }

    public void setProcedure_name2(String s) {
        this.procedure_name2 = s;
    }

    public Double getReport_code1() {
        return report_code1;
    }

    public void setReport_code1(Double d) {
        this.report_code1 = d;
    }

    public Double getReport_code2() {
        return report_code2;
    }

    public void setReport_code2(Double d) {
        this.report_code2 = d;
    }

    public Integer getImage_qlt_rate() {
        return image_qlt_rate;
    }

    public void setImage_qlt_rate(Integer i) {
        image_qlt_rate = i;
    }
}
