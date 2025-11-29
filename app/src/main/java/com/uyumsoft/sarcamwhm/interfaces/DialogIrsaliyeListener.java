package com.uyumsoft.sarcamwhm.interfaces;

import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.VehicleModel;

public interface DialogIrsaliyeListener {
    void onDocTraResult(DoctraModel doctraModel);
    void onVehicleResult(VehicleModel vehicleModel);
}
