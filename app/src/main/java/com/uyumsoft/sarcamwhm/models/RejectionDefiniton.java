package com.uyumsoft.sarcamwhm.models;

public class RejectionDefiniton {

    private Integer id;//rejection_definiton_id
    private String code;//rejection_code
    private String desc;//rejection_desc
    private Boolean check; // rejection_check
    private Boolean accept;//last_accept

    public RejectionDefiniton() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer i) {
        this.id = i;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String s) {
        this.code = s;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String s) {
        this.desc = s;
    }

    public Boolean getCheck() {
        return check;
    }

    public void setCheck(Boolean b) {
        this.check = b;
    }

    public Boolean getAccept() {
        return accept;
    }

    public void setAccept(Boolean b) {
        this.accept = b;
    }
}
