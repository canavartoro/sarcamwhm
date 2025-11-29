package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.PackageFilterModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class QualityNumuneActivity extends AppCompatActivity {

    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel whouseModel;
    PackageDetailModel packageInf;
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    private EditText editPackageNo;
    Integer packageId;
    private EditText editDocNo;

    private boolean isclosed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quality_numune);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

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
        if (mainPreferences.getString("branchWhouse", "") != null) {
            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                token.setWhouseId(whouseModel.WhouseId);
            }
        }

        findViewById(R.id.btnPackageNo_quality_numune_package).setOnClickListener(view -> {

        });

        editPackageNo = findViewById(R.id.editPackageNo_quality_numune_package);
        editDocNo = findViewById(R.id.editdocno_quality_numune_package);
        editPackageNo.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
//                    searchPackageMethod();
                    getList();
                    return true;
                }
                return false;
            }
        });
        findViewById(R.id.btnClose_quality_numune_package).setOnClickListener(view -> closingCheck());
        findViewById(R.id.btnsave_quality_numune_package).setOnClickListener(view -> {
            if (!(packageId != null && packageId > 0)) {
                mainHelper.CallAlertMessage(QualityNumuneActivity.this, "Ambalaj okutun.");
                return;
            }
            setPackgeMNumune();
        });
    }

    public void searchPackageMethodold() {

        if (editPackageNo.getText() == null || editPackageNo.getText().toString().equalsIgnoreCase("")) {
            return;
        }
        if (whouseModel == null) {
            mainHelper.CallAlertMessage(QualityNumuneActivity.this, "Depo seçilmelidir! Depo seçin.");
            return;
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.PackageNo = editPackageNo.getText().toString();
        filter.ProcessType = PackageDetailModel.AMBALAJ_BUL;
        filter.WhouseId = whouseModel.WhouseId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (progress != null) progress.dismiss();
            if (result != null) {
                if (result.Success) {
                    packageInf = result.Result.get(0);
                    editPackageNo.setText(packageInf.PackageNo);
                } else {
                    mainHelper.CallAlertMessage(QualityNumuneActivity.this, result.ErrorMessage);
                    editPackageNo.setText("");
                }
            } else {
                mainHelper.CallAlertMessage(QualityNumuneActivity.this, "Ambalaj Bulunamamıştır.");
                editPackageNo.requestFocus();
                editPackageNo.setText("");
            }
        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    public void getList() {//todo getpackageinf

        getProgress(true).show();

        try {

            progress.show();

            SelectParam param = new SelectParam();
            param.setAction("QualityReControlGetMethod");
            param.setToken(token);
            param.setInfoId(2);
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
                        editPackageNo.setText(result.getMessage());
                        findViewById(R.id.btnsave_quality_numune_package).setEnabled(true);
                    } else {
                        runOnUiThread(() -> {
                            if (result != null) {
                                editPackageNo.setText(result.getMessage());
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

    public void setPackgeMNumune() {
        getProgress(true).show();
        SelectParam param = new SelectParam();
        param.setToken(token);
        param.setInfoId(2);
//        param.setSearchEntity(packageInf.PackageNo);
        param.setSearchEntity(editPackageNo.getText().toString());
        param.setAction("PackageMSetNumuneMethod");
        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                final String err = e.getMessage();
                runOnUiThread(() -> {
                    ScreenHelper.showAlert(QualityNumuneActivity.this, err, "Hata!");
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                if (progress != null) progress.dismiss();
                final JsonResult<String> result = (JsonResult<String>) jsonresult;
                runOnUiThread(() -> {
                    if (result.getStatus() == false) {
                        ScreenHelper.showAlert(QualityNumuneActivity.this, result.getMessage(), "İşlem hatası!");
                    } else {
                        ScreenHelper.showShortToastMessage(QualityNumuneActivity.this, "İşlem başarılı ... " + result.getMessage());
                        packageInf = null;
                        editPackageNo.setText("");
                    }
                    editPackageNo.requestFocus();
                });
            }
        }, String.class);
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
                getMainHelper().CallToastMessage(getApplicationContext(), message);
            }
        });
    }

    private void closingCheck() {
        ScreenHelper.showAlert(QualityNumuneActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
            @Override
            public void onPositiveButton(int index, String item) {
                isclosed = true;
                finish();
            }
        });
    }

    @Override
    public void onBackPressed() {
        closingCheck();
    }
}