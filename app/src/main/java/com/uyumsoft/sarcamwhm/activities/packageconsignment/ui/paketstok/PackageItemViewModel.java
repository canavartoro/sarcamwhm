package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.paketstok;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PackageItemViewModel extends ViewModel {

    private MutableLiveData<String> mText;

    public PackageItemViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is home fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}