package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.AssetLocationProcessAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.models.AssetCardModel;
import com.uyumsoft.sarcamwhm.models.BaseIdModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.TempDocumentDModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class AssetLocationProcess extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    //ArrayList<AssetCardModel> AssetCardArray;
    AssetLocationProcessAdapter myAdapter;
    List<AssetCardModel> selectList;
    ListView listViewProcess;
    TextView textTempDocumentD, textTempDInfo;
    EditText editTextSearchItem;
    Button btnSave,btnSearchItem,btnClearItem;
    CheckBox checkIsDelete;
    List<TempDocumentDModel> detailItemList;
    ViewGroup containerView;
    Boolean isDeleteProcess;
    TempDocumentMModel tempDocumentM;
    TempDocumentDModel tempDocumentD;
    Bundle beforeBundle;
    String locationCode;
    AssetCardModel assetCardModel;
    List<AssetCardModel> assetCardList;
    List<AssetCardModel> resultList;
    ArrayList<AssetCardModel> assetCardArrayList;




    int documentMId,locationId;
    boolean isAddNewDetail;// detayı sen eklersen
    //false ise okutulan item var mı diye bak
    //detayda var ise update qty_prm_read

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_location_process);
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
        documentMId = beforeBundle.getInt("documentMId");
        isAddNewDetail = beforeBundle.getBoolean("isAddNewDetail");
        locationId = beforeBundle.getInt("locationId");
        locationCode = beforeBundle.getString("locationCode");

        assetCardList = new ArrayList<>();
        isDeleteProcess = false;
        containerView = (ViewGroup) findViewById(R.id.container);
        listViewProcess = findViewById(R.id.listViewProcess);
        textTempDocumentD = findViewById(R.id.textTempDocumentD);
        textTempDInfo = findViewById(R.id.textTempDInfo);
        editTextSearchItem = findViewById(R.id.editTextSearchItem);
        btnSearchItem = findViewById(R.id.btnSearchItem);
        btnClearItem = findViewById(R.id.btnClearItem);
        checkIsDelete = findViewById(R.id.checkIsDelete);
        btnSave = findViewById(R.id.btnSave);

        detailItemList = new ArrayList<TempDocumentDModel>();
        assetCardArrayList = new ArrayList<AssetCardModel>();
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                transferTempDocument();
            }
        });
        listViewProcess.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
            }
        });



        editTextSearchItem.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    searchAssetLocationMethod();
                    return true;
                }
                return false;
            }
        });
        editTextSearchItem.requestFocus();
        getMList();

    }

    public void searchAssetLocationMethod() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.barcode = editTextSearchItem.getText().toString();
        filter.branch_id = token.getBranchId();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<AssetCardModel> t = new QueryHelper<AssetCardModel>(new OnCustomQueryEventListener<AssetCardModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<AssetCardModel>> result) {
                if (result.Result.size()!=0) {
                    if (result.Success) {

                        resultList = result.Result;

                        for (AssetCardModel item : resultList) {
                            if (checkIsDelete.isChecked() == true)
                            {
                                tempDocumentD = new TempDocumentDModel(0, documentMId, token.getUserId(), 0,
                                        0, 0, 0, null, "", item.ASSET_CARD_ID, item.ASSET_GNL_DESC, "",
                                        0, "", 0, "", "", "1", "1",
                                        token.getBranchId(), item.ASSET_CARD_ID, item.ASSET_LOCATION_ID, editTextSearchItem.getText().toString(), Float.parseFloat("1"), "",
                                        0,"",0,"",0,"",0,"");
                                assetCardModel = item;

                                InsertOrDeleteTempD();
                            }
                            else
                            {
                                boolean controlParam = true;
                                if (assetCardList != null) {
                                    for (AssetCardModel item2 : assetCardList) {
                                        if (item2.ASSET_CARD_ID == item.ASSET_CARD_ID) {
                                            controlParam = false;
                                        }
                                    }
                                }

                                if (controlParam == false) {
                                    mainHelper.CallAlertMessage(AssetLocationProcess.this, "Bu Sabit Kıymet Daha Önce Eklenmiştir.");


                                } else {
                                    assetCardList.add(item);
                                    assetCardArrayList.add(item);
                                    tempDocumentD = new TempDocumentDModel(0, documentMId, token.getUserId(), 0,
                                            0, 0, 0, null, "", item.ASSET_CARD_ID, item.ASSET_GNL_DESC, "",
                                            0, "", 0, "", "", "1", "1",
                                            token.getBranchId(), item.ASSET_CARD_ID, item.ASSET_LOCATION_ID, editTextSearchItem.getText().toString(), Float.parseFloat("1"), "",
                                            0,"",0,"",0,"",0,"");
                                    assetCardModel = item;



                                    if (locationId != tempDocumentD.ASSET_LOCATION_ID) {
                                        dialog = new Dialog(AssetLocationProcess.this);
                                        dialog.setContentView(R.layout.dialog_asset_location_update);
                                        //dialog.setTitle("Title...");

                                        // set the custom dialog components - text, image and button
                                        TextView textAssetCardName = (TextView) dialog.findViewById(R.id.textAssetCardName);
                                        TextView textLocation1 = (TextView) dialog.findViewById(R.id.textLocation1);
                                        TextView textLocation2 = (TextView) dialog.findViewById(R.id.textLocation2);
                                        Button btnCancel = (Button) dialog.findViewById(R.id.btnCancel);
                                        Button btnUpdate = (Button) dialog.findViewById(R.id.btnUpdate);
                                        textAssetCardName.setText(assetCardModel.ASSET_GNL_DESC);
                                        textLocation1.setText(assetCardModel.LOCATION_NAME);
                                        textLocation2.setText(locationCode);


                                        btnCancel.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View v) {
                                                dialog.hide();
                                                assetCardList.remove(assetCardModel);
                                                assetCardArrayList.remove(assetCardModel);
                                                editTextSearchItem.requestFocus();
                                                editTextSearchItem.setText("");

                                            }
                                        });


                                        btnUpdate.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View v) {
                                               dialog.hide();
                                               InsertOrDeleteTempD();

                                            }
                                        });

                                        dialog.show();
                                    }
                                    else
                                    {
                                        InsertOrDeleteTempD();

                                    }

                                }
                            }

                        }



                    }
                    else{
                        myAdapter = new AssetLocationProcessAdapter(AssetLocationProcess.this, new ArrayList<AssetCardModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }


                }
                else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sabit Kıymet Bulunamamıştır.");
                    editTextSearchItem.requestFocus();
                    editTextSearchItem.setText("");

                }

                if (progress != null) progress.dismiss();

            }
        },mainHelper);
        progress.show();
        t.getList("searchAssetLocationMethod",piList, AssetCardModel.class);
    }
    public void onBackPressed() {
        final Dialog dialogExit = new Dialog(AssetLocationProcess.this);
        dialogExit.setContentView(R.layout.dialog_temp_d_process_exit);
        Button btnGo = (Button) dialogExit.findViewById(R.id.btnGo);
        LinearLayout layoutGo = (LinearLayout) dialogExit.findViewById(R.id.layoutGo);
        Button btnHalf = (Button) dialogExit.findViewById(R.id.btnHalf);
        LinearLayout layoutHalf = (LinearLayout) dialogExit.findViewById(R.id.layoutHalf);
        Button btnDelete = (Button) dialogExit.findViewById(R.id.btnDelete);
        LinearLayout layoutDelete = (LinearLayout) dialogExit.findViewById(R.id.layoutDelete);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteTempDocument();
            }
        });
        btnHalf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        layoutGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogExit.hide();}
        });

        dialogExit.show();

    }
    public void deleteTempDocument(){
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "DeleteTempMaster";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    filter.id = documentMId;
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempMModelJson");
                    pi.setValue(gson.create().toJson(tempDocumentM));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<BaseIdModel> tmpModel = new ServiceResultModel<BaseIdModel>();

                    tmpModel = (ServiceResultModel<BaseIdModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        TempDocumentMModel modelVal = gson.create().fromJson(valueJson,TempDocumentMModel.class);
                        serviceResult.Result = modelVal;
                        return  serviceResult;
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
            protected void onPostExecute(ServiceResultModel<TempDocumentMModel> result) {
                try {
                    if (result.Success) {
                        finish();

                    } else {
                        mainHelper.CallAlertMessage(AssetLocationProcess.this, result.ErrorMessage);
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

    public void getMList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.id = documentMId;
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<TempDocumentMModel> t = new QueryHelper<TempDocumentMModel>(new OnCustomQueryEventListener<TempDocumentMModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentMModel>> result) {
                SelectBranchAdapter myAdapter;
                if (result != null){
                    if (result.Success){
                        for (TempDocumentMModel item:result.Result) {
                            tempDocumentM = item;
                        }
                        getDList();
                    }else{
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
            }
        },mainHelper);
        progress.show();
        t.getList("getTempDocumentMList",piList,TempDocumentMModel.class);
    }
    public void getDList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.id = documentMId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<TempDocumentDModel> t = new QueryHelper<TempDocumentDModel>(new OnCustomQueryEventListener<TempDocumentDModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentDModel>> result) {
                if (result != null){
                    if (result.Success){
                        detailItemList = result.Result;
                        assetCardArrayList = new ArrayList<>();
                        for (TempDocumentDModel item :result.Result)
                        {
                            assetCardArrayList.add(new AssetCardModel(item.ASSET_GNL_CARD_ID, item.ASSET_GNL_CARD_ID , item.BARCODE_NO ,item.ASSET_GNL_CODE,item.ASSET_GNL_CODE,item.ASSET_LOCATION_ID ,item.LOCATION_CODE,item.LOCATION_NAME ));
                        }
                        myAdapter = new AssetLocationProcessAdapter(AssetLocationProcess.this, assetCardArrayList);
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    myAdapter = new AssetLocationProcessAdapter(AssetLocationProcess.this, new ArrayList<AssetCardModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewProcess.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editTextSearchItem.requestFocus();
                mainHelper.hideKeyboard(AssetLocationProcess.this);
            }
        },mainHelper);
        progress.show();
        t.getList("getTempDocumentDList",piList,TempDocumentDModel.class);
    }

    public void InsertOrDeleteTempD(){
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentDModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentDModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentDModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentDModel> serviceResult = new ServiceResultModel<TempDocumentDModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "InsertOrDeleteTempD";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    filter.id = documentMId;
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempDModelJson");
                    pi.setValue(gson.create().toJson(tempDocumentD));
                    pi.setType(String.class);
                    piList.add(pi);
                    int isDeleteCount = 0;
                    if (checkIsDelete.isChecked() == true)isDeleteCount = 1;
                    pi = new PropertyInfo();
                    pi.setName("isDelete");
                    pi.setValue(isDeleteCount);
                    pi.setType(Integer.class);
                    piList.add(pi);
                    int isAdd = 0;
                    if (isAddNewDetail == true)isAdd = 1;
                    pi = new PropertyInfo();
                    pi.setName("isAddDetail");
                    pi.setValue(isAdd);
                    pi.setType(Integer.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<TempDocumentDModel> tmpModel = new ServiceResultModel<TempDocumentDModel>();

                    tmpModel = (ServiceResultModel<TempDocumentDModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        return  serviceResult;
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
            protected void onPostExecute(ServiceResultModel<TempDocumentDModel> result) {
                try {
                    if (result.Success) {
                            if(checkIsDelete.isChecked() == true)
                            {
                                List<AssetCardModel> tempAssetCard = null;
                                tempAssetCard = assetCardArrayList;
                                assetCardList =  new ArrayList<>();
                                assetCardArrayList = new ArrayList<>();
                                boolean controlParam = false;
                                for (AssetCardModel item : tempAssetCard)
                                {
                                    if(item.ASSET_CARD_ID != tempDocumentD.ASSET_GNL_CARD_ID)
                                    {
                                        assetCardList.add(item);
                                        assetCardArrayList.add(item);
                                    }
                                    else
                                    {
                                        controlParam = true;
                                    }
                                }
                                if(controlParam == false)
                                {
                                    mainHelper.CallToastMessage(getApplicationContext(), "Sabit Kıymet Okutulanlar İçinde Bulunamamıştır.");
                                    if (progress != null) progress.dismiss();
                                }


                                myAdapter = new AssetLocationProcessAdapter(AssetLocationProcess.this, assetCardArrayList);
                                listViewProcess.setAdapter(myAdapter);

                            }

                            myAdapter = new AssetLocationProcessAdapter(AssetLocationProcess.this, assetCardArrayList);
                            listViewProcess.setAdapter(myAdapter);
                            editTextSearchItem.requestFocus();
                            editTextSearchItem.setText("");
                            mainHelper.hideKeyboard(AssetLocationProcess.this);



                    } else {
                        mainHelper.CallAlertMessage(AssetLocationProcess.this, result.ErrorMessage);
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


    public void UpdateAssetLocation() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.item_id = assetCardModel.ASSET_CARD_ID;
        filter.location_id = locationId;
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<TempDocumentDModel> t = new QueryHelper<TempDocumentDModel>(new OnCustomQueryEventListener<TempDocumentDModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentDModel>> result) {
                if (result != null){
                    if (result.Success){
                        dialog.hide();
                        InsertOrDeleteTempD();
                        editTextSearchItem.requestFocus();
                        editTextSearchItem.setText("");
                    }else{
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                }else{
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
            }
        },mainHelper);
        progress.show();
        t.getList("UpdateAssetLocation",piList,TempDocumentDModel.class);
    }

    public void transferTempDocument(){
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "TransferTempDocument";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    filter.id = documentMId;
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<BaseIdModel> tmpModel = new ServiceResultModel<BaseIdModel>();

                    tmpModel = (ServiceResultModel<BaseIdModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        TempDocumentMModel modelVal = gson.create().fromJson(valueJson,TempDocumentMModel.class);
                        serviceResult.Result = modelVal;
                        return  serviceResult;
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
            protected void onPostExecute(ServiceResultModel<TempDocumentMModel> result) {
                try {
                    if (result.Success) {
                        mainHelper.CallAlertMessage(AssetLocationProcess.this,"İşleminiz başarıyla gerçekleştirilmiştir.");
                        Intent intent = new Intent();
                        intent.putExtra("isFinish",true);
                        setResult(99,intent);
                        finish();

                    } else {
                        mainHelper.CallAlertMessage(AssetLocationProcess.this, result.ErrorMessage);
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




}
