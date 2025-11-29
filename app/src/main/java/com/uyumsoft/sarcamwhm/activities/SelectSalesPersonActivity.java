package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

        import android.annotation.SuppressLint;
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
        import com.uyumsoft.sarcamwhm.adapters.ReferralOrderAdapter;
import com.uyumsoft.sarcamwhm.adapters.SalesPersonAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
        import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
        import com.uyumsoft.sarcamwhm.models.MobileToken;
        import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;
        import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
        import com.uyumsoft.sarcamwhm.models.UserModel;
        import com.uyumsoft.sarcamwhm.rest.JsonResult;
        import com.uyumsoft.sarcamwhm.rest.ReferralInfo;
import com.uyumsoft.sarcamwhm.rest.SalesPersonInfo;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
        import com.uyumsoft.sarcamwhm.rest.restClient;
        import com.uyumsoft.sarcamwhm.rest.restParam;

        import org.ksoap2.serialization.PropertyInfo;

        import java.util.ArrayList;
        import java.util.Arrays;
        import java.util.List;

public class SelectSalesPersonActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Bundle beforeBundle;

    List<SalesPersonInfo> selectList;
    ListView listView;
    EditText editSearch;
    Button btnSearch;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_sales_person);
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
        beforeBundle = getIntent().getExtras();

        listView = findViewById(R.id.listView);
        editSearch = findViewById(R.id.editSearch);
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
        btnSearch = findViewById(R.id.btnSearch);
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listView.setClickable(true);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                SalesPersonInfo model = selectList.get(position);
                android.content.Intent data = new Intent();
                data.putExtra("SalesPerson", new Gson().toJson(model));
                setResult(3, data);
                finish();
            }
        });
        getList();

    }

    public void getList() {
        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetSalesPersonsMethod");
        prm.setDepotId(token.getWhouseId());
        prm.setFilter(editSearch.getText().toString());
        prm.setToken(token);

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
                JsonResult<List<SalesPersonInfo>> result = (JsonResult<List<SalesPersonInfo>>) jsonresult;
                if (result != null && result.getStatus()) {
                    selectList = (ArrayList<SalesPersonInfo>) result.getValues();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null) progress.dismiss();
                            SalesPersonAdapter adapter = new SalesPersonAdapter(SelectSalesPersonActivity.this, new ArrayList<>(selectList));
                            listView.setAdapter(adapter);
                        }
                    });
                }
            }
        }, new TypeToken<JsonResult<List<SalesPersonInfo>>>() {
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
}