package com.uyumsoft.sarcamwhm.activities;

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
import com.uyumsoft.sarcamwhm.adapters.SelectProjectAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ProjectModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectProject extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<ProjectModel> selectList;
    ListView listViewProject;
    EditText editProjectSearch;
    Button btnProjectSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_project);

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
        listViewProject = findViewById(R.id.listViewProject);
        editProjectSearch = findViewById(R.id.editProjectSearch);
        editProjectSearch.setOnKeyListener(new View.OnKeyListener() {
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
        btnProjectSearch = findViewById(R.id.btnProjectSearch);
        btnProjectSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewProject.setClickable(true);
        listViewProject.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                ProjectModel model = selectList.get(position);
                Intent data = new Intent();
                data.putExtra("selectedProject",new Gson().toJson(model));
                setResult(15,data);
                finish();
            }
        });
        getList();
        mainHelper.hideKeyboard(SelectProject.this);

    }
    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editProjectSearch.getText().toString());
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<ProjectModel> t = new QueryHelper<ProjectModel>(new OnCustomQueryEventListener<ProjectModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ProjectModel>> result) {
                SelectProjectAdapter myAdapter;
                if (result != null){
                    if (result.Success){
                        selectList = result.Result;
                        myAdapter = new SelectProjectAdapter(SelectProject.this, result.Result);
                    }else{
                        myAdapter = new SelectProjectAdapter(SelectProject.this, new ArrayList<ProjectModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    myAdapter = new SelectProjectAdapter(SelectProject.this, new ArrayList<ProjectModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewProject.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editProjectSearch.requestFocus();
                mainHelper.hideKeyboard(SelectProject.this);
            }
        },mainHelper);
        progress.show();
        t.getList("GetProjectList",piList,ProjectModel.class);
    }
}
