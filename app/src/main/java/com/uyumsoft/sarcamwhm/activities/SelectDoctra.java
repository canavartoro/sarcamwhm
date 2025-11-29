package com.uyumsoft.sarcamwhm.activities;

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

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.SelectDoctraAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectDoctra extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Bundle beforeBundle;
    boolean IsDoctra2 = false;

    List<DoctraModel> selectList;
    ListView listViewDoctra;
    EditText editDoctraSearch;
    Button btnDoctraSearch;
    int doctraType;
    String methodName;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_doctra);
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
        doctraType = beforeBundle.getInt("doctraType");
        IsDoctra2 = beforeBundle.getBoolean("IsDoctra2", false);
        if (IsDoctra2) {
            methodName = "GetDoctra2List";
        } else {
            methodName = "GetDoctraList";

        }

        listViewDoctra = findViewById(R.id.listViewDoctra);
        editDoctraSearch = findViewById(R.id.editDoctraSearch);
        editDoctraSearch.setOnKeyListener(new View.OnKeyListener() {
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
        btnDoctraSearch = findViewById(R.id.btnDoctraSearch);
        btnDoctraSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewDoctra.setClickable(true);
        listViewDoctra.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                DoctraModel model = selectList.get(position);
                android.content.Intent data = new Intent();
                data.putExtra("selectedDoctra", new Gson().toJson(model));
                setResult(2, data);
                finish();
            }
        });
        getList();
    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editDoctraSearch.getText().toString());
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.purchaseSales = doctraType;
        filter.co_id = token.getCoId();

        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<DoctraModel> t = new QueryHelper<DoctraModel>(new OnCustomQueryEventListener<DoctraModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<DoctraModel>> result) {
                SelectDoctraAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        selectList = result.Result;
                        myAdapter = new SelectDoctraAdapter(SelectDoctra.this, result.Result);
                    } else {
                        myAdapter = new SelectDoctraAdapter(SelectDoctra.this, new ArrayList<DoctraModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new SelectDoctraAdapter(SelectDoctra.this, new ArrayList<DoctraModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewDoctra.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editDoctraSearch.requestFocus();
                mainHelper.hideKeyboard(SelectDoctra.this);
            }
        }, mainHelper);
        progress.show();
        t.getList(methodName, piList, DoctraModel.class);
    }


}
