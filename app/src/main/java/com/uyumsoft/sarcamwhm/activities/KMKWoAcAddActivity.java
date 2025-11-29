package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.sevk.OrderInfoAdapter;
import com.uyumsoft.sarcamwhm.adapters.KmkWoAcAddMtrMAdapter;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.adapters.PackageItemInfAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.PackageItemInf;
import com.uyumsoft.sarcamwhm.models.ReferralDetailInfo;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.models.WstationModel;
import com.uyumsoft.sarcamwhm.rest.FindPrdWorderParam;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.KmkTransferParam;
import com.uyumsoft.sarcamwhm.rest.KmkWoAcAddMtrD;
import com.uyumsoft.sarcamwhm.rest.KmkWoAcAddMtrMParam;
import com.uyumsoft.sarcamwhm.rest.WorderInf;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KMKWoAcAddActivity extends AppCompatActivity {

    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel whouseModel;
    WstationModel selectedWstation;
    WorderInf selectedWorder;
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    private TextView textCikanDepo, editWhouseCode;
    private EditText editIstasyon, editIsEmri;
    private ListView listView;
    private ArrayList<KmkWoAcAddMtrD> recordList = null;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                whouseModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                if (whouseModel.WhouseId > 0) {
                    ((EditText) findViewById(R.id.editWhouseCode_kmk_woacadd)).setText(whouseModel.WhouseCode);
                }
            }
        }
        if (requestCode == 1 && resultCode == 1) {
            if (data != null && !(data.getStringExtra("selectedWstation").toString().equals(""))) {
                selectedWstation = (WstationModel) gson.create().fromJson(data.getStringExtra("selectedWstation").toString(), WstationModel.class);
                editIstasyon.setText(selectedWstation.getWstationCode());
                textCikanDepo.setText(selectedWstation.getMaterialOutputWhouseCode());
                getWorderM();
            }
        }
        if (requestCode == 9 && resultCode == 9) {
            if (data != null && !(data.getStringExtra("selectedWorderInf").toString().equals(""))) {
                selectedWorder = (WorderInf) gson.create().fromJson(data.getStringExtra("selectedWorderInf").toString(), WorderInf.class);
                editIsEmri.setText(selectedWorder.getWORDER_NO());
                getBwhItemBalance();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kmkwo_ac_add);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        editIstasyon = findViewById(R.id.istasyon_activity_kmk_woacadd);
        textCikanDepo = findViewById(R.id.lbl_girendepo_activity_kmk_woacadd);
        editIsEmri = findViewById(R.id.isemri_activity_kmk_woacadd);
        findViewById(R.id.btnSearchWhouse_kmk_woacadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 6);
            }
        });

        findViewById(R.id.btn_isemri_activity_kmk_woacadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                if (selectedWstation == null) {
//                    ScreenHelper.showAlert(KMKWoAcAddActivity.this, "İstasyon seçilmedi!", "Upps!");
//                    return;
//                }

                Intent intent = new Intent(getApplicationContext(), SelectWorderOpDActivity.class);
//                intent.putExtra("WstationId", selectedWstation.getId());
                startActivityForResult(intent, 9);
            }
        });

        findViewById(R.id.btn_istasyon_activity_kmk_woacadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectWstationActivity.class);
                startActivityForResult(intent, 1);
            }
        });

        findViewById(R.id.btnClose_kmk_woacadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closingCheck();
            }
        });

        findViewById(R.id.btnRevortPackage_kmk_woacadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ScreenHelper.showAlert(KMKWoAcAddActivity.this, "İşlemi onaylıyor musunuz?", "Dikkat", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        saveDocument();
                    }
                });
            }
        });

        listView = findViewById(R.id.list_kmk_woacadd);
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                final KmkWoAcAddMtrD woAcItem = ((KmkWoAcAddMtrMAdapter) listView.getAdapter()).getItem(i);
                if (woAcItem != null) {
                    ScreenHelper.showAlert(KMKWoAcAddActivity.this, "Seçilen satır silienecek onaylıyor musunuz?", "Dikkat", new onPositiveListener() {
                        @Override
                        public void onPositiveButton(int index, String item) {
                            recordList.remove(woAcItem);
                            KmkWoAcAddMtrMAdapter adapter1 = new KmkWoAcAddMtrMAdapter(KMKWoAcAddActivity.this, recordList);
                            listView.setAdapter(adapter1);
                        }
                    });

                }
                return false;
            }
        });

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
    }

    private void saveDocument() {
        if (recordList == null || recordList.size() == 0) {
            mainHelper.CallAlertMessage(KMKWoAcAddActivity.this, "Belge detayları boş!");
            return;
        }
        if (whouseModel == null) {
            mainHelper.CallAlertMessage(KMKWoAcAddActivity.this, "Depo seçilmelidir! Transfer depo seçilmelidir.");
            return;
        }
        if (selectedWstation == null) {
            mainHelper.CallAlertMessage(KMKWoAcAddActivity.this, "İstasyon seçilmelidir!");
            return;
        }
        if (selectedWorder == null) {
            mainHelper.CallAlertMessage(KMKWoAcAddActivity.this, "İş Emri seçilmelidir!");
            return;
        }
        if (whouseModel.WhouseId == selectedWstation.getMaterialOutputWhouseId()) {
            mainHelper.CallAlertMessage(KMKWoAcAddActivity.this, "Çıkış depo ve hedef depo aynı olamaz.");
            return;
        }

        getProgress().show();

        KmkWoAcAddMtrMParam param = new KmkWoAcAddMtrMParam();
        param.setToken(token);
        param.setMetod(1);
        param.setMaterialOutputWhouseId(selectedWstation.getMaterialOutputWhouseId());
        param.setMaterialOutputWhouseCode(selectedWstation.getMaterialOutputWhouseCode());
        param.setWstationId(selectedWstation.getId());
        param.setWstationCode(selectedWstation.getWstationCode());
        param.setTargetWhouseId(whouseModel.WhouseId);
        param.setTargetWhouseCode(whouseModel.WhouseCode);
        param.setWorderAcOpId(selectedWorder.getWORDER_AC_OP_ID());
        param.setWorderMId(selectedWorder.getWORDER_M_ID());

        param.setDetails(recordList);

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                final String message = e.getMessage();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        getMainHelper().CallToastMessage(getApplicationContext(), message);
                    }
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<List<KmkWoAcAddMtrD>> result = (JsonResult<List<KmkWoAcAddMtrD>>) jsonresult;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        if (result != null && result.getStatus()) {
                            finish();
                        } else {
                            getMainHelper().CallToastMessage(getApplicationContext(), result.getMessage());
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<KmkWoAcAddMtrD>>>() {
        }.getType());

    }

    private void getWorderM() {

        getProgress().show();

        FindPrdWorderParam param = new FindPrdWorderParam();
        param.setToken(token);
        param.setWstationId(selectedWstation.getId());

        restClient.getInstance().execute(param, new RestCallback() {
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
                final JsonResult<WorderInf> result = (JsonResult<WorderInf>) jsonresult;
                if (result.getStatus()) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null) progress.dismiss();
                            selectedWorder = result.getValues();
                            if (selectedWorder != null) {
                                editIsEmri.setText(selectedWorder.getWORDER_NO());
                                getBwhItemBalance();
                            }
                        }
                    });
                } else {
                    final String message = result.getMessage();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            mainHelper.CallToastMessage(getApplicationContext(), message);
                        }
                    });
                }
            }
        }, WorderInf.class);
    }

    private void getBwhItemBalance() {

        if (selectedWstation == null) return;

        getProgress().show();

        KmkWoAcAddMtrMParam param = new KmkWoAcAddMtrMParam();
        param.setToken(token);
        param.setMetod(0);
        param.setMaterialOutputWhouseId(selectedWstation.getMaterialOutputWhouseId());

        restClient.getInstance().execute(param, new RestCallback() {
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
                JsonResult<List<KmkWoAcAddMtrD>> result = (JsonResult<List<KmkWoAcAddMtrD>>) jsonresult;
                if (result != null && result.getStatus()) {
                    recordList = (ArrayList<KmkWoAcAddMtrD>) result.getValues();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null) progress.dismiss();
                            KmkWoAcAddMtrMAdapter adapter1 = new KmkWoAcAddMtrMAdapter(KMKWoAcAddActivity.this, recordList);
                            listView.setAdapter(adapter1);
                        }
                    });
                }
            }
        }, new TypeToken<JsonResult<List<KmkWoAcAddMtrD>>>() {
        }.getType());

    }

    public MainHelper getMainHelper() {
        if (mainHelper == null) mainHelper = new MainHelper();
        return mainHelper;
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

    @Override
    public void onBackPressed() {
        closingCheck();
    }

    private boolean isclosed = false;

    private void closingCheck() {
        ScreenHelper.showAlert(KMKWoAcAddActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
            @Override
            public void onPositiveButton(int index, String item) {
                isclosed = true;
                finish();
            }
        });
    }
}