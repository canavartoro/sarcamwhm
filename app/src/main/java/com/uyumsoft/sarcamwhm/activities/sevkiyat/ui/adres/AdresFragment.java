package com.uyumsoft.sarcamwhm.activities.sevkiyat.ui.adres;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;

public class AdresFragment extends Fragment {

    public AdresFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_adres, container, false);

        TextView textadres1 = root.findViewById(R.id.textadres1_sevkiyat);
        TextView textadres2 = root.findViewById(R.id.textadres2_sevkiyat);
        TextView textadres3 = root.findViewById(R.id.textadres3_sevkiyat);

        TextView textil = root.findViewById(R.id.textil_sevkiyat);
        TextView textilce = root.findViewById(R.id.textilce_sevkiyat);
        TextView textulke = root.findViewById(R.id.textulke_sevkiyat);

        if (SevkiyatActivity.getInstance().getSelectedOrder() != null) {
            textadres1.setText(SevkiyatActivity.getInstance().getSelectedOrder().getAddress1());
            textadres2.setText(SevkiyatActivity.getInstance().getSelectedOrder().getAddress2());
            textadres3.setText(SevkiyatActivity.getInstance().getSelectedOrder().getAddress3());
            textil.setText(SevkiyatActivity.getInstance().getSelectedOrder().getCity());
            textilce.setText(SevkiyatActivity.getInstance().getSelectedOrder().getTown());
            textulke.setText(SevkiyatActivity.getInstance().getSelectedOrder().getCountry());
        }

        return root;
    }
}