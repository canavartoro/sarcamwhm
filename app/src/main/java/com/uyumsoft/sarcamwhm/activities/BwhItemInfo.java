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
import android.widget.TextView;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.adapters.BwhItemInfoAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class BwhItemInfo extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<BwhItemModel> selectList;
    ArrayList<BwhItemModel> BwhItemFilterList;
    ArrayList<BwhItemModel> adapterItemList;

    ListView listViewItem;
    EditText editSearchItem;
    TextView bwhItemScreenInfo;
    Bundle beforeBundle;
    String header;
    BwhItemInfoAdapter bwhItemInfoAdapter;
    int ItemId;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {

        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editSearchItem.setText(barkod);
                    if (progress != null) {
                        if (progress.isShowing()) progress.dismiss();
                        progress.show();
                    }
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
        setContentView(R.layout.activity_bwh_item_info);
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
        beforeBundle = getIntent().getExtras();
        header = beforeBundle.getString("header", "");
        bwhItemScreenInfo = findViewById(R.id.bwhItemScreenInfo);

        listViewItem = findViewById(R.id.listViewItem);

        ((Button) findViewById(R.id.btnBarcodeItem)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*ScannedListener.setScannedListener(new IScannedListener() {
                    @Override
                    public void onScanned(Barcode barcode) {
                        if (barcode != null) {
                            editSearchItem.setText(barcode.rawValue);
                            if (progress != null) {
                                if (progress.isShowing()) progress.dismiss();
                                progress.show();
                            }
                            getList();
                        }
                    }
                });*/
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(BwhItemInfo.this, true, false);
                BwhItemInfo.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        listViewItem.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                BwhItemModel model = selectList.get(position);
                Intent intent = new Intent(getApplicationContext(), ItemInfo.class);
                intent.putExtra("ItemId", model.ItemId);
                startActivity(intent);
//                finish();
            }
        });

        editSearchItem = findViewById(R.id.editSearchItem);
        editSearchItem.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on key press
                    getList();
//                    SearchItemMethod();
                    return true;
                }
                return false;
            }
        });

        ((Button) findViewById(R.id.btnSearchFilter)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (progress != null) {
                    if (progress.isShowing()) progress.dismiss();
                    progress.show();
                }
                getList();
            }
        });


        getList();
        mainHelper.hideKeyboard(BwhItemInfo.this);
        editSearchItem.requestFocus();

    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.searchText = editSearchItem.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<BwhItemModel> t = new QueryHelper<BwhItemModel>(new OnCustomQueryEventListener<BwhItemModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<BwhItemModel>> result) {
                BwhItemInfoAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        selectList = result.Result;
                        adapterItemList = result.Result;
                        myAdapter = new BwhItemInfoAdapter(BwhItemInfo.this, adapterItemList);
                    } else {
                        myAdapter = new BwhItemInfoAdapter(BwhItemInfo.this, new ArrayList<BwhItemModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new BwhItemInfoAdapter(BwhItemInfo.this, new ArrayList<BwhItemModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewItem.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editSearchItem.setText("");
                editSearchItem.requestFocus();
                mainHelper.hideKeyboard(BwhItemInfo.this);
            }
        }, mainHelper);
        progress.show();
        t.getList("GetBwhItemInfo", piList, BwhItemModel.class);
    }

    public void SearchItemMethod() {
        BwhItemFilterList = new ArrayList<BwhItemModel>();
        for (BwhItemModel item : selectList) {
            if (item.ItemCode.startsWith(editSearchItem.getText().toString().toUpperCase()) || item.ItemName.startsWith(editSearchItem.getText().toString().toUpperCase())) {
                BwhItemFilterList.add(item);
            }
        }
        if (BwhItemFilterList != null) {

            bwhItemInfoAdapter = new BwhItemInfoAdapter(BwhItemInfo.this, BwhItemFilterList);
            listViewItem.setAdapter(bwhItemInfoAdapter);
            selectList = BwhItemFilterList;
            editSearchItem.requestFocus();

        } else {
            bwhItemInfoAdapter = new BwhItemInfoAdapter(BwhItemInfo.this, adapterItemList);
            listViewItem.setAdapter(bwhItemInfoAdapter);
            selectList = adapterItemList;
            editSearchItem.requestFocus();

        }
        PurchaseOrderDetailProcess.hideKeyboard(BwhItemInfo.this);
        editSearchItem.requestFocus();
    }

}
