package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.*;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.*;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.*;
import com.uyumsoft.sarcamwhm.interfaces.*;
import com.uyumsoft.sarcamwhm.models.*;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class PackageTransferActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel targetLocationModel;
    BranchWhouseModel targetwhouseModel;
    BranchWhouseModel whouseModel;
    private ArrayList<PackageDetailModel> packageList = null;
    private PackageAdapter packageAdapter = null;
    private ListView listView;

    private EditText editDocNo;

    private EditText editWhouseCodehedef;
    private EditText editLocationCode;
//    private TextView textWhouseNamehedef;

    private EditText editWhouseCodekaynak;
    private TextView textWhouseNamekaynak;

    private EditText editDocDate;
    private EditText editPackageNo;
    private CheckBox checksil, checkPrint;
    private TextView textCaption, textOkunan;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                targetwhouseModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                if (targetwhouseModel.WhouseId > 0) {
                    editWhouseCodehedef.setText(targetwhouseModel.WhouseCode);
//                    textWhouseNamehedef.setText(targetwhouseModel.WhouseName);
                }
            }
        }
        if (requestCode == 8 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                whouseModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                if (whouseModel.WhouseId > 0) {
                    editWhouseCodekaynak.setText(whouseModel.WhouseCode);
                    textWhouseNamekaynak.setText(whouseModel.WhouseName);
                }
            }
        }
        if (requestCode == 81 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedLocation").toString().equals(""))) {
                targetLocationModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedLocation").toString(), BranchWhouseModel.class);
                if (targetLocationModel.WhouseId > 0) {
                    editLocationCode.setText(targetLocationModel.WhouseCode);
                }
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editPackageNo.setText(barkod);
                    searchPackageMethod();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_transfer);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        if (mainPreferences.getString("branchWhouse", "") != null) {
            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                token.setWhouseId(whouseModel.WhouseId);
            }
        }
        textCaption = findViewById(R.id.textCaption_package_transfer);

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        listView = findViewById(R.id.list_package_transfer);
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                PackageDetailModel packageDetail = ((PackageAdapter) listView.getAdapter()).getItem(i);
                if (packageDetail != null) {
                    if (packageList != null && packageList.size() > 0) {
                        int index = -1;
                        for (int loop = 0; loop < packageList.size(); loop++) {
                            if (packageList.get(loop).PackageNo.equalsIgnoreCase(packageDetail.PackageNo)) {
                                index = loop;
                                break;
                            }
                        }
                        if (index != -1) {
                            packageList.remove(index);
                            packageAdapter = new PackageAdapter(PackageTransferActivity.this, packageList, false);
                            listView.setAdapter(packageAdapter);
                            editPackageNo.setText("");
                            editPackageNo.requestFocus();
                        }
                    }
                }
                return false;
            }
        });
        checksil = findViewById(R.id.checksil_package_transfer);
        checkPrint = findViewById(R.id.checkprint_package_transfer);

        editWhouseCodehedef = findViewById(R.id.editWhouseCodehedef_package_transfer);
        editLocationCode = findViewById(R.id.editlocationhedef_package_transfer);
//        textWhouseNamehedef = findViewById(R.id.textWhouseNamehedef_package_transfer);

        editWhouseCodekaynak = findViewById(R.id.editWhouseCodekaynak_package_transfer);
        textWhouseNamekaynak = findViewById(R.id.textWhouseNamekaynak_package_transfer);
        if (whouseModel != null) {
            editWhouseCodekaynak.setText(whouseModel.WhouseCode);
            textWhouseNamekaynak.setText(whouseModel.WhouseName);
        }

        textOkunan = findViewById(R.id.textokunan_package_transfer);
        editDocNo = findViewById(R.id.editDocNo_package_transfer);
        editDocDate = findViewById(R.id.editDocDate_package_transfer);
        editDocDate.setOnTouchListener(touchListener);
        editPackageNo = findViewById(R.id.editPackageNo_package_transfer);
        editPackageNo.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    searchPackageMethod();
                    return true;
                }
                return false;
            }
        });
        editWhouseCodehedef.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    if (!StringHelper.isEmpty(editWhouseCodehedef.getText().toString())) {
                        getList();
                        return true;
                    } else {
                        targetwhouseModel = null;
                        editWhouseCodehedef.setText("");
                        return false;
                    }
                }
                return false;
            }
        });

        findViewById(R.id.btnSearchPackageNo_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                searchPackageMethod();
            }
        });
        findViewById(R.id.btnSearchWhousehedef_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 6);
            }
        });
        findViewById(R.id.btnSearchWhousekaynak_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 8);
            }
        });

        findViewById(R.id.btnSearchLocationhedef_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (targetwhouseModel == null) {
                    ScreenHelper.showAlert(PackageTransferActivity.this, "Hedef depo seçilmedi!", "dikkat");
                    return;
                }

                Intent intent = new Intent(getApplicationContext(), SelectWhouseLocationActivity.class);
                intent.putExtra("WhouseId", targetwhouseModel.WhouseId);
                startActivityForResult(intent, 81);
            }
        });

        findViewById(R.id.btnClose_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closingCheck();
            }
        });

        findViewById(R.id.btnSavePackage_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ScreenHelper.showAlert(PackageTransferActivity.this, "Belge kayıt edilsin mi?", "Dikkat", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        transferPackageMethod();
                    }
                });
            }
        });
        findViewById(R.id.btnPackageNo).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*ScannedListener.setScannedListener(new IScannedListener() {
                    @Override
                    public void onScanned(Barcode barcode) {
                        if (barcode != null) {
                            editPackageNo.setText(barcode.rawValue);
                            searchPackageMethod();
                        }
                    }
                });*/
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(PackageTransferActivity.this, true, false);
                PackageTransferActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });
        findViewById(R.id.btnDocNo_package_transfer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*if ((editTextDate.getText() == null || editTextDate.getText().toString().equals(""))) {
                    mainHelper.CallToastMessage(getApplication(), "Belge Tarihi giriniz.");
                    return;
                }

                if (!(selectedDoctra != null && selectedDoctra.DOC_TRA_ID > 0)) {
                    mainHelper.CallToastMessage(getApplication(), "Hareket Türü Seçiniz.");
                    return;
                }*/

                createDocNumber();
            }
        });

        Calendar takvim = Calendar.getInstance();
        int yil = takvim.get(Calendar.YEAR);
        int ay = takvim.get(Calendar.MONTH);
        int gun = takvim.get(Calendar.DAY_OF_MONTH);
        editDocDate.setText(StringHelper.getDateString(gun, ay, yil));
        packageList = new ArrayList<>();

        if (!mainPreferences.getBoolean("packageinf", false)) {
            mainHelper.CallToastMessage(PackageTransferActivity.this, "Listeden eleman silmek için uzun basın.");
            mainPrefsEditor.putBoolean("packageinf", true);
        }
    }

    public void createDocNumber() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<String>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<String>>() {
            @Override
            protected ServiceResultModel<String> doInBackground(Void... params) {
                ServiceResultModel<String> serviceResult = new ServiceResultModel<String>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "GetDocNumber";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    filter.doc_date = editDocDate.getText().toString();
                    filter.filterId = 212;//GNL/SourceApplication/Stok = 210,Ambalaj = 212
                    filter.id = 3;//ambalaj transfer
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    serviceResult = (ServiceResultModel<String>) gson.create().fromJson(result, new ServiceResultModel<String>().getClass());

                    return serviceResult;
                    //editOrderMSearch.requestFocus();

                } catch (Exception ex) {
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<String> result) {
                try {
                    if (result.Success && result.Result != null) {
                        editDocNo.setText(result.Result);
                        //mainHelper.CallAlertMessage(TempDocumentMProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
                    } else {
                        mainHelper.CallAlertMessage(PackageTransferActivity.this, "Hata:" + result.ErrorMessage + result.Result);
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

    public void transferPackageMethod() {
        if (packageList == null || packageList.size() == 0) {
            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Ambalaj okutulmalıdır.");
            return;
        }
        if (whouseModel == null || targetwhouseModel == null) {
            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Depo seçilmelidir! Hedef ve kaynak depo seçilmelidir.");
            return;
        }
        if (editDocNo.getText() == null || editDocNo.getText().toString().equalsIgnoreCase("")) {
            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Belge No girilmedi! Belge no girin.");
            return;
        }
        if (editDocDate.getText() == null || editDocDate.getText().toString().equalsIgnoreCase("")) {
            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Belge tarih girilmedi! Belge tarih girin.");
            return;
        }
//        if (whouseModel.getWhouseId() == targetwhouseModel.getWhouseId()) {
//            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Farklı depo seçilmelidir! Hedef ve kaynak depo aynı olamaz.");
//            return;
//        }

        Date docdate;
        try {
            docdate = new SimpleDateFormat("dd/MM/yyyy").parse(editDocDate.getText().toString());
        } catch (ParseException e) {              // Insert this block.
            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Belge tarih hatalı! Belge tarih formatını kontrol edin.");
            return;
        }

        if (targetLocationModel != null) {
            for (PackageDetailModel pkg : packageList) {
                pkg.LocationId = targetLocationModel.WhouseId;
                pkg.EntityName = targetLocationModel.WhouseCode;
            }
        }

        List<PropertyInfo> piList = new ArrayList<>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.ProcessType = PackageDetailModel.AMBALAJ_TRANSFER;
        filter.DocDate = docdate;
        filter.DocNo = editDocNo.getText().toString();
        filter.WhouseId = whouseModel.WhouseId;
        filter.Whouse2Id = targetwhouseModel.WhouseId;
        filter.Print = checkPrint.isChecked();
        filter.PackageDList = packageList;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (result != null && result.Result != null) {
                if (result.Success) {
                    packageList = new ArrayList<>();
                    editPackageNo.setText("");
                    mainHelper.CallToastMessage(PackageTransferActivity.this, "İşlem tamamlandı");
                    finish();
                } else {
                    mainHelper.CallAlertMessage(PackageTransferActivity.this, result.ErrorMessage);
                }
            } else {
                mainHelper.CallAlertMessage(PackageTransferActivity.this, "Belge kaydedilemedi!");
                editPackageNo.requestFocus();
                editPackageNo.setText("");
            }

            if (progress != null) progress.dismiss();

        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    public void getBarcodeControl(PackageDetailModel packageInf) {//todo getpackageinf

        try {

            SelectParam param = new SelectParam();
            param.setAction("QualityReControlGetMethod");
            param.setToken(token);
            param.setInfoId(4);
            param.setSearchEntity(editPackageNo.getText().toString());

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        showMessage("Sunucu hatasi! " + e.getMessage());
//                        mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + e.getMessage());
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                    if (result != null) {
                        runOnUiThread(() -> {
                            if (result.getStatus()) {
                                packageList.add(packageInf);
                                textCaption.setText(packageList.size() + " barkod");
                                editPackageNo.setText("");
                                editPackageNo.requestFocus();
                                packageAdapter = new PackageAdapter(PackageTransferActivity.this, packageList, false);
                                listView.setAdapter(packageAdapter);
                            } else {
                                showMessage("Sunucu hatasi! " + result.getMessage());
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());
                            }
                        });
                    } else {
                        runOnUiThread(() -> {

                            showMessage("Sunucu hatasi! ");
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());
                        });
                    }
                }
            }, Integer.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        editPackageNo.setText("");
    }

    public void searchPackageMethod() {
        if (editPackageNo.getText() == null || editPackageNo.getText().toString().equalsIgnoreCase("")) {
            return;
        }

        if (checksil.isChecked() && packageList.size() > 0) {
            int index = -1;
            for (int loop = 0; loop < packageList.size(); loop++) {
                if (packageList.get(loop).PackageNo.equalsIgnoreCase(editPackageNo.getText().toString())) {
                    index = loop;
                    break;
                }
            }
            if (index != -1) {
                packageList.remove(index);
                editPackageNo.setText("");
                editPackageNo.requestFocus();
                packageAdapter = new PackageAdapter(PackageTransferActivity.this, packageList, false);
                listView.setAdapter(packageAdapter);
            }
            return;
        }

        if (whouseModel == null) {
            mainHelper.CallAlertMessage(PackageTransferActivity.this, "Depo seçilmelidir! Ana ekrandan depo seçin.");
            return;
        }

        String barcode = StringHelper.getBarcode(editPackageNo.getText().toString());

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.PackageNo = barcode;
        filter.ProcessType = PackageDetailModel.AMBALAJ_BUL;
        filter.WhouseId = whouseModel.WhouseId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>(new OnCustomQueryEventListener<PackageDetailModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<PackageDetailModel>> result) {
                if (result != null) {
                    if (result.Success) {
                        PackageDetailModel packageInf = result.Result.get(0);
                        packageInf.PackageNo = barcode;
                        if (packageList.size() > 0) {
                            for (int loop = 0; loop < packageList.size(); loop++) {
                                if (packageList.get(loop).PackageDId == packageInf.PackageDId) {
                                    if (progress != null) progress.dismiss();
                                    mainHelper.CallAlertMessage(PackageTransferActivity.this, "Ambalaj daha önce okutulmuştur. " + barcode);
                                    editPackageNo.setText("");
                                    editPackageNo.requestFocus();
                                    return;
                                }
                            }
                            packageInf.LineNo = 10 * (packageList.size() + 1);
                        } else {
                            packageInf.LineNo = 10;
                        }
                        getBarcodeControl(packageInf);
                    } else {
                        mainHelper.CallAlertMessage(PackageTransferActivity.this, result.ErrorMessage);
                        editPackageNo.setText("");
                        editPackageNo.requestFocus();
                    }
                } else {
                    mainHelper.CallAlertMessage(PackageTransferActivity.this, "Ambalaj Bulunamamıştır.");
                    editPackageNo.requestFocus();
                    editPackageNo.setText("");
                }

                if (progress != null) progress.dismiss();

            }
        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    private void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                mainHelper.CallAlertMessage(PackageTransferActivity.this, message);
            }
        });
    }

    private View.OnTouchListener touchListener = new View.OnTouchListener() {
        @Override
        public boolean onTouch(View v, MotionEvent event) {
            final int DRAWABLE_LEFT = 0;
            final int DRAWABLE_TOP = 1;
            final int DRAWABLE_RIGHT = 2;
            final int DRAWABLE_BOTTOM = 3;

            if (event.getAction() == MotionEvent.ACTION_UP && editDocDate.getCompoundDrawables() != null) {
                if (event.getX() >= editDocDate.getRight() - editDocDate.getLeft() - editDocDate.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width()) {

                    Calendar takvim = Calendar.getInstance();
                    int yil = takvim.get(Calendar.YEAR);
                    int ay = takvim.get(Calendar.MONTH);
                    int gun = takvim.get(Calendar.DAY_OF_MONTH);

                    DatePickerDialog dpd = new DatePickerDialog(PackageTransferActivity.this, new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                            editDocDate.setText(StringHelper.getDateString(dayOfMonth, month, year));
                        }
                    }, yil, ay, gun);

                    dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Tamam", dpd);
                    dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
                    dpd.setTitle("Tarih seçin");
                    dpd.show();

                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
    };

    private boolean isclosed = false;

    private void closingCheck() {
        ScreenHelper.showAlert(PackageTransferActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
            @Override
            public void onPositiveButton(int index, String item) {
                isclosed = true;
                finish();
            }
        });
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
        ListFilterModel filter = new ListFilterModel(editWhouseCodehedef.getText().toString());
        pi = new PropertyInfo();
        filter.branch_id = token.getBranchId();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<BranchWhouseModel> queryHelper = new QueryHelper<BranchWhouseModel>(new OnCustomQueryEventListener<BranchWhouseModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<BranchWhouseModel>> result) {
                if (result != null) {
                    if (result.Success) {
                        targetwhouseModel = result.Result.get(0);
                        if (targetwhouseModel.WhouseId > 0) {
                            editWhouseCodehedef.setText(targetwhouseModel.WhouseCode);
//                            textWhouseNamehedef.setText(targetwhouseModel.WhouseName);
                        }
                    } else {
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
                mainHelper.hideKeyboard(PackageTransferActivity.this);
            }
        }, mainHelper);
        progress.show();
        queryHelper.getList("GetBranchWhouseList", piList, BranchWhouseModel.class);
    }

    @Override
    public void onBackPressed() {
        closingCheck();
    }
}