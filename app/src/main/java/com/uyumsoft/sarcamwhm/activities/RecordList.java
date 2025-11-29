package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.InputType;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.RecordListAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.RecordModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class RecordList extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    ListView listView = null;
    ProgressDialog progress;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    UserModel currentUser;
    MobileToken token;
    private int documentType, entityId;
    private Boolean IsConsignment;
    private RecordModel selectedRecord;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_record_list);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();

        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        Bundle bundle = getIntent().getExtras();
        IsConsignment = bundle.getBoolean("IsConsignment");
        documentType = bundle.getInt("DocumentType");
        entityId = bundle.getInt("EntityId");

        ((Button) findViewById(R.id.btneditRecord)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        ((Button) findViewById(R.id.btndeleteRecord)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selectedRecord != null) {
                    Intent data = new Intent();
                    data.putExtra("selectedRecord", new Gson().toJson(selectedRecord));
                    setResult(6, data);
                    finish();
                } else {
                    ScreenHelper.showAlert(RecordList.this, "Listeden belge seçin!", "Belge seçilmedi!");
                    return;
                }
            }
        });

        listView = findViewById(R.id.listViewrecords);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                RecordListAdapter adapter = (RecordListAdapter) listView.getAdapter();
                adapter.setSelectedPosition(position);
                selectedRecord = adapter.getItem(position);
            }
        });
        ;

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        GetRecords();
    }

    public void updateDocument() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<Boolean>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<Boolean>>() {
            @Override
            protected ServiceResultModel<Boolean> doInBackground(Void... params) {
                ServiceResultModel<Boolean> serviceResult = new ServiceResultModel<Boolean>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                String result = "";
                try {
                    mainHelper.METHOD_NAME = "DeleteRecordForEdit";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    filter.filterId = documentType;
                    filter.id = selectedRecord.RecordModelId;
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("recordModelJson");
                    pi.setValue(gson.create().toJson(selectedRecord));
                    pi.setType(String.class);
                    piList.add(pi);

                    result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<Boolean> tmpModel = new ServiceResultModel<Boolean>();

                    tmpModel = (ServiceResultModel<Boolean>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Result == true) {
                        serviceResult.Success = true;
                        serviceResult.Result = true;
                        return serviceResult;
                    } else {
                        serviceResult.Success = false;
                        serviceResult.ErrorMessage = tmpModel.ErrorMessage;
                    }
                    //editOrderMSearch.requestFocus();

                } catch (Exception ex) {
                    Log.e("so.1", result);
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<Boolean> result) {
                try {
                    if (result.Success) {
                        setResult(10);
                        finish();
                    } else {
                        mainHelper.CallAlertMessage(RecordList.this, "Sunucu hatası:" + result.ErrorMessage);
                    }
                    if (progress != null) progress.dismiss();
                } catch (Exception ex) {
                    mainHelper.CallToastMessage(getApplicationContext(), ex.getMessage());
                    Log.e("so", ex.getMessage());
                    if (progress != null) progress.dismiss();
                }
            }
        };
        asyncTask.execute();
    }

    public void deleteDocument() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<Boolean>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<Boolean>>() {
            @Override
            protected ServiceResultModel<Boolean> doInBackground(Void... params) {
                ServiceResultModel<Boolean> serviceResult = new ServiceResultModel<Boolean>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "DeleteRecord";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("recordModelJson");
                    pi.setValue(gson.create().toJson(selectedRecord));
                    pi.setType(String.class);
                    piList.add(pi);

                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<Boolean> tmpModel = new ServiceResultModel<Boolean>();

                    tmpModel = (ServiceResultModel<Boolean>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Result == true) {
                        serviceResult.Success = true;
                        serviceResult.Result = true;
                        return serviceResult;
                    } else {
                        serviceResult.Success = false;
                        serviceResult.ErrorMessage = tmpModel.ErrorMessage;
                    }
                    //editOrderMSearch.requestFocus();

                } catch (Exception ex) {
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<Boolean> result) {
                try {
                    if (result.Success) {
                        GetRecords();
                    } else {
                        mainHelper.CallAlertMessage(RecordList.this, "Sunucu hatası:" + result.ErrorMessage);
                    }

                    if (progress != null) progress.dismiss();
                } catch (Exception ex) {
                    mainHelper.CallToastMessage(getApplicationContext(), ex.getMessage());
                    Log.e("so", ex.getMessage());
                    if (progress != null) progress.dismiss();
                }
            }
        };
        asyncTask.execute();
    }


    public void GetRecords() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.filterId = documentType;
        filter.branch_id = token.getBranchId();
        filter.entity_id = entityId;
        if (IsConsignment) {
            filter.purchaseSales = 2;
        } else {
            filter.purchaseSales = 1;
        }
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<RecordModel> t = new QueryHelper<RecordModel>(new OnCustomQueryEventListener<RecordModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<RecordModel>> result) {
                RecordListAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        myAdapter = new RecordListAdapter(RecordList.this, result.Result);

                    } else {
                        myAdapter = new RecordListAdapter(RecordList.this, new ArrayList<RecordModel>());
                        ScreenHelper.showAlert(RecordList.this, result.ErrorMessage, "Hata");
                    }
                } else {
                    myAdapter = new RecordListAdapter(RecordList.this, new ArrayList<RecordModel>());
                    ScreenHelper.showAlert(RecordList.this, "Sonuca ulaşılamadı tekrar deneyiniz.", "Hata");
                }
                listView.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
//        progress.show();
        t.getList("GetRecordList", piList, RecordModel.class);
    }

}
