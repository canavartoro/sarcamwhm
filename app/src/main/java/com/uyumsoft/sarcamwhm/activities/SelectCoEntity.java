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
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.adapters.SelectCoEntityAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectCoEntity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<CoEntityModel> selectList;
    ListView listViewCoEntity;
    EditText editCoEntitySearch;
    Button btnCoEntitySearch;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_co_entity);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if(mainPreferences.getString("user", "") != null){
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""),UserModel.class);
        }
        if(!mainPreferences.getString("token", "").equals("")){
            token = new Gson().fromJson(mainPreferences.getString("token", ""),MobileToken.class);
        }
        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        //standart end
        listViewCoEntity = findViewById(R.id.listViewCoEntity);
        editCoEntitySearch = findViewById(R.id.editCoEntitySearch);
        editCoEntitySearch.setOnKeyListener(new View.OnKeyListener() {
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
        mainHelper.hideKeyboard(SelectCoEntity.this);
        btnCoEntitySearch = findViewById(R.id.btnCoEntitySearch);
        btnCoEntitySearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewCoEntity.setClickable(true);
        listViewCoEntity.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                CoEntityModel model = selectList.get(position);
                Intent data = new Intent();
                data.putExtra("selectedCoEntity",new Gson().toJson(model));
                setResult(1,data);
                finish();
            }
        });
    }
    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editCoEntitySearch.getText().toString());
        filter.co_id = token.getCoId();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<CoEntityModel> t = new QueryHelper<CoEntityModel>(new OnCustomQueryEventListener<CoEntityModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<CoEntityModel>> result) {
                SelectCoEntityAdapter myAdapter;
                if (result != null){
                    if (result.Success){
                        selectList = result.Result;
                        myAdapter = new SelectCoEntityAdapter(SelectCoEntity.this, result.Result);
                    }else{
                        myAdapter = new SelectCoEntityAdapter(SelectCoEntity.this, new ArrayList<CoEntityModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    myAdapter = new SelectCoEntityAdapter(SelectCoEntity.this, new ArrayList<CoEntityModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewCoEntity.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editCoEntitySearch.requestFocus();
                mainHelper.hideKeyboard(SelectCoEntity.this);
            }
        },mainHelper);
        progress.show();
        t.getList("GetCoEntityList",piList,CoEntityModel.class);
    }
}
