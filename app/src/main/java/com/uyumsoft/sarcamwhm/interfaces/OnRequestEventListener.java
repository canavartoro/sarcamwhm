package com.uyumsoft.sarcamwhm.interfaces;

import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

public interface OnRequestEventListener<T> {
    void onResult(ServiceResultModel<T> serviceResultModel);
}

