package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.dialogs.DialogOrders;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.adapters.PurchaseOrderDProcessAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PurchaseOrderDModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PurchaseOrderDetailProcess extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Integer[] orders = null;

    CoEntityModel selectedCoEntity;
    ArrayList<PurchaseOrderDModel> adapterItemList;
    List<PurchaseOrderDModel> OrderDetailList;
    ArrayList<PurchaseOrderDModel> OrderDetailFilterList;
    List<PurchaseOrderDModel> checkedPurchaseOrderDetailList;
    ListView listViewPurchaseOrderD;
    EditText editTextSearchItem, editTextEntity;
    CheckBox checkSelectAll;
    Button btnStart, btnSearchEntity, btnRefresh;
    TextView textEntityName, textEntityCode,purchaseOrderScreenInfo;
    PurchaseOrderDProcessAdapter orderMAdapter;
    String menuTitle;
    Bundle beforeBundle;
    Boolean IsConsignment,MoreThanOrderQty,issevk;
    TempDocumentMModel tempDocumentMModel;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_purchase_order_detail_process);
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
        IsConsignment= beforeBundle.getBoolean("IsConsignment" , false);
        menuTitle = beforeBundle.getString("header" , "");
        purchaseOrderScreenInfo = findViewById(R.id.purchaseOrderScreenInfo);
        MoreThanOrderQty= beforeBundle.getBoolean("MoreThanOrderQty",false);
        issevk= beforeBundle.getBoolean("issevk",false);


        if(!menuTitle.equals(""))  {
            purchaseOrderScreenInfo.setText(menuTitle);
        }

        listViewPurchaseOrderD = findViewById(R.id.listViewPurchaseOrderD);
        checkSelectAll = findViewById(R.id.checkSelectAll);
        textEntityCode = findViewById(R.id.textEntityCode);
        textEntityName = findViewById(R.id.textEntityName);
        editTextEntity = findViewById(R.id.editTextEntity);
        editTextSearchItem = findViewById(R.id.editTextSearchItem);

        ((Button)findViewById(R.id.btnSearchOrders_purchase_order)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (selectedCoEntity == null) {
                    ScreenHelper.showAlert(PurchaseOrderDetailProcess.this,"Cari kodu seçmediniz cari kodu seçin.","Upps!");
                    return;
                }

                Intent intent = new Intent(PurchaseOrderDetailProcess.this, OrdersActivity.class);
                intent.putExtra("selectedCoEntity",selectedCoEntity);
                intent.putExtra("IsConsignment",IsConsignment);
                startActivityForResult(intent,202);

                /*DialogOrders ordersDialog = new DialogOrders(PurchaseOrderDetailProcess.this);
                ordersDialog.setSelectedCoEntity(selectedCoEntity);
                ordersDialog.setToken(token);
                ordersDialog.setConsignment(IsConsignment);
                ordersDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface dialogInterface) {

                    }
                });
                ordersDialog.show();*/
            }
        });


        //editTepurchaseOrderScreenInfoxtSearchItem.setInputType(0);
        /*
        editTextSearchItem.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                editTextSearchItem.setInputType(InputType.TYPE_CLASS_TEXT);
                return true; // return is important...
            }
        });*/
        hideKeyboard(PurchaseOrderDetailProcess.this);
        btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkedPurchaseOrderDetailList = new ArrayList<PurchaseOrderDModel>();
                if (orderMAdapter != null && orderMAdapter.getCount() > 0) {
                    for (int i = 0; i < orderMAdapter.getCount(); i++) {
                        if (orderMAdapter.getItem(i).IsSelected) {
                            checkedPurchaseOrderDetailList.add(orderMAdapter.getItem(i));
                        }
                    }
                }

                if (checkedPurchaseOrderDetailList.size() > 0) {
                    InsertTempDocument();
                } else {
                    //mainHelper.CallToastMessage(getApplicationContext(), "Sipariş seçiniz.");
                    ScreenHelper.showAlert(PurchaseOrderDetailProcess.this,"Sipariş seçiniz. Sipariş seçilmedi.","Upps!");
//                    mainHelper.CallAlertMessage(getApplicationContext(), "Sipariş seçiniz. Sipariş seçilmedi.");

                }
            }
        });

        checkSelectAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (checkSelectAll.isChecked()) {
                    if (orderMAdapter != null && orderMAdapter.getCount() > 0) {
                        for (int i = 0; i < orderMAdapter.getCount(); i++) {
                            orderMAdapter.getItem(i).IsSelected = true;

                        }
                        listViewPurchaseOrderD.setAdapter(orderMAdapter);
                    }
                } else {
                    if (orderMAdapter != null && orderMAdapter.getCount() > 0) {
                        for (int i = 0; i < orderMAdapter.getCount(); i++) {
                            orderMAdapter.getItem(i).IsSelected = false;

                        }
                        listViewPurchaseOrderD.setAdapter(orderMAdapter);
                    }
                }

            }
        });
        editTextSearchItem.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    SearchItemMethod();
                    editTextSearchItem.requestFocus();
                    return true;
                }
                return false;
            }
        });


        btnSearchEntity = findViewById(R.id.btnSearchEntity);
        btnSearchEntity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectCoEntity.class);
                startActivityForResult(intent, 1);
            }
        });

        btnRefresh = findViewById(R.id.btnRefresh);
        btnRefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(selectedCoEntity != null && selectedCoEntity.EntityId >0)
                {
                    GetPurchaseOrderDetail();
                }
            }
        });

        editTextSearchItem.setEnabled(false);
    }

    public void SearchItemMethod() {
        OrderDetailFilterList = new ArrayList<PurchaseOrderDModel>();
        for (PurchaseOrderDModel item : OrderDetailList) {
            if (item.ITEM_CODE.startsWith(editTextSearchItem.getText().toString().toUpperCase()) || item.ITEM_NAME.startsWith(editTextSearchItem.getText().toString().toUpperCase())) {
                OrderDetailFilterList.add(item);
            }
        }
        if (OrderDetailFilterList != null) {
            orderMAdapter = new PurchaseOrderDProcessAdapter(PurchaseOrderDetailProcess.this, OrderDetailFilterList);
            listViewPurchaseOrderD.setAdapter(orderMAdapter);
        } else {
            orderMAdapter = new PurchaseOrderDProcessAdapter(PurchaseOrderDetailProcess.this, adapterItemList);
            listViewPurchaseOrderD.setAdapter(orderMAdapter);
        }
        hideKeyboard(PurchaseOrderDetailProcess.this);
        editTextSearchItem.requestFocus();
    }

    public void GetPurchaseOrderDetail() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.entity_id = selectedCoEntity.EntityId;
        filter.branch_id = token.getBranchId();
        if(IsConsignment)
        {
            filter.purchaseSales = 2;
        }
        else
        {
            filter.purchaseSales = 1;
        }
        if (orders != null && orders.length > 0) {
            filter.orderMasterNoList = new ArrayList<>();
            filter.orderMasterNoList.addAll(Arrays.asList(orders));
        }

        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PurchaseOrderDModel> t = new QueryHelper<PurchaseOrderDModel>(new OnCustomQueryEventListener<PurchaseOrderDModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<PurchaseOrderDModel>> result) {
                PurchaseOrderDProcessAdapter myAdapter;
                if (result != null){
                    if (result.Success){
                        OrderDetailList = result.Result;
                        myAdapter = new PurchaseOrderDProcessAdapter(PurchaseOrderDetailProcess.this, result.Result);
                        editTextSearchItem.setEnabled(true);

                    }else{
                        myAdapter = new PurchaseOrderDProcessAdapter(PurchaseOrderDetailProcess.this, new ArrayList<PurchaseOrderDModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                    orderMAdapter = myAdapter;
                }else{
                    myAdapter = new PurchaseOrderDProcessAdapter(PurchaseOrderDetailProcess.this, new ArrayList<PurchaseOrderDModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewPurchaseOrderD.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editTextSearchItem.requestFocus();
                mainHelper.hideKeyboard(PurchaseOrderDetailProcess.this);
            }
        },mainHelper);
        progress.show();
        t.getList("GetPurchaseOrderDList",piList,PurchaseOrderDModel.class);
    }

    public void InsertTempDocument(){
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "InsertTempDocumentMD";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    if(IsConsignment == true)
                    {
                        filter.purchaseSales = 2;
                    }
                    else
                    {
                        filter.purchaseSales = 1;
                    }
                    filter.entity_id=selectedCoEntity.EntityId;
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("orderListJson");
                    pi.setValue(gson.create().toJson(checkedPurchaseOrderDetailList));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<TempDocumentMModel> tmpModel = new ServiceResultModel<TempDocumentMModel>();

                    tmpModel = (ServiceResultModel<TempDocumentMModel>) gson.create().fromJson(result, tmpModel.getClass());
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
                    if (result.Success)
                    {
                        Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                        intent.putExtra("documentMId",result.Result.DOCUMENT_M_ID);
                        intent.putExtra("isAddNewDetail",false);
                        intent.putExtra("IsEndScreen",true);
                        intent.putExtra("header",menuTitle);
                        intent.putExtra("entityIdForOrder",selectedCoEntity.EntityId);
                        intent.putExtra("MoreThanOrderQty",MoreThanOrderQty);
                        intent.putExtra("IsConsignment",IsConsignment);

                         if(IsConsignment)
                         {
                             intent.putExtra("doctraType",2);

                         }
                         else
                         {
                             intent.putExtra("doctraType",1);

                         }
                        startActivityForResult(intent, 1);

                    }else {
                        mainHelper.CallAlertMessage(PurchaseOrderDetailProcess.this, result.ErrorMessage);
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

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    @Override
    public void onBackPressed() {
        //mainHelper.CallToastMessage(getApplicationContext(),"Back");
        finish();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1 && resultCode == 1) {
            if (data != null && !(data.getStringExtra("selectedCoEntity").toString().equals(""))) {
                CoEntityModel model = (CoEntityModel) gson.create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                selectedCoEntity = (CoEntityModel) gson.create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                textEntityCode.setText(model.EntityCode);
                textEntityName.setText(model.EntityName);
                editTextEntity.setVisibility(View.GONE);
                textEntityCode.setVisibility(View.VISIBLE);
                textEntityName.setVisibility(View.VISIBLE);
                menuTitle = selectedCoEntity.EntityCode+"-"+ selectedCoEntity.EntityName;
                purchaseOrderScreenInfo.setText(menuTitle);
                GetPurchaseOrderDetail();
            }
        }

        if (requestCode == 1 && resultCode == 99) {
            mainHelper.CallAlertMessage(PurchaseOrderDetailProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir");
            Intent intent = new Intent();
            intent.putExtra("isFinish", true);
            setResult(99, intent);
            finish();
        }

        if (requestCode == 202 && resultCode == 202) {
            if (data != null && data.getSerializableExtra("records") != null) {
                orders = (Integer[]) data.getSerializableExtra("records");
                if (orders != null) {
                    GetPurchaseOrderDetail();
                }
            }
        }

        super.onActivityResult(requestCode,resultCode,data);

    }


}