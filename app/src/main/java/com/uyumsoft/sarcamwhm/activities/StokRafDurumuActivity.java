package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectRafActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.adapters.ItemInfoAdapter;
import com.uyumsoft.sarcamwhm.adapters.RafHareketDetayAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.KmkWoAcAddMtrD;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StokRafDurumuActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    EditText txtLocationCode, txtItemCode;
    ListView lvwInfos;
    BwhItemModel selectedItem;
    BranchWhouseModel selectedWhouse, selectedLocation;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 7 && resultCode == 7) {
            if (data != null && !(data.getStringExtra("selectedRaf").toString().equals(""))) {
                BranchWhouseModel model = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedRaf").toString(), BranchWhouseModel.class);
                if (model != null) {
                    txtLocationCode.setText(model.getWhouseCode());
                    selectedLocation = model;
                }
            }
        }
        if (requestCode == 3 && resultCode == 3) {
            if (data != null && !(data.getStringExtra("selectedBwhItem").toString().equals(""))) {
                selectedItem = (BwhItemModel) gson.create().fromJson(data.getStringExtra("selectedBwhItem").toString(), BwhItemModel.class);
                txtItemCode.setText(selectedItem.getItemCode());
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_raf_durumu);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        if (!mainPreferences.getString("branchWhouse", "").equals("")) {
            selectedWhouse = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (selectedWhouse != null) {
                ((TextView) findViewById(R.id.lblTargetDepo_stok_hareket_activity)).setText(String.format("%s,  %s", selectedWhouse.WhouseCode, selectedWhouse.WhouseName));
            }
        }
        txtLocationCode = findViewById(R.id.txtLocationCode_raf_durum_activity);
        txtItemCode = findViewById(R.id.txtItemCode_raf_durum_activity);

        findViewById(R.id.btnRafKod_raf_durum_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectRafActivity.class);
                startActivityForResult(intent, 7);
            }
        });

        findViewById(R.id.btnStok_raf_durum_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBwhItem.class);
                startActivityForResult(intent, 3);
            }
        });

        findViewById(R.id.btnClose_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        findViewById(R.id.btnKaydet_raf_durum_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (selectedLocation == null) {
                    ScreenHelper.showAlert(StokRafDurumuActivity.this, "Raf seçilmelidir !", "Uyarı");
                    return;
                }

                getProgress().show();

                SelectParam prm = new SelectParam();
                prm.setAction("GetStokRafInfo");
                prm.setToken(token);
                prm.setFilter(selectedLocation.WhouseCode);
                if (selectedItem != null)
                    prm.setSearchEntity(selectedItem.ItemCode);
                prm.setDepotId(selectedWhouse.WhouseId);

                restClient.getInstance().execute(prm, new RestCallback() {
                    @Override
                    public void onFailure(Exception e) {
                        showMessage(e.getMessage());
                    }

                    @Override
                    public void onResponse(Object jsonresult) {
                        final JsonResult<List<BwhItemModel>> result = (JsonResult<List<BwhItemModel>>) jsonresult;
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                if (progress != null) progress.dismiss();
                                if (result.getStatus() && result.getValues() != null) {
                                    lvwInfos.setAdapter(new ItemInfoAdapter(StokRafDurumuActivity.this, new ArrayList<>(result.getValues())));
                                } else {
                                    showMessage(result.getMessage());
                                }
                            }
                        });
                    }
                }, new TypeToken<JsonResult<List<BwhItemModel>>>() {
                }.getType());

            }
        });

        lvwInfos = findViewById(R.id.list_raf_durum_activity);
        lvwInfos.setClickable(true);
        lvwInfos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
//                BranchWhouseModel model = (BranchWhouseModel)lstDetails.getAdapter().getItem(position);
            }
        });
        lvwInfos.setAdapter(new ItemInfoAdapter(StokRafDurumuActivity.this, new ArrayList<>()));
    }

    public ProgressDialog getProgress() {
        if (progress == null) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    private void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                mainHelper.CallToastMessage(getApplicationContext(), message);
            }
        });
    }
}