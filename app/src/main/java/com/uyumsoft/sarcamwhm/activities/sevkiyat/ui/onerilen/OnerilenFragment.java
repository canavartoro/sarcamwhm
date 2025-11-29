package com.uyumsoft.sarcamwhm.activities.sevkiyat.ui.onerilen;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.adapters.BwhItemInfoAdapter;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetail;

import java.util.ArrayList;

public class OnerilenFragment extends Fragment {

    public OnerilenFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    private ListView lvwOnerilenler;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_onerilen, container, false);

        lvwOnerilenler = root.findViewById(R.id.lvwOnerilenler);
        if (SevkiyatActivity.getInstance().getDetails() != null) {
            ArrayList<BwhItemModel> records = ItemPickingDetail.toBwhItemModel(SevkiyatActivity.getInstance().getDetails());
            BwhItemInfoAdapter adapter = new BwhItemInfoAdapter(getActivity(),records);
            lvwOnerilenler.setAdapter(adapter);
        }

        return root;
    }
}