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
import com.uyumsoft.sarcamwhm.adapters.SelectProjectAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectVehicleAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ProjectModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.models.VehicleModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class selectVehicleActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<VehicleModel> selectList;
    ListView listViewVehicle;
    EditText editVehicleSearch;
    Button btnVehicleSearch;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_vehicle);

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
        listViewVehicle = findViewById(R.id.listViewVehicle);
        editVehicleSearch = findViewById(R.id.editVehicleSearch);
        editVehicleSearch.setOnKeyListener((v, keyCode, event) -> {
            // If the event is a key-down event on the "enter" button
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                // Perform action on key press
                getList();
                return true;
            }
            return false;
        });
        btnVehicleSearch = findViewById(R.id.btnVehicleSearch);
        btnVehicleSearch.setOnClickListener(view -> getList());
        listViewVehicle.setClickable(true);
        listViewVehicle.setOnItemClickListener((arg0, arg1, position, arg3) -> {
            VehicleModel model = selectList.get(position);
            Intent data = new Intent();
            data.putExtra("selectedVehicle", new Gson().toJson(model));
            setResult(18, data);
            finish();
        });
        getList();
        mainHelper.hideKeyboard(selectVehicleActivity.this);
    }

    private ProgressDialog getProgress(boolean isShow) {
        if (progress == null && isShow) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editVehicleSearch.getText().toString());
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<VehicleModel> t = new QueryHelper<>((OnCustomQueryEventListener<VehicleModel>) result -> {
            SelectVehicleAdapter myAdapter;
            if (result != null) {
                if (result.Success) {
                    selectList = result.Result;
                    myAdapter = new SelectVehicleAdapter(selectVehicleActivity.this, result.Result);
                } else {
                    myAdapter = new SelectVehicleAdapter(selectVehicleActivity.this, new ArrayList<>());
                    mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                }
            } else {
                myAdapter = new SelectVehicleAdapter(selectVehicleActivity.this, new ArrayList<>());
                mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
            }
            listViewVehicle.setAdapter(myAdapter);
            if (progress != null) progress.dismiss();
            editVehicleSearch.requestFocus();
            mainHelper.hideKeyboard(selectVehicleActivity.this);
        }, mainHelper);
        getProgress(true).show();
        t.getList("GetVehicleList", piList, VehicleModel.class);
    }
}
