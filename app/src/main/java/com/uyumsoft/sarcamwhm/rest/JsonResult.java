package com.uyumsoft.sarcamwhm.rest;

public class JsonResult<T> {

    private Boolean Status;
    private Boolean Version;
    private String Message;
    private Integer RowCount;
    private T Values = null;

    public JsonResult() {}

    public Boolean getStatus() {
        return Status;
    }

    public void setStatus(Boolean b) {
        Status = b;
    }

    public Boolean getVersion() {
        return Version;
    }

    public void setVersion(Boolean b) {
        Version = b;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String s) {
        Message = s;
    }

    public Integer getRowCount() {
        return RowCount;
    }

    public void setRowCount(Integer rowCount) {
        RowCount = rowCount;
    }

    public T getValues() {
        return Values;
    }

    public void setValues(T t) {
        Values = t;
    }
}
