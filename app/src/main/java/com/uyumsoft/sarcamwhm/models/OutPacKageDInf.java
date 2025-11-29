package com.uyumsoft.sarcamwhm.models;

import java.util.List;

public class OutPacKageDInf {

    public OutPacKageDInf() {
    }

    public List<OutPacKageD> getTempValues() {
        return TempValues;
    }

    public void setTempValues(List<OutPacKageD> l) {
        TempValues = l;
    }

    public List<OutPacKageD> getTempValuesBarkod() {
        return TempValuesBarkod;
    }

    public void setTempValuesBarkod(List<OutPacKageD> l) {
        TempValuesBarkod = l;
    }

    public List<OutPacKageD> getTempValuesSeri() {
        return TempValuesSeri;
    }

    public void setTempValuesSeri(List<OutPacKageD> l) {
        TempValuesSeri = l;
    }

    public List<OutPacKageD> TempValues = null;
    public List<OutPacKageD> TempValuesBarkod = null;
    public List<OutPacKageD> TempValuesSeri = null;
}
