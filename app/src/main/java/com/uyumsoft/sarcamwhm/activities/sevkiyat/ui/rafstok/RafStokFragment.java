package com.uyumsoft.sarcamwhm.activities.sevkiyat.ui.rafstok;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectSevkiyatActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.adapters.DetailsAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetailInfo;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.RafSayimDetay;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.SevkiyatInfo;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.List;

public class RafStokFragment extends Fragment {

    ListView lvwOther;


    public RafStokFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_raf_stok, container, false);

        lvwOther = root.findViewById(R.id.lvwOther);

        if (SevkiyatActivity.getInstance().getSelectedPickingDetail() != null) {
            GetItemQty();
        }

        return root;
    }

    private void GetItemQty() {

        SevkiyatActivity.getInstance().getProgress().show();

        SelectParam param = new SelectParam();
        param.setToken(SevkiyatActivity.getInstance().getToken());
        param.setAction("GetItemQtyMethod");
        param.setDepotId(SevkiyatActivity.getInstance().getToken().getWhouseId());
        param.setInfoId(SevkiyatActivity.getInstance().getSelectedPickingDetail().getStokId());

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (SevkiyatActivity.getInstance().getProgress() != null) SevkiyatActivity.getInstance().getProgress().dismiss();
                SevkiyatActivity.getInstance().showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<List<RafSayimDetay>> result = (JsonResult<List<RafSayimDetay>>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (SevkiyatActivity.getInstance().getProgress() != null) SevkiyatActivity.getInstance().getProgress().dismiss();
                        if (result != null && result.getStatus() && result.getValues() != null) {

                            ArrayList<BranchWhouseModel> selectList = RafSayimDetay.toWhouseList(result.getValues());
                            SelectBranchWhouseAdapter adapter = new SelectBranchWhouseAdapter(getActivity(), selectList);
                            lvwOther.setAdapter(adapter);

                        } else {
                            SevkiyatActivity.getInstance().showMessage(result.getMessage());
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<RafSayimDetay>>>() {
        }.getType());
    }
}