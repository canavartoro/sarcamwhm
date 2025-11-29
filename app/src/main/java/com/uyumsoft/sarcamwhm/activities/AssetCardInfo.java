package com.uyumsoft.sarcamwhm.activities;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.AssetCardModel;
import com.uyumsoft.sarcamwhm.models.AssetLocationModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentDModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class AssetCardInfo extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    AssetCardModel assetCardModel;
    AssetLocationModel assetLocationModel;

    TextView textLocationCode, textNewLocationCode, textNewLocationName, textLocationName, textAssetLocationInfo, textAssetCardCode, textAssetCardName;
    EditText editAssetCardSearch;
    Button btnChange, btnSave, btnClear;
    LinearLayout LayoutLocation, LayoutNewLocation, LayoutAssetCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_card_info);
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
        //standart end
        textLocationCode = findViewById(R.id.textLocationCode);
        textNewLocationCode = findViewById(R.id.textNewLocationCode);
        LayoutLocation = (LinearLayout) findViewById(R.id.LayoutLocation);
        LayoutNewLocation = (LinearLayout) findViewById(R.id.LayoutNewLocation);
        textNewLocationName = findViewById(R.id.textNewLocationName);
        textLocationName = findViewById(R.id.textLocationName);
        btnClear = findViewById(R.id.btnClear);
        textAssetLocationInfo = findViewById(R.id.textAssetLocationInfo);
        LayoutAssetCard = (LinearLayout) findViewById(R.id.LayoutAssetCard);
        textAssetCardName = findViewById(R.id.textAssetCardName);
        textAssetCardCode = findViewById(R.id.textAssetCardCode);


        editAssetCardSearch = findViewById(R.id.editAssetCardSearch);
        editAssetCardSearch.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on key press
                    searchAssetLocationMethod();
                    return true;
                }
                return false;
            }
        });
        btnChange = findViewById(R.id.btnChange);
        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectAssetLocation.class);
                startActivityForResult(intent, 12);

            }
        });
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clearScreen();
            }
        });

        btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                UpdateAssetLocation();
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 12 && resultCode == 12) {
            if (data != null && !(data.getStringExtra("selectedAssetLocation").toString().equals(""))) {
                AssetLocationModel model = (AssetLocationModel) gson.create().fromJson(data.getStringExtra("selectedAssetLocation").toString(), AssetLocationModel.class);
                assetLocationModel = (AssetLocationModel) gson.create().fromJson(data.getStringExtra("selectedAssetLocation").toString(), AssetLocationModel.class);
                textNewLocationCode.setText(model.LOCATION_CODE);
                textNewLocationName.setText(model.LOCATION_NAME);
                LayoutNewLocation.setVisibility(View.VISIBLE);
                btnSave.setVisibility(View.VISIBLE);

            }
        }

    }

    public void clearScreen() {
        textLocationCode.setText("");
        textNewLocationName.setText("");
        textNewLocationCode.setText("");
        textLocationName.setText("");
        LayoutLocation.setVisibility(View.GONE);
        LayoutNewLocation.setVisibility(View.GONE);
        btnChange.setVisibility(View.GONE);
        btnClear.setVisibility(View.GONE);
        btnSave.setVisibility(View.GONE);
        LayoutAssetCard.setVisibility(View.GONE);
        textAssetCardCode.setText("");
        textLocationName.setText("");
        assetCardModel = null;
        assetLocationModel = null;
        editAssetCardSearch.setText("");

    }

    public void UpdateAssetLocation() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.item_id = assetCardModel.ASSET_CARD_ID;
        filter.location_id = assetLocationModel.ASSET_LOCATION_ID;
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<TempDocumentDModel> t = new QueryHelper<TempDocumentDModel>(new OnCustomQueryEventListener<TempDocumentDModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentDModel>> result) {
                if (result != null) {
                    if (result.Success) {
                        textAssetLocationInfo.setText("Lokasyon Güncellenmiştir." + assetCardModel.ASSET_GNL_DESC + " sabit kıymetinin yeni lokasyonu: " + assetLocationModel.LOCATION_NAME);
                        clearScreen();

                    } else {
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
        progress.show();
        t.getList("UpdateAssetLocation", piList, TempDocumentDModel.class);
    }


    public void searchAssetLocationMethod() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.barcode = editAssetCardSearch.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<AssetCardModel> t = new QueryHelper<AssetCardModel>(new OnCustomQueryEventListener<AssetCardModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<AssetCardModel>> result) {
                if (result.Result.size() != 0) {
                    if (result.Success) {
                        for (AssetCardModel item : result.Result) {
                            assetCardModel = item;
                        }
                        LayoutLocation.setVisibility(View.VISIBLE);
                        textLocationCode.setText(assetCardModel.LOCATION_CODE);
                        textLocationName.setText(assetCardModel.LOCATION_NAME);
                        btnChange.setVisibility(View.VISIBLE);
                        btnClear.setVisibility(View.VISIBLE);
                        LayoutAssetCard.setVisibility(View.VISIBLE);
                        textAssetCardCode.setText(assetCardModel.ASSET_GNL_CODE);
                        textAssetCardName.setText(assetCardModel.ASSET_GNL_DESC);


                    } else {
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }


                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sabit Kıymet Bulunamamıştır.");
                    editAssetCardSearch.setText("");
                    editAssetCardSearch.requestFocus();

                }

                if (progress != null) progress.dismiss();

            }
        }, mainHelper);
        progress.show();
        t.getList("searchAssetLocationMethod", piList, AssetCardModel.class);
    }


}
