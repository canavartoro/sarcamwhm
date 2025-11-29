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
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectOrderDAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectProjectAdapter;
import com.uyumsoft.sarcamwhm.adapters.SevkSecimAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ProjectModel;
import com.uyumsoft.sarcamwhm.models.ReferralOrder;
import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.KmkWoAcAddMtrD;
import com.uyumsoft.sarcamwhm.rest.KmkWoAcAddMtrMParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.SevkiyatInfo;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectSevkiyatActivity extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<SevkiyatInfo> datalist = null;
    ListView listView;
    EditText editSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_sevkiyat);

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
        listView = findViewById(R.id.listViewsevk_selecct_sevkiyat);
        editSearch = findViewById(R.id.editSevkSearch_selecct_sevkiyat);
        editSearch.setOnKeyListener(new View.OnKeyListener() {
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
        findViewById(R.id.btnSevkSearch_selecct_sevkiyat).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listView.setClickable(true);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                SevkiyatInfo model = datalist.get(position);
                android.content.Intent data = new Intent();
                data.putExtra("selectedSevk",new Gson().toJson(model));
                setResult(9,data);
                finish();
            }
        });

        ScreenHelper.hideKeyboard(SelectSevkiyatActivity.this);

    }

    private void getList() {

        getProgress().show();

        SelectParam param = new SelectParam();
        param.setToken(token);
        param.setAction("GetSevkiyatlarMethod");
        param.setDepotId(token.getWhouseId());
        param.setFilter(editSearch.getText().toString());

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                final String message = e.getMessage();

                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();

                    }
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<List<SevkiyatInfo>> result = (JsonResult<List<SevkiyatInfo>>) jsonresult;

                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        if (result != null && result.getStatus()) {
                            datalist = result.getValues();
                            ArrayList<BranchWhouseModel> selectList = SevkiyatInfo.toReferralOrder(result.getValues());
                            SelectBranchWhouseAdapter adapter = new SelectBranchWhouseAdapter(SelectSevkiyatActivity.this, selectList);
                            listView.setAdapter(adapter);
                        } else {
                            getMainHelper().CallToastMessage(getApplicationContext(), result.getMessage());
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<SevkiyatInfo>>>() {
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

    public MainHelper getMainHelper() {
        if (mainHelper == null) mainHelper = new MainHelper();
        return mainHelper;
    }

    private void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                getMainHelper().CallToastMessage(getApplicationContext(), message);
            }
        });
    }

}