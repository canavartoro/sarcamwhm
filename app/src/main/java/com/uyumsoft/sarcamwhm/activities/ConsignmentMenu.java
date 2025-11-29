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


import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;

public class ConsignmentMenu extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    //standart end

    Button btnOrderConsignment, btnDirectConsignment;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consignment_menu);

        //Standart start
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


        btnOrderConsignment = findViewById(R.id.btnOrderConsignment);
        btnOrderConsignment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),PurchaseOrderDetailProcess.class);
                intent.putExtra("IsConsignment",true);
                intent.putExtra("header","Siparişten Sevk");
                intent.putExtra("MoreThanOrderQty",false);

                startActivityForResult(intent,1);
            }
        });
        btnDirectConsignment = findViewById(R.id.btnDirectConsignment);
        btnDirectConsignment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),TempDocumentMProcess.class);
                intent.putExtra("IsShowWhose2",false);
                intent.putExtra("IsShowEntity",true);
                intent.putExtra("IsShowDoctra",true);
                intent.putExtra("IsShowDocDate",true);
                intent.putExtra("IsShowDocNo",true);
                intent.putExtra("IsShowDescription",true);
                intent.putExtra("DocumentType",50);
                intent.putExtra("IsShowLocation",false);
                intent.putExtra("IsAssetCard",false);
                intent.putExtra("header","D.İrsaliyeli Sevk");
                intent.putExtra("doctraType",2);

                startActivityForResult(intent, 1);
            }
        });

        findViewById(R.id.btnSevkiyat).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectSevkiyatActivity.class);
                startActivityForResult(intent, 9);
            }
        });


    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == 1 && resultCode == 99) {
            mainHelper.CallAlertMessage(ConsignmentMenu.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
        }
        if (requestCode == 9 && resultCode == 9) {
            if (data != null && !(data.getStringExtra("selectedSevk").toString().equals(""))) {
                Intent intent = new Intent(getApplicationContext(), SevkiyatActivity.class);
                intent.putExtra("selectedSevk", data.getStringExtra("selectedSevk"));
                startActivity(intent);
            }
        }
        super.onActivityResult(requestCode,resultCode,data);
    }
}