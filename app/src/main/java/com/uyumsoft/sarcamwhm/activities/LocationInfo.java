package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.LocationInfoAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.models.AssetCardModel;
import com.uyumsoft.sarcamwhm.models.AssetLocationModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class LocationInfo extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<AssetCardModel> selectList;
    AssetLocationModel selectedAssetLocation;
    EditText editTextAssetLocation;
    Button  btnSearchAssetLocation ,btnClearAssetLocation ;
    TextView  textConstAssetLocationCode,textConstAssetLocationName;
    LinearLayout assetLocationLayouts,assetLocationConstLayouts;
    ListView listViewItem;
    LocationInfoAdapter myAdapter;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location_info);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if(mainPreferences.getString("user", "") != null){
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""),UserModel.class);
        }
        if(!mainPreferences.getString("token", "").equals("")){
            token = new Gson().fromJson(mainPreferences.getString("token", ""),MobileToken.class);
        }
        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        //standart end
        mainHelper.hideKeyboard(LocationInfo.this);


        btnSearchAssetLocation = findViewById(R.id.btnSearchAssetLocation);
        textConstAssetLocationCode = findViewById(R.id.textConstAssetLocationCode);
        textConstAssetLocationName = findViewById(R.id.textConstAssetLocationName);
        editTextAssetLocation = findViewById(R.id.editTextAssetLocation);
        btnClearAssetLocation = findViewById(R.id.btnClearAssetLocation);
        assetLocationConstLayouts = (LinearLayout) findViewById(R.id.assetLocationConstLayouts);
        assetLocationLayouts = (LinearLayout) findViewById(R.id.assetLocationLayouts);
        listViewItem = findViewById(R.id.listViewItem);


        editTextAssetLocation.setEnabled(false);
        btnSearchAssetLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(),SelectAssetLocation.class);
                startActivityForResult(intent,12);

            }
        });

        btnClearAssetLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                selectedAssetLocation = null;
                assetLocationConstLayouts.setVisibility(View.GONE);
                assetLocationLayouts.setVisibility(View.VISIBLE);
                myAdapter = new LocationInfoAdapter(LocationInfo.this, new ArrayList<AssetCardModel>());
                listViewItem.setAdapter(myAdapter);


            }
        });


    }
    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.location_id = selectedAssetLocation.ASSET_LOCATION_ID;
        filter.branch_id = token.getBranchId();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<AssetCardModel> t = new QueryHelper<AssetCardModel>(new OnCustomQueryEventListener<AssetCardModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<AssetCardModel>> result) {
                if (result != null){
                    if (result.Success){
                        selectList = result.Result;
                        myAdapter = new LocationInfoAdapter(LocationInfo.this, result.Result);
                    }else{
                        myAdapter = new LocationInfoAdapter(LocationInfo.this, new ArrayList<AssetCardModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    myAdapter = new LocationInfoAdapter(LocationInfo.this, new ArrayList<AssetCardModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewItem.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                mainHelper.hideKeyboard(LocationInfo.this);
            }
        },mainHelper);
        progress.show();
        t.getList("GetLocationInfoList",piList,AssetCardModel.class);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == 12 && resultCode == 12) {
            if (data != null && !(data.getStringExtra("selectedAssetLocation").toString().equals(""))) {
                AssetLocationModel model = (AssetLocationModel) gson.create().fromJson(data.getStringExtra("selectedAssetLocation").toString(), AssetLocationModel.class);
                selectedAssetLocation = (AssetLocationModel) gson.create().fromJson(data.getStringExtra("selectedAssetLocation").toString(), AssetLocationModel.class);
                textConstAssetLocationCode.setText(model.LOCATION_CODE);
                textConstAssetLocationName.setText(model.LOCATION_NAME);
                assetLocationConstLayouts.setVisibility(View.VISIBLE);
                assetLocationLayouts.setVisibility(View.GONE);
                getList();
                mainHelper.hideKeyboard(LocationInfo.this);


            }
        }
        super.onActivityResult(requestCode,resultCode,data);

    }
}
