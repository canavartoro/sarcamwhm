package com.uyumsoft.sarcamwhm.activities;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.SelectPackageTypeAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageTypeModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectPackageTypeActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<PackageTypeModel> selectList;
    ListView listView;
    EditText editSearch;
    Button btnSearch;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editSearch.setText(barkod);
                    getList();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_package_type);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        listView = findViewById(R.id.listView_select_package_type);

        listView.setClickable(true);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                PackageTypeModel model = selectList.get(position);
                Intent data = new Intent();
                data.putExtra("selectedPackageType", new Gson().toJson(model));
                setResult(6, data);
                finish();
            }
        });

        getList();
        mainHelper.hideKeyboard(SelectPackageTypeActivity.this);
    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageTypeModel> queryHelper = new QueryHelper<PackageTypeModel>(new OnCustomQueryEventListener<PackageTypeModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<PackageTypeModel>> result) {
                SelectPackageTypeAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        selectList = result.Result;
                        myAdapter = new SelectPackageTypeAdapter(SelectPackageTypeActivity.this, result.Result);
                    } else {
                        myAdapter = new SelectPackageTypeAdapter(SelectPackageTypeActivity.this, new ArrayList<PackageTypeModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new SelectPackageTypeAdapter(SelectPackageTypeActivity.this, new ArrayList<PackageTypeModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listView.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                mainHelper.hideKeyboard(SelectPackageTypeActivity.this);
            }
        }, mainHelper);
        progress.show();
        queryHelper.getList("GetPackageTypes", piList, PackageTypeModel.class);
    }
}