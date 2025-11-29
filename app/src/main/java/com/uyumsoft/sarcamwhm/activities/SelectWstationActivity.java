package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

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

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.sevk.OrderInfoAdapter;
import com.uyumsoft.sarcamwhm.adapters.PackageItemInfAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectCoEntityAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectWstationAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageItemInf;
import com.uyumsoft.sarcamwhm.models.ReferralDetailInfo;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.models.WstationModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectWstationActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<WstationModel> selectList;
    ListView listViewwstation;
    EditText editwstationSearch;
    Button btnwstationSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_wstation);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }


        listViewwstation = findViewById(R.id.listViewwstation);
        editwstationSearch = findViewById(R.id.editwstationSearch);
        editwstationSearch.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on key press
                    getList();
                    return true;
                }
                return false;
            }
        });
        mainHelper.hideKeyboard(SelectWstationActivity.this);
        btnwstationSearch = findViewById(R.id.btn_wstation_search);
        btnwstationSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewwstation.setClickable(true);
        listViewwstation.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                WstationModel model = selectList.get(position);
                Intent data = new Intent();
                data.putExtra("selectedWstation", new Gson().toJson(model));
                setResult(1, data);
                finish();
            }
        });
    }

    public void getList() {

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetWstationsMethod");
        prm.setToken(token);
        prm.setSearchEntity(editwstationSearch.getText().toString());

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                final String message = e.getMessage();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        mainHelper.CallToastMessage(getApplicationContext(), message);
                    }
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<ArrayList<WstationModel>> result = (JsonResult<ArrayList<WstationModel>>) jsonresult;
                SelectWstationAdapter myAdapter;
                if (result.getStatus()) {
                    myAdapter = new SelectWstationAdapter(SelectWstationActivity.this, result.getValues());
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            selectList = result.getValues();
                        }
                    });
                } else {
                    myAdapter = new SelectWstationAdapter(SelectWstationActivity.this, new ArrayList<WstationModel>());
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            mainHelper.CallToastMessage(getApplicationContext(), result.getMessage());
                        }
                    });
                }

                final SelectWstationAdapter adapter = myAdapter;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        listViewwstation.setAdapter(adapter);
                        if (progress != null) progress.dismiss();
                        editwstationSearch.requestFocus();
                        mainHelper.hideKeyboard(SelectWstationActivity.this);
                    }
                });
            }
        }, new TypeToken<JsonResult<List<WstationModel>>>() {
        }.getType());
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
}