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
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;

public class ItemProcessMenu extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Bundle beforeBundle;
    String whouseName;
    //standart end

    Button btnWhouseCounting, btnItemTransaction, btnBwhItemInfo;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_process_menu);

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
        beforeBundle = getIntent().getExtras();
        whouseName= beforeBundle.getString("whouseName");

        btnBwhItemInfo = findViewById(R.id.btnBwhItemInfo);
        btnBwhItemInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),BwhItemInfo.class);
                intent.putExtra("header", whouseName);
                startActivityForResult(intent,1);
            }
        });

        btnWhouseCounting = findViewById(R.id.btnWhouseCounting);
        btnWhouseCounting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), TempDocumentMProcess.class);
                intent.putExtra("IsShowWhose2", false);
                intent.putExtra("IsShowEntity", false);
                intent.putExtra("IsShowDoctra", false);
                intent.putExtra("IsShowDocDate", true);
                intent.putExtra("IsShowDocNo", true);
                intent.putExtra("IsShowDescription", false);
                intent.putExtra("DocumentType", 30);
                intent.putExtra("IsShowLocation", false);
                intent.putExtra("IsAssetCard", false);
                intent.putExtra("CloseWehicle", true);
                intent.putExtra("header", "Depo Sayım");

                startActivityForResult(intent, 1);
            }
        });

        btnItemTransaction = findViewById(R.id.btnItemTransaction);
        btnItemTransaction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), ItemProcess.class);
                intent.putExtra("DocumentType",60);
                intent.putExtra("IsShowDocNo",true);
                intent.putExtra("IsShowDocDate",true);

                startActivityForResult(intent, 1);
            }
        });

        findViewById(R.id.btnItemTransactionBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), ProductRemainActivity.class);
                startActivityForResult(intent, 1);
            }
        });

        //--raf islemleri

        findViewById(R.id.btnStokRafDurumu).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), StokRafDurumuActivity.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.btnStokHareketi).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 66);
            }
        });

        findViewById(R.id.btnRafHareketi).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), StokHareketiActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1 && resultCode == 99) {
            mainHelper.CallAlertMessage(ItemProcessMenu.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
        }
        if (requestCode == 66 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                BranchWhouseModel modelW = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);

                System.out.println(data.getStringExtra("selectedBranchWhouse").toString());
                if (modelW.WhouseId > 0) {
                    Intent intent = new Intent(getApplicationContext(), StokHareketiActivity.class);
                    intent.putExtra("selectedBranchWhouse", gson.create().toJson(modelW));
                    startActivity(intent);
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}