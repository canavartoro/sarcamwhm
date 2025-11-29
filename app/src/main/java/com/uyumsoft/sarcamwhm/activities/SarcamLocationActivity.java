package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.AssetLocationProcessAdapter;
import com.uyumsoft.sarcamwhm.adapters.SarcamLocationAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectAssetLocationAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.AssetLocationModel;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SarcamLocation;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SarcamLocationActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel whouseModel;
//    List<SarcamLocation> selectList;
    ListView listSarcamLocation;
    EditText editRafSearch;
    Button btnRafSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sarcam_location);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        if (mainPreferences.getString("branchWhouse", "") != null) {
            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                token.setWhouseId(whouseModel.WhouseId);
            }
        }
        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        //standart end
        listSarcamLocation = findViewById(R.id.listSarcamLocation);
        editRafSearch = findViewById(R.id.editRafSearch);
        editRafSearch.setOnKeyListener((v, keyCode, event) -> {
            // If the event is a key-down event on the "enter" button
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                // Perform action on key press
                getList();
                return true;
            }
            return false;
        });
        btnRafSearch = findViewById(R.id.btnRafSearch);
        btnRafSearch.setOnClickListener(view -> getList());
        listSarcamLocation.setClickable(true);
        listSarcamLocation.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                if (listSarcamLocation.getAdapter() != null) {
                    SarcamLocation model =  ((SarcamLocationAdapter)listSarcamLocation.getAdapter()).getItem(position);
                    if (model != null) {
                        Intent data = new Intent();
                        data.putExtra("selectedLocation", new Gson().toJson(model));
                        setResult(12, data);
                        finish();
                    }
                }
//                SarcamLocation model = selectList.get(position);
//                Intent data = new Intent();
//                data.putExtra("selectedLocation", new Gson().toJson(model));
//                setResult(12, data);
//                finish();
            }
        });
        getList();
    }

    public void getList2() {

        try {

            SelectParam param = new SelectParam();
            param.setToken(token);
            param.setAction("GetSarcamLocationsMethod");
            if (editRafSearch.getText() != null && editRafSearch.getText().toString().length() > 0) {
                param.setFilter(editRafSearch.getText().toString());
            }
            if (whouseModel != null)
                param.setDepotId(whouseModel.WhouseId);
            else
                param.setDepotId(token.getWhouseId());

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    new Handler(Looper.getMainLooper()).post(() -> mainHelper.CallAlertMessage(SarcamLocationActivity.this, e.getMessage()));
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    if (jsonresult != null) {
                        final JsonResult<List<SarcamLocation>> result = (JsonResult<List<SarcamLocation>>) jsonresult;
                        runOnUiThread(() -> {
                            if (result.getStatus() && result.getValues() != null && result.getValues().size() > 0) {
                                SarcamLocationAdapter  myAdapter = new SarcamLocationAdapter(SarcamLocationActivity.this, result.getValues());
                                listSarcamLocation.setAdapter(myAdapter);
                            }
                            else {
                                mainHelper.CallToastMessage(getApplicationContext(), result.getMessage());
                            }
                        });
                    }
                }
            }, new TypeToken<JsonResult<List<SarcamLocation>>>() {
            }.getType());
        } catch (Exception exception) {
            exception.printStackTrace();
            mainHelper.CallAlertMessage(SarcamLocationActivity.this, exception.getMessage());
        }
    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editRafSearch.getText().toString());
        filter.filterId = 11;
        if (whouseModel != null) {
            filter.location_id = whouseModel.WhouseId;
        }
        else {
            filter.location_id = token.getWhouseId();
        }
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<SarcamLocation> t = new QueryHelper<SarcamLocation>(new OnCustomQueryEventListener<SarcamLocation>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<SarcamLocation>> result) {
                SarcamLocationAdapter myAdapter;
                if (result != null){
                    if (result.Success){
                        myAdapter = new SarcamLocationAdapter(SarcamLocationActivity.this, result.Result);
                    }else{
                        myAdapter = new SarcamLocationAdapter(SarcamLocationActivity.this, new ArrayList<SarcamLocation>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    myAdapter = new SarcamLocationAdapter(SarcamLocationActivity.this, new ArrayList<SarcamLocation>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listSarcamLocation.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editRafSearch.requestFocus();
                mainHelper.hideKeyboard(SarcamLocationActivity.this);
            }
        },mainHelper);
        progress.show();
        t.getList("GetAssetLocationList",piList,SarcamLocation.class);
    }
}