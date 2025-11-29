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

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectBranchWhouse extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<BranchWhouseModel> selectList;
    ListView listViewBranchWhouse;
    EditText editBranchWhouseSearch;
    Button btnBranchWhouseSearch;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editBranchWhouseSearch.setText(barkod);
                    getList();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_branch_whouse);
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
        listViewBranchWhouse = findViewById(R.id.listViewBranchWhouse);
        editBranchWhouseSearch = findViewById(R.id.editBranchWhouseSearch);
        editBranchWhouseSearch.setOnKeyListener(new View.OnKeyListener() {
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

        ((Button) findViewById(R.id.btnBarcodeItem)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*ScannedListener.setScannedListener(new IScannedListener() {
                    @Override
                    public void onScanned(Barcode barcode) {
                        if (barcode != null) {
                            editBranchWhouseSearch.setText(barcode.rawValue);
                            getList();
                        }
                    }
                });*/
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(SelectBranchWhouse.this, true, false);
                startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        btnBranchWhouseSearch = findViewById(R.id.btnBranchWhouseSearch);
        btnBranchWhouseSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewBranchWhouse.setClickable(true);
        listViewBranchWhouse.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                BranchWhouseModel model = selectList.get(position);
                Intent data = new Intent();
                data.putExtra("selectedBranchWhouse", new Gson().toJson(model));
                setResult(6, data);
                finish();
            }
        });

        getList();
        mainHelper.hideKeyboard(SelectBranchWhouse.this);

    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        int whouseId = token.getWhouseId();
        token.setWhouseId(0);
        pi.setValue(gson.create().toJson(token));
        token.setWhouseId(whouseId);
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editBranchWhouseSearch.getText().toString());
        pi = new PropertyInfo();
        filter.branch_id = token.getBranchId();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<BranchWhouseModel> queryHelper = new QueryHelper<BranchWhouseModel>(new OnCustomQueryEventListener<BranchWhouseModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<BranchWhouseModel>> result) {
                SelectBranchWhouseAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        selectList = result.Result;
                        myAdapter = new SelectBranchWhouseAdapter(SelectBranchWhouse.this, result.Result);
                    } else {
                        myAdapter = new SelectBranchWhouseAdapter(SelectBranchWhouse.this, new ArrayList<BranchWhouseModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new SelectBranchWhouseAdapter(SelectBranchWhouse.this, new ArrayList<BranchWhouseModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewBranchWhouse.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editBranchWhouseSearch.requestFocus();
                mainHelper.hideKeyboard(SelectBranchWhouse.this);
            }
        }, mainHelper);
        progress.show();
        queryHelper.getList("GetBranchWhouseList", piList, BranchWhouseModel.class);
    }
}
