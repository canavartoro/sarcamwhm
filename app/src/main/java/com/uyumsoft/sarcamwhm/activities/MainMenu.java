package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.palletshipment.PalletShipmentActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.common.UserParamUtility;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BaseIdModel;
import com.uyumsoft.sarcamwhm.models.BranchModel;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.HandsetParamModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.OutPacKageD;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.RafSayimDetay;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class MainMenu extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    List<BranchWhouseModel> whouseList;
    BranchWhouseModel whouseModel;
    TempDocumentMModel tempDocumentMModel;
    BranchModel branchModel;

    //standart end

    Button btnSelectBranch, btnPurchaseOrder, btnSelectWhouse, btnConsignmentOperations, btnAssetCardMenu, btnItemProcess, btnExit, btnPackage;
    ViewGroup containerView;
    LinearLayout layout;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState, @Nullable PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
    }

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        //Standart start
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

        findViewById(R.id.btnInput).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), FreeInputActivity.class);
            startActivity(intent);

//testMethod();

        });

        btnPackage = findViewById(R.id.btnPackage);
        btnPackage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (whouseModel == null) {
                    ScreenHelper.showAlert(MainMenu.this, "Depo seçilmedi! İş yeri ve depo seçin.", "Upps!");
                    return;
                }

                Intent intent = new Intent(getApplicationContext(), PackageMenuActivity.class);
                startActivity(intent);
            }
        });


        btnSelectBranch = findViewById(R.id.btnSelectBranch);
        btnSelectBranch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranch.class);
                startActivityForResult(intent, 11);
            }
        });

        findViewById(R.id.btnKalite).setOnClickListener(view -> {
//            Intent intent = new Intent(getApplicationContext(), QualityControlActivity.class);
//            startActivity(intent);
                Intent intent = new Intent(getApplicationContext(), QualityMenuActivity.class);
                startActivity(intent);
        });


        btnAssetCardMenu = findViewById(R.id.btnAssetCardMenu);
        btnAssetCardMenu.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), AssetCardMenu.class);
            startActivity(intent);
        });

        btnItemProcess = findViewById(R.id.btnItemProcess);
        btnItemProcess.setOnClickListener(view -> {

            if (whouseModel == null) {
                ScreenHelper.showAlert(MainMenu.this, "Depo seçilmedi! İş yeri ve depo seçin.", "Upps!");
                return;
            }

            Intent intent = new Intent(getApplicationContext(), ItemProcessMenu.class);
            intent.putExtra("whouseName", whouseModel.WhouseName);
            startActivityForResult(intent, 15);
        });

        findViewById(R.id.btnermassevk_mainmenu).setOnClickListener(view -> {
            if (whouseModel == null) {
                ScreenHelper.showAlert(MainMenu.this, "Depo seçilmedi! İş yeri ve depo seçin.", "Upps!");
                return;
            }

            Intent intent = new Intent(getApplicationContext(), ErmasPlakaSevkActivity.class);
            startActivity(intent);
        });

        btnSelectWhouse = findViewById(R.id.btnSelectWhouse);
        btnSelectWhouse.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
            startActivityForResult(intent, 6);
        });

        btnPurchaseOrder = findViewById(R.id.btnPurchaseOrder);
        btnPurchaseOrder.setOnClickListener(view -> {

            if (whouseModel == null) {
                ScreenHelper.showAlert(MainMenu.this, "Depo seçilmedi! İş yeri ve depo seçin.", "Upps!");
                return;
            }

            Intent intent = new Intent(getApplicationContext(), PurchaseOrderMenu.class);
            startActivity(intent);
        });

        btnConsignmentOperations = findViewById(R.id.btnConsignmentOperations);
        btnConsignmentOperations.setOnClickListener(view -> {

            if (whouseModel == null) {
                ScreenHelper.showAlert(MainMenu.this, "Depo seçilmedi! İş yeri ve depo seçin.", "Upps!");
                return;
            }

            Intent intent = new Intent(getApplicationContext(), ConsignmentMenu.class);
            startActivity(intent);
        });

        findViewById(R.id.btnKMKProduct).setOnClickListener(view -> {

            if (whouseModel == null) {
                ScreenHelper.showAlert(MainMenu.this, "Depo seçilmedi! İş yeri ve depo seçin.", "Upps!");
                return;
            }

            Intent intent = new Intent(getApplicationContext(), KMKWoAcAddActivity.class);
            startActivity(intent);
        });

        //disabledButtons();
        disabledButtonsForBranch();
        getTempM();


        if (mainPreferences.getString("branch", "") != null) {
            branchModel = new Gson().fromJson(mainPreferences.getString("branch", ""), BranchModel.class);
            if (branchModel != null && branchModel.getBranchId() > 0) {
                token.setBranchId(branchModel.getBranchId());
                token.setCoId(branchModel.getCoId());
                mainPrefsEditor.putString("token", gson.create().toJson(token));
                mainPrefsEditor.commit();
                btnSelectBranch.setText("" + branchModel.BranchDesc);
                btnSelectBranch.setTextColor(getResources().getColor(R.color.colorAccent));
                token.setWhouseId(0);
                btnSelectWhouse.setText("Depo Seçiniz");
                //getBranchParams();
                disabledButtons();
                enabledButtonsForBranch();
                getProgress(true).show();
                getUserParameters();
            }
        }

        if (mainPreferences.getString("branchWhouse", "") != null) {
            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                btnSelectWhouse.setText("" + whouseModel.WhouseName);
                btnSelectWhouse.setTextColor(getResources().getColor(R.color.colorPrimary));
                token.setWhouseId(whouseModel.WhouseId);
                mainPrefsEditor.putString("token", gson.create().toJson(token));
                mainPrefsEditor.commit();
                enabledButtons();
            }
        }
        btnAssetCardMenu.setVisibility(View.GONE);

        if (branchModel == null || whouseModel == null) {
            disabledButtons();
        }

        /*final restClient rest = new restClient();
        rest.execute(prm, new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @RequiresApi(api = Build.VERSION_CODES.KITKAT)
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    try {

                        String responseBodyString = response.body().string().toString();

                        JsonResult result = rest.getGson().fromJson(responseBodyString, new TypeToken<JsonResult>() {
                        }.getType());

                        if(result != null) {
                            ScreenHelper.showAlert(MainMenu.this, result.getMessage(), "Upps!");
                            return;
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
            }
        });*/

    }

    public void enabledButtonsForBranch() {
        //btnAssetCardMenu.setEnabled(true);

    }

    public void disabledButtonsForBranch() {
        //btnAssetCardMenu.setEnabled(false);
    }

    public void enabledButtons() {
        btnPurchaseOrder.setEnabled(true);
        btnConsignmentOperations.setEnabled(true);
        btnItemProcess.setEnabled(true);
        btnPackage.setEnabled(true);
        findViewById(R.id.btnKalite).setEnabled(true);

    }

    public void disabledButtons() {
        btnPurchaseOrder.setEnabled(false);
        btnConsignmentOperations.setEnabled(false);
        btnItemProcess.setEnabled(false);
        btnPackage.setEnabled(false);
        findViewById(R.id.btnKalite).setEnabled(false);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 11 && resultCode == 11) {
            if (data != null && !(data.getStringExtra("selectedBranch").toString().equals(""))) {
                System.err.println(data.getStringExtra("selectedBranch").toString());
                Log.d("isyeri", data.getStringExtra("selectedBranch").toString());
                BranchModel model = (BranchModel) gson.create().fromJson(data.getStringExtra("selectedBranch").toString(), BranchModel.class);
                if (model.BranchId > 0) {
                    token.setBranchId(model.BranchId);
                    token.setCoId(model.CoId);
                    mainPrefsEditor.putString("token", gson.create().toJson(token));
                    mainPrefsEditor.commit();
                    mainPrefsEditor.putString("user", gson.create().toJson(currentUser));
                    mainPrefsEditor.commit();
                    mainPrefsEditor.putString("branch", gson.create().toJson(model));
                    mainPrefsEditor.commit();
                    btnSelectBranch.setText("" + model.BranchDesc);
                    btnSelectBranch.setTextColor(getResources().getColor(R.color.colorAccent));
                    //getBranchParams();
                    token.setWhouseId(0);
                    btnSelectWhouse.setText("Depo Seçiniz");
                    disabledButtons();
                    enabledButtonsForBranch();
                    getProgress(true).show();
                    getUserParameters();
                }
            }
            super.onActivityResult(requestCode, resultCode, data);
        }

        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                BranchWhouseModel modelW = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);

                System.out.println(data.getStringExtra("selectedBranchWhouse").toString());
                if (modelW.WhouseId > 0) {
                    whouseModel = modelW;
                    token.setWhouseId(modelW.WhouseId);
                    mainPrefsEditor.putString("branchWhouse", gson.create().toJson(modelW));
                    mainPrefsEditor.commit();
                    mainPrefsEditor.putString("token", gson.create().toJson(token));
                    mainPrefsEditor.commit();
                    btnSelectWhouse.setText("" + modelW.WhouseName);
                    btnSelectWhouse.setTextColor(getResources().getColor(R.color.colorPrimary));

                    if (token.getWhouseId() > 0) {
                        enabledButtons();
                    }
                }
            }
        }
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        if (requestCode == 1 && resultCode == 99) {
            mainHelper.CallAlertMessage(MainMenu.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
        }
    }

    public void getTempM() {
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
        QueryHelper<TempDocumentMModel> t = new QueryHelper<TempDocumentMModel>(new OnCustomQueryEventListener<TempDocumentMModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentMModel>> result) {
                SelectBranchAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        if (result.Result.size() != 0) {
                            for (TempDocumentMModel item : result.Result) {
                                tempDocumentMModel = item;
                            }
                            dialog = new Dialog(MainMenu.this);
                            dialog.setContentView(R.layout.dialog_half_document);
                            //dialog.setTitle("Title...");
                            dialog.setCancelable(false);
                            // set the custom dialog components - text, image and button
                            Button btnCancel = (Button) dialog.findViewById(R.id.btnCancel);
                            Button btnContinuation = (Button) dialog.findViewById(R.id.btnContinuation);


                            btnCancel.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    deleteTempDocument();
                                }
                            });

                            btnContinuation.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {


                                    token.setBranchId(tempDocumentMModel.BRANCH_ID);
                                    token.setCoId(tempDocumentMModel.CO_ID);
                                    token.setWhouseId(tempDocumentMModel.WHOUSE_ID);
                                    mainPrefsEditor.putString("token", gson.create().toJson(token));
                                    mainPrefsEditor.commit();
                                    mainPrefsEditor.putString("user", gson.create().toJson(currentUser));
                                    mainPrefsEditor.commit();
                                    btnSelectBranch.setText("" + tempDocumentMModel.BRANCH_NAME);
                                    btnSelectBranch.setTextColor(getResources().getColor(R.color.colorAccent));
                                    if (token.getWhouseId() > 0) {
                                        whouseModel = new BranchWhouseModel(tempDocumentMModel.WHOUSE_ID, tempDocumentMModel.BRANCH_ID, "", tempDocumentMModel.WHOUSE_NAME);
                                        btnSelectWhouse.setText("" + tempDocumentMModel.WHOUSE_NAME);
                                        btnSelectWhouse.setTextColor(getResources().getColor(R.color.colorPrimary));
                                        enabledButtons();
                                    }

                                    enabledButtonsForBranch();


                                    if (tempDocumentMModel.DOCUMENT_TYPE == 10) {
                                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", false);
                                        intent.putExtra("IsEndScreen", true);
                                        intent.putExtra("header", "Satınalma Kabulü");
                                        intent.putExtra("entityIdForOrder", tempDocumentMModel.ENTITY_ID);
                                        intent.putExtra("doctraType", 1);
                                        intent.putExtra("MoreThanOrderQty", true);
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);

                                        startActivityForResult(intent, 1);
                                    }
                                    if (tempDocumentMModel.DOCUMENT_TYPE == 20) {
                                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", true);
                                        intent.putExtra("header", "Direkt Kabul");
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);

                                        startActivityForResult(intent, 1);
                                    }

                                    if (tempDocumentMModel.DOCUMENT_TYPE == 30) {
                                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", true);
                                        intent.putExtra("IsCountWithLocation", tempDocumentMModel.COUNT_WITH_LOCATION);
                                        intent.putExtra("header", "Depo Sayım");
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);

                                        startActivityForResult(intent, 1);
                                    }
                                    if (tempDocumentMModel.DOCUMENT_TYPE == 40) {
                                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", false);
                                        intent.putExtra("IsEndScreen", true);
                                        intent.putExtra("header", "Sipariş Sevk");
                                        intent.putExtra("entityIdForOrder", tempDocumentMModel.ENTITY_ID);
                                        intent.putExtra("doctraType", 1);
                                        intent.putExtra("MoreThanOrderQty", false);
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);

                                        startActivityForResult(intent, 1);
                                    }

                                    if (tempDocumentMModel.DOCUMENT_TYPE == 50) {
                                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", true);
                                        intent.putExtra("header", "Direkt Sevk");
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);

                                        startActivityForResult(intent, 1);
                                    }

                                    if (tempDocumentMModel.DOCUMENT_TYPE == 60) {
                                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", true);
                                        intent.putExtra("header", "Stok Hareket" + " - " + tempDocumentMModel.DOC_TRA_NAME);
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);
                                        startActivityForResult(intent, 1);
                                    }

                                    if (tempDocumentMModel.DOCUMENT_TYPE == 70) {

                                        Intent intent = new Intent(getApplicationContext(), AssetLocationProcess.class);
                                        intent.putExtra("documentMId", tempDocumentMModel.DOCUMENT_M_ID);
                                        intent.putExtra("isAddNewDetail", true);
                                        intent.putExtra("locationId", tempDocumentMModel.ASSET_LOCATION_ID);
                                        intent.putExtra("locationCode", tempDocumentMModel.LOCATION_NAME);
                                        intent.putExtra("DocumentType", tempDocumentMModel.DOCUMENT_TYPE);
                                        startActivityForResult(intent, 1);
                                    }
                                    dialog.hide();

                                }
                            });

                            dialog.show();


                        }


                    } else {
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
        progress.show();
        t.getList("GetTempDocumentMForHalfDocument", piList, TempDocumentMModel.class);
    }

    public void deleteTempDocument() {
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
                    filter.id = tempDocumentMModel.DOCUMENT_M_ID;
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempMModelJson");
                    pi.setValue(gson.create().toJson(tempDocumentMModel));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<BaseIdModel> tmpModel = new ServiceResultModel<BaseIdModel>();

                    tmpModel = (ServiceResultModel<BaseIdModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        TempDocumentMModel modelVal = gson.create().fromJson(valueJson, TempDocumentMModel.class);
                        serviceResult.Result = modelVal;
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
            protected void onPostExecute(ServiceResultModel<TempDocumentMModel> result) {
                try {
                    if (result.Success) {
//                        disabledButtons();
//                        disabledButtonsForBranch();
                        dialog.hide();
                        getTempM();
                    } else {
                        mainHelper.CallAlertMessage(MainMenu.this, result.ErrorMessage);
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

    public void getBranchParams() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<HandsetParamModel> t = new QueryHelper<HandsetParamModel>(new OnCustomQueryEventListener<HandsetParamModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<HandsetParamModel>> result) {
                if (result != null) {
                    if (result.Success) {
                        if (result.Result.size() != 0) {
                            for (HandsetParamModel param : result.Result) {
                                if (!param.Value.isEmpty()) {
                                    mainPrefsEditor.putString(param.PageCode + "-" + param.KeyCode, param.Value);
                                    mainPrefsEditor.commit();
                                }
                            }
                        }
                    } else {
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
        progress.show();
        t.getList("GetHandsetParam", piList, HandsetParamModel.class);
    }

    private ProgressDialog getProgress(Boolean isShows) {
        if (progress == null && isShows) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    private void getUserParameters() {

        try {
            SelectParam param = new SelectParam();
            param.setAction("HandsetBranchParametreMethod");
            param.setToken(token);
            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        mainHelper.CallAlertMessage(MainMenu.this, "Sunucu hatasi! " + e.getMessage());
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<String> result = (JsonResult<String>) jsonresult;
                    if (result != null && result.getStatus()) {
                        UserParamUtility.setInstance(result.getValues());
                    }
                    else {
                        runOnUiThread(() -> {
                            mainHelper.CallAlertMessage(MainMenu.this, "Sunucu hatasi! " + result.getMessage());
                        });
                    }
                }
            }, String.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }

    }

    private void testMethod() {
        SelectParam param = new SelectParam();
        param.setToken(token);
        param.setAction("PrintTestMethod");

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                e.printStackTrace();
                final String err = e.getMessage();
                runOnUiThread(() -> {
                    ScreenHelper.showAlert(MainMenu.this, err, "Hata!");
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<Boolean> result = (JsonResult<Boolean>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        ScreenHelper.showAlert(MainMenu.this, result.getMessage(), "Hata!");
                    }
                });
            }
        }, new TypeToken<JsonResult<Boolean>>() {
        }.getType());
    }
}
