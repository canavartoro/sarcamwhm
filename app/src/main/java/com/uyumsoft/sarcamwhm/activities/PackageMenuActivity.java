package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.activities.palletshipment.PalletShipmentActivity;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.RejectionDefiniton;
import com.uyumsoft.sarcamwhm.models.TerminalParameter;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.List;

public class PackageMenuActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    TerminalParameter terminalParameter;

    Button btnPackageCounting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_menu);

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

        findViewById(R.id.btnRevortPackage).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), RevortPackageActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnPackageTransfer).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), PackageTransferActivity.class);
            startActivity(intent);
        });

        btnPackageCounting = findViewById(R.id.btnPackageCounting);
        btnPackageCounting.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), PackageCountingActivity.class);
            intent.putExtra("terminalParameter", new Gson().toJson(terminalParameter));
            startActivity(intent);
        });

        findViewById(R.id.btnPackageConsignment).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), PackageConsignmentActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnPalletConsignment).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), PalletShipmentActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnPackageCreate).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), PackageCreateActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnPackageInfo).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), PackageInfoActivity.class);
            startActivity(intent);
        });


        getTerminalParameter();
    }

    private void getTerminalParameter() {

        progress = new ProgressDialog(PackageMenuActivity.this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        progress.show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetTerminalParameterMethod");
        prm.setToken(token);

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                PackageMenuActivity.this.runOnUiThread(() -> ScreenHelper.showAlert(PackageMenuActivity.this, e.getMessage(), "Sunucu hatası!"));
            }

            @Override
            public void onResponse(final Object jsonresult) {
                if (progress != null) progress.dismiss();
                JsonResult<TerminalParameter> result = (JsonResult<TerminalParameter>) jsonresult;
                PackageMenuActivity.this.runOnUiThread(() -> {
                    if (result != null) {
                        if (result.getStatus()) {
                            terminalParameter = result.getValues();
                            btnPackageCounting.setEnabled(terminalParameter.getCount_open_close());
                        }
                        else {
                            ScreenHelper.showAlert(PackageMenuActivity.this, result.getMessage(), "Sunucu hatası!");
                        }
                    }
                });
            }
        }, TerminalParameter.class);
    }
}