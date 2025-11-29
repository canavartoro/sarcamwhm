package com.uyumsoft.sarcamwhm.interfaces;

import com.uyumsoft.sarcamwhm.models.SearchItemModel;

import java.util.ArrayList;

public interface OnCustomEventListener {
    void onEvent();
    void findTempDocumentDList(ArrayList<SearchItemModel> searchItemList);
}
