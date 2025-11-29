package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.paketdetay;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PackageDetailViewModel extends ViewModel {

    private MutableLiveData<String> mText;

    public PackageDetailViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is notifications fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}