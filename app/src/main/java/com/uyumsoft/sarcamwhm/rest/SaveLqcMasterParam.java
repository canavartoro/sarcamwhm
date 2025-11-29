package com.uyumsoft.sarcamwhm.rest;

import java.util.List;

public class SaveLqcMasterParam extends restParam {

    private Integer Result;
    private Integer ResultType;

    private MasterQM Master;
    private List<MasterQD> Details;

    private List<String> Files;

    public SaveLqcMasterParam() {
        setAction("SaveLqcMasterMethod");
    }

    public Integer getResult() {
        return Result;
    }

    public Integer getResultType() {
        return ResultType;
    }

    public void setResultType(Integer i) {
        ResultType = i;
    }

    public void setResult(Integer İ) {
        Result = İ;
    }

    public MasterQM getMaster() {
        return Master;
    }

    public void setMaster(MasterQM o) {
        Master = o;
    }

    public List<MasterQD> getDetails() {
        return Details;
    }

    public void setDetails(List<MasterQD> l) {
        Details = l;
    }

    public List<String> getFiles() {
        return Files;
    }

    public void setFiles(List<String> files) {
        Files = files;
    }
}
