package com.uyumsoft.sarcamwhm.interfaces;


import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import java.util.ArrayList;

public interface OnCustomQueryEventListener<T> {
    void generateListResult(ServiceResultModel<ArrayList<T>> serviceResultModel);
}
