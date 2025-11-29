package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.sevk;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PackageConsignmentViewModel extends ViewModel {

    private MutableLiveData<String> mText;

    public PackageConsignmentViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is sevk fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}