package com.uyumsoft.sanicawhm.activities.sevkiyat.ui.okutulan;

import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetail;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.PackageMInfo;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;

public class OkutulanFragment extends Fragment {

    public OkutulanFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    private ListView lvwOkutulanlar;
    private Button btnSil;
    private int selectIndex = -1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_okutulan, container, false);

        lvwOkutulanlar = root.findViewById(R.id.lvwOkutulanlar);
        lvwOkutulanlar.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                selectIndex = position;
                btnSil.setEnabled(true);
            }
        });
        btnSil = root.findViewById(R.id.btnSil_sevkiyat);
        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteSelected();
            }
        });
        btnSil.setEnabled(false);

        return root;
    }

    private void deleteSelected() {

        if (selectIndex == -1) return;

        getProgress().show();

        ItemPickingDetail detail = SevkiyatActivity.getInstance().getDetails().get(selectIndex);

        SelectParam param = new SelectParam();
        param.setToken(SevkiyatActivity.getInstance().getToken());
        param.setAction("DeleteItemPickingDetailMethod");
        param.setInfoId(detail.getId());
        param.setDepotId(detail.getPackageTraDId());

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null)
                    progress.dismiss();
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<Boolean> result = (JsonResult<Boolean>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null)
                            progress.dismiss();
                        if (result != null && result.getStatus()) {
                            selectIndex = -1;
                            btnSil.setEnabled(false);
                        } else {
                            showMessage(result.getMessage());
                        }
                    }
                });
            }
        }, Boolean.class);
    }

    ProgressDialog progress;

    public ProgressDialog getProgress() {
        if (progress == null) {
            progress = new ProgressDialog(getActivity());
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    public void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                new MainHelper().CallToastMessage(getActivity(), message);
            }
        });
    }
}