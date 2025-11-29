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
import com.uyumsoft.sarcamwhm.adapters.SelectWorderOpDAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.FindPrdWorderParam;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.WorderInf;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.List;

public class SelectWorderOpDActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<WorderInf> selectList;
    ListView listViewworder;
    EditText editworderSearch;
    Button btnworderSearch;
    int wstationId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_worder_op_dactivity);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            wstationId = bundle.getInt("WstationId");
        }

        listViewworder = findViewById(R.id.listworder);
        editworderSearch = findViewById(R.id.editworderSearch);
        editworderSearch.setOnKeyListener(new View.OnKeyListener() {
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
        mainHelper.hideKeyboard(SelectWorderOpDActivity.this);
        btnworderSearch = findViewById(R.id.btn_worder_search);
        btnworderSearch.setOnClickListener(view -> getList());
        listViewworder.setClickable(true);
        listViewworder.setOnItemClickListener((arg0, arg1, position, arg3) -> {
            WorderInf model = selectList.get(position);
            Intent data = new Intent();
            data.putExtra("selectedWorderInf", new Gson().toJson(model));
            setResult(9, data);
            finish();
        });
    }

    public void getList() {

        getProgress().show();

        FindPrdWorderParam prm = new FindPrdWorderParam();
        prm.setAction("GetWorderOpDMethod");
        prm.setToken(token);
//        prm.setWstationId(wstationId);
        prm.setWorderNo(editworderSearch.getText().toString());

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
                JsonResult<ArrayList<WorderInf>> result = (JsonResult<ArrayList<WorderInf>>) jsonresult;
                SelectWorderOpDAdapter myAdapter;
                if (result.getStatus()) {
                    selectList = result.getValues();
                    myAdapter = new SelectWorderOpDAdapter(SelectWorderOpDActivity.this, result.getValues());
                } else {
                    myAdapter = new SelectWorderOpDAdapter(SelectWorderOpDActivity.this, new ArrayList<WorderInf>());
                    mainHelper.CallToastMessage(getApplicationContext(), result.getMessage());
                }

                final SelectWorderOpDAdapter adapter = myAdapter;
                runOnUiThread(() -> {
                    listViewworder.setAdapter(adapter);
                    if (progress != null) progress.dismiss();
                    editworderSearch.requestFocus();
                    mainHelper.hideKeyboard(SelectWorderOpDActivity.this);
                });
            }
        }, new TypeToken<JsonResult<List<WorderInf>>>() {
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