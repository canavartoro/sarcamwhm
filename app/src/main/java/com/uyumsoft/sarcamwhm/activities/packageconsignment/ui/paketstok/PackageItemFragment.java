package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.paketstok;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;

public class PackageItemFragment extends Fragment {

    private PackageItemViewModel homeViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        homeViewModel =
                new ViewModelProvider(this).get(PackageItemViewModel.class);
        View root = inflater.inflate(R.layout.fragment_package_detail, container, false);

        PackageConsignmentActivity.getInstance().setGridPackageItem((ListView)root.findViewById(R.id.gridPackageItem));
        PackageConsignmentActivity.getInstance().setLbSelectPackageInfo((TextView)root.findViewById(R.id.lbSelectPackageInfo));

        return root;
    }

}