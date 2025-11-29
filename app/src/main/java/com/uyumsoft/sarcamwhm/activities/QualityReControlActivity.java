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
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.SevkiyatInfo;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class QualityReControlActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Integer packageId;
    EditText editPackageNo;
    Button btnKaydet;
    TextView textBarcode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quality_re_control);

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

        editPackageNo = findViewById(R.id.editPackageNo);
        editPackageNo.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on key press
                    getList();
                    return true;
                }
                return false;
            }
        });
        textBarcode = findViewById(R.id.textBarcode);
        btnKaydet = findViewById(R.id.btnKaydet1);
        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (packageId > 0) {
                    ScreenHelper.showAlert(QualityReControlActivity.this, "Ambalaj kaydedilsin mi?", "Dikkat", (index, item) -> {
                        savePackage();
                    });
                }
            }
        });
        btnKaydet.setEnabled(false);
    }

    public void getList() {//todo getpackageinf

        getProgress(true).show();

        try {

            progress.show();

            SelectParam param = new SelectParam();
            param.setAction("QualityReControlGetMethod");
            param.setToken(token);
            param.setInfoId(1);
            param.setSearchEntity(editPackageNo.getText().toString());

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        showMessage("Sunucu hatasi! " + e.getMessage());
//                        mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + e.getMessage());
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                    if (result != null) {
                        packageId = result.getRowCount();
                        textBarcode.setText(result.getMessage());
                        btnKaydet.setEnabled(true);
                    } else {
                        runOnUiThread(() -> {
                            if (result != null) {
                                textBarcode.setText(result.getMessage());
                            }
                            showMessage("Sunucu hatasi! ");
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());
                        });
                    }
                }
            }, Integer.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        editPackageNo.setText("");
    }

    private void savePackage() {

        try {

            progress.show();

            SelectParam param = new SelectParam();
            param.setAction("QualityReControlMethod");
            param.setToken(token);
            param.setInfoId(packageId);

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    getProgress(false).dismiss();
                    showMessage("Sunucu hatasi! " + e.getMessage());
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<Boolean> result = (JsonResult<Boolean>) jsonresult;
                    if (result != null) {
                        if (result.getStatus()) {
                            packageId = 0;
                            btnKaydet.setEnabled(false);
                            textBarcode.setText(result.getMessage());
                        }
                        else {
                            textBarcode.setText(result.getMessage());
                        }
                    } else {
                        runOnUiThread(() -> {
                            showMessage("Sunucu hatasi! " + result.getMessage());
                        });
                    }
                }
            }, String.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }

    }

    private ProgressDialog getProgress(Boolean isShows) {
        if (progress == null && isShows) {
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
                getMainHelper().CallAlertMessage(QualityReControlActivity.this, message);
            }
        });
    }
}