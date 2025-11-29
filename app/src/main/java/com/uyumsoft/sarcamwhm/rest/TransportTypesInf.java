package com.uyumsoft.sarcamwhm.rest;

import java.util.List;

public class TransportTypesInf {

    private List<NameIdItem> TransportTypes = null;
    private List<NameIdItem> Transporters = null;

    public TransportTypesInf() {}

    public List<NameIdItem> getTransportTypes() {
        return TransportTypes;
    }

    public void setTransportTypes(List<NameIdItem> l) {
        TransportTypes = l;
    }

    public List<NameIdItem> getTransporters() {
        return Transporters;
    }

    public void setTransporters(List<NameIdItem> l) {
        Transporters = l;
    }
}
