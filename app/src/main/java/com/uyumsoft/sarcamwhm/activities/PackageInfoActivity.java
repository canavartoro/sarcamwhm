package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;

import com.google.gson.Gson;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.LayoutAsTabPage;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

public class PackageInfoActivity extends AppCompatActivity {

    MainHelper mainHelper = new MainHelper();
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    LayoutAsTabPage tabPage = null;
    MobileToken token;
    UserModel currentUser;
    BranchWhouseModel whouseModel;
    EditText txtBarkod;
    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_info);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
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

        webView = findViewById(R.id.webview1);
        setWebViewDefault();
        findViewById(R.id.btnSave_boyut_order_pack_m).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        findViewById(R.id.btnSevkSec_boyut_order_pack_m).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        txtBarkod = findViewById(R.id.txtBarkod);
        txtBarkod.setOnKeyListener((v, keyCode, event) -> {
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                ProccesDataBarcode();
                return true;
            }
            return false;
        });
    }

    private void setWebViewDefault() {
        webView.setFocusable(true);
        webView.setFocusableInTouchMode(true);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        webView.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setAppCacheEnabled(true);
    }

    void ProccesDataBarcode() {
        try {

            if (txtBarkod.getText() == null || txtBarkod.getText().toString().length() == 0)
                return;

            getProgress(true).show();

            SelectParam param = new SelectParam();
            param.setToken(token);
            param.setAction("PackageInfoMethod");
            param.setSearchEntity(txtBarkod.getText().toString());

            txtBarkod.setText("");
            txtBarkod.requestFocus();

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(final Exception e) {
                    runOnUiThread(() -> {
                        if (progress != null) progress.dismiss();
                        ScreenHelper.showError(PackageInfoActivity.this, e, "Hata - 754");
                    });
                }

                @Override
                public void onResponse(final Object jsonresult) {
                    runOnUiThread(() -> {
                        if (progress != null) progress.dismiss();

                        final JsonResult<String> result = (JsonResult<String>) jsonresult;
                        if (result != null && result.getStatus()) {
                            String info = result.getValues();
//wv.loadData(yourData, "text/html", "UTF-8");
                            webView.loadDataWithBaseURL(null, info, "text/html", "UTF-8", null);
                            setWebViewDefault();
                        } else {
                            ScreenHelper.showAlert(PackageInfoActivity.this, "Sunucu hatasi! " + result.getMessage(), "Hata - 847");
                        }
                    });
                }
            }, String.class);
        } catch (Exception exception) {
            exception.printStackTrace();
            if (progress != null) progress.dismiss();
            ScreenHelper.showError(PackageInfoActivity.this, exception, "Hata - 860");
        }
    }


    ProgressDialog progress;

    public ProgressDialog getProgress(Boolean isShows) {
        if (progress == null && isShows) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }
}