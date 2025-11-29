package com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.paketdetay;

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

public class PackageDetailFragment extends Fragment {

    private PackageDetailViewModel notificationsViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        notificationsViewModel =
                new ViewModelProvider(this).get(PackageDetailViewModel.class);
        View root = inflater.inflate(R.layout.fragment_package_item, container, false);

        PackageConsignmentActivity.getInstance().setlbSelectOrderInfo((TextView) root.findViewById(R.id.lbSelectOrderInfo));
        PackageConsignmentActivity.getInstance().setGridPackage((ListView) root.findViewById(R.id.gridPackage));

        return root;
    }

}