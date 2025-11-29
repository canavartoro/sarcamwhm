package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;


import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.adapters.BwhItemInfoAdapter;
import com.uyumsoft.sarcamwhm.adapters.ItemInfoAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.models.ItemBarcodeModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class ItemInfo extends AppCompatActivity {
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
    Bundle beforeBundle;
    int ItemId;

    ListView listViewItem;
    EditText editSearchItem;
    String header;
    BwhItemInfoAdapter bwhItemInfoAdapter;
    ItemBarcodeModel selectedItem;
    ItemInfoAdapter myAdapter;
    Button btnClearItem;




    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_info);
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
        beforeBundle = getIntent().getExtras();
        ItemId = beforeBundle.getInt("ItemId" , 0);


        btnClearItem = findViewById(R.id.btnClearItem);
        btnClearItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectList = null;
                editSearchItem.setText("");
                selectList = null;
                myAdapter = new ItemInfoAdapter(ItemInfo.this, new ArrayList<BwhItemModel>());
                listViewItem.setAdapter(myAdapter);
                editSearchItem.requestFocus();
                btnClearItem.setVisibility(View.GONE);
            }
        });
        listViewItem = findViewById(R.id.listViewItem);
        editSearchItem = findViewById(R.id.editSearchItem);
        mainHelper.hideKeyboard(ItemInfo.this);

        getList();

    }
    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.item_id =ItemId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<BwhItemModel> t = new QueryHelper<BwhItemModel>(new OnCustomQueryEventListener<BwhItemModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<BwhItemModel>> result) {
                if (result != null){
                    if (result.Success){
                        selectList = result.Result;
                        adapterItemList = result.Result;
                        myAdapter = new ItemInfoAdapter(ItemInfo.this, adapterItemList);
                        btnClearItem.setVisibility(View.VISIBLE);

                    }else{
                        myAdapter = new ItemInfoAdapter(ItemInfo.this, new ArrayList<BwhItemModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    myAdapter = new ItemInfoAdapter(ItemInfo.this, new ArrayList<BwhItemModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewItem.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                mainHelper.hideKeyboard(ItemInfo.this);
            }
        },mainHelper);
        progress.show();
        t.getList("GetItemInfo",piList,BwhItemModel.class);
    }

    public void searchItemMethod() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.barcode = editSearchItem.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.barcode = editSearchItem.getText().toString();
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<ItemBarcodeModel> t = new QueryHelper<ItemBarcodeModel>(new OnCustomQueryEventListener<ItemBarcodeModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ItemBarcodeModel>> result) {
                if (result.Result.size() != 0) {
                    if (result.Success) {


                        for (ItemBarcodeModel item : result.Result) {
                            selectedItem = item;
                        }
                        getList();

                    }
                    else{
                        myAdapter = new ItemInfoAdapter(ItemInfo.this, new ArrayList<BwhItemModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }
                    else {
                        mainHelper.CallToastMessage(getApplicationContext(), "Stok Kart Bulunamamıştır.");

                    }

                    if (progress != null) progress.dismiss();



            }
        },mainHelper);
        progress.show();
        t.getList("searchItemMethod",piList, ItemBarcodeModel.class);
    }


}



