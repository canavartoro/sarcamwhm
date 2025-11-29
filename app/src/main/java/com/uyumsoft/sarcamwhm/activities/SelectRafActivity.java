package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectBranchWhouse;
import com.uyumsoft.sarcamwhm.activities.SelectWorderOpDActivity;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectWorderOpDAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.FindPrdWorderParam;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.WorderInf;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectRafActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<BranchWhouseModel> selectList;
    ListView listViewRaf;
    EditText editraf;
    Button btnRafSearch;
    private int whouseId = 0;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editraf.setText(barkod);
                    getList();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_raf);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

       Bundle bundle = getIntent().getExtras();
        if(bundle != null) {
            whouseId = bundle.getInt("whouseId");
        }
        else {
            whouseId = token.getWhouseId();
        }

        //standart end
        listViewRaf = findViewById(R.id.listViewRaf);
        editraf = findViewById(R.id.editrafSearch);
        editraf.setOnKeyListener((v, keyCode, event) -> {
            // If the event is a key-down event on the "enter" button
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                // Perform action on key press
                getList();
                return true;
            }
            return false;
        });

        ((Button) findViewById(R.id.btnrafBarcode)).setOnClickListener(view -> {
            /*ScannedListener.setScannedListener(new IScannedListener() {
                @Override
                public void onScanned(Barcode barcode) {
                    if (barcode != null) {
                        editBranchWhouseSearch.setText(barcode.rawValue);
                        getList();
                    }
                }
            });*/
            Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(SelectRafActivity.this, true, false);
            startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
        });

        btnRafSearch = findViewById(R.id.btnrafSearch);
        btnRafSearch.setOnClickListener(view -> getList());
        listViewRaf.setClickable(true);
        listViewRaf.setOnItemClickListener((arg0, arg1, position, arg3) -> {
            BranchWhouseModel model = selectList.get(position);
            Intent data = new Intent();
            data.putExtra("selectedRaf", new Gson().toJson(model));
            setResult(7, data);
            finish();
        });

        getList();
        ScreenHelper.hideKeyboard(SelectRafActivity.this);
    }

    private void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(() -> {
            if (progress != null) progress.dismiss();
            mainHelper.CallToastMessage(getApplicationContext(), message);
        });
    }

    public void getList() {

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("SelectRafMethod");
        prm.setToken(token);
//        prm.setDepotId(token.getWhouseId());
        prm.setDepotId(whouseId);
        prm.setFilter(editraf.getText().toString());

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                showMessage(e.getMessage());
//                Looper.prepare();
//                runOnUiThread(new Runnable() {
//                    @Override
//                    public void run() {
//                        if (progress != null) progress.dismiss();
//                        mainHelper.CallToastMessage(getApplicationContext(), message);
//                    }
//                });
//                Looper.loop();
            }

            @Override
            public void onResponse(Object jsonresult) {
                JsonResult<ArrayList<BranchWhouseModel>> result = (JsonResult<ArrayList<BranchWhouseModel>>) jsonresult;
                SelectBranchWhouseAdapter myAdapter;
                if (result.getStatus() && result.getValues() != null) {
                    selectList = result.getValues();
                    myAdapter = new SelectBranchWhouseAdapter(SelectRafActivity.this, result.getValues());
                } else {
                    myAdapter = new SelectBranchWhouseAdapter(SelectRafActivity.this, new ArrayList<>());
                    showMessage(result.getMessage());
                }

                final SelectBranchWhouseAdapter adapter = myAdapter;
                new Handler(Looper.getMainLooper()).post(() -> {
                    listViewRaf.setAdapter(adapter);
                    if (progress != null) progress.dismiss();
                    editraf.requestFocus();
                    ScreenHelper.hideKeyboard(SelectRafActivity.this);
                });
            }
        }, new TypeToken<JsonResult<List<BranchWhouseModel>>>() {
        }.getType());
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