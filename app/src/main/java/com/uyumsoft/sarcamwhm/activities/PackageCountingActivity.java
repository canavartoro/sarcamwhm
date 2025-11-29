package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Bundle;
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
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.palletshipment.PalletShipmentActivity;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.adapters.PackageItemAdapter;
import com.uyumsoft.sarcamwhm.common.UserParamUtility;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.PackageFilterModel;
import com.uyumsoft.sarcamwhm.models.ReferralDetailInfo;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TerminalParameter;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.NameIdItem;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class PackageCountingActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    int package_cycle_count_m_id = 0;
    int package_cycle_count_barcode_limit = 0;
    int package_cycle_count_barcode_count = 0;
    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel whouseModel;
    BranchWhouseModel locationModel;
    TerminalParameter terminalParameter;

    private List<PackageDetailModel> packageList = null;
    private PackageItemAdapter packageAdapter = null;

    private ListView listView;
    private CheckBox checksil;
    private EditText editLocationCode, editWhouse;
    private EditText editDocNo;
    private EditText editDocDate;
    private EditText editPackageNo;
    private TextView editDescription;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedLocation").toString().equals(""))) {
                locationModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedLocation").toString(), BranchWhouseModel.class);
                if (locationModel.WhouseId > 0) {
                    editLocationCode.setText(locationModel.WhouseCode);
                }
            }
        }
        if (requestCode == 7 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                whouseModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                    token.setWhouseId(whouseModel.WhouseId);
                    editWhouse.setText(whouseModel.WhouseCode);
                }
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editPackageNo.setText(barkod);
//                    searchPackageMethod();
                    AddPackageCycleCount();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_counting);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        editWhouse = findViewById(R.id.textWhouseNamekaynak_package_counting);
        if (mainPreferences.getString("branchWhouse", "") != null) {
            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                token.setWhouseId(whouseModel.WhouseId);
                editWhouse.setText(whouseModel.WhouseCode);
            }
        }
        editWhouse.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {

                mainHelper.CallToastMessage(PackageCountingActivity.this, "Depoyu ana ekrandan seçin...", Toast.LENGTH_SHORT);
                return false;
            }
        });
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            String terminalprm = bundle.getString("terminalParameter");
            if (terminalprm != null && terminalprm.length() > 0) {
                terminalParameter = new Gson().fromJson(terminalprm, TerminalParameter.class);
            }
        }


        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        listView = findViewById(R.id.list_package_counting);
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                PackageDetailModel packageDetail = ((PackageItemAdapter) listView.getAdapter()).getItem(i);
                if (packageDetail != null) {
                    editPackageNo.setText(packageDetail.PackageNo);
                    checksil.setChecked(true);
                    AddPackageCycleCount();
//                    if (packageList != null && packageList.size() > 0) {
//                        int index = -1;
//                        for (int loop = 0; loop < packageList.size(); loop++) {
//                            if (packageList.get(loop).PackageNo.equalsIgnoreCase(packageDetail.PackageNo)) {
//                                index = loop;
//                                break;
//                            }
//                        }
//                        if (index != -1) {
//                            packageList.remove(index);
//                            packageAdapter = new PackageItemAdapter(PackageCountingActivity.this, packageList, false);
//                            listView.setAdapter(packageAdapter);
//                            editPackageNo.setText("");
//                            editPackageNo.requestFocus();
//                        }
//                    }
                }
                return false;
            }
        });
        checksil = findViewById(R.id.checksil_package_counting);
        editLocationCode = findViewById(R.id.editLocationCode_package_counting);

        editDocNo = findViewById(R.id.editDocNo_package_counting);
        editDescription = findViewById(R.id.editDescription_package_counting);
        editDocDate = findViewById(R.id.editDocDate_package_counting);
//        editDocDate.setOnTouchListener(touchListener);
        editPackageNo = findViewById(R.id.editPackageNo_package_counting);
        editPackageNo.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
//                    searchPackageMethod();
                    AddPackageCycleCount();
                    return true;
                }
                return false;
            }
        });

        findViewById(R.id.btnSearchPackageNo_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AddPackageCycleCount();
//                searchPackageMethod();
            }
        });
        findViewById(R.id.btnSearchLocation_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PackageCountingActivity.this, SelectWhouseLocationActivity.class);
                startActivityForResult(intent, 6);
            }
        });
        findViewById(R.id.btnSearchWhouseKaynak_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PackageCountingActivity.this, SelectBranchWhouse.class);
                startActivityForResult(intent, 7);
            }
        });

        findViewById(R.id.btnClose_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closingCheck();
            }
        });

        findViewById(R.id.btnSavePackage_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ScreenHelper.showAlert(PackageCountingActivity.this, "Belge kayıt edilsin mi?", "Dikkat", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
//                        savePackageCountingMethod();
                        SavePackageCycleCount();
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
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(PackageCountingActivity.this, true, false);
                PackageCountingActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        findViewById(R.id.btnDocNo_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createDocNumber();
            }
        });

        Calendar takvim = Calendar.getInstance();
        int yil = takvim.get(Calendar.YEAR);
        int ay = takvim.get(Calendar.MONTH);
        int gun = takvim.get(Calendar.DAY_OF_MONTH);
        editDocDate.setText(StringHelper.getDateString(gun, ay, yil));
        packageList = new ArrayList<>();

//        package_cycle_count_barcode_limit = UserParamUtility.getInstance().get("Frm_SayimPackage", "PALETSAYIM_OKUMA").ToInt();
//        ScreenHelper.showLongToastMessage(PackageCountingActivity.this, package_cycle_count_barcode_limit + " okuma sayisi");
//        if (UserParamUtility.getInstance().get("Frm_SayimPackage", "PALETSAYIM").ToBool() == false) {
//            ScreenHelper.showAlert(PackageCountingActivity.this, "Palet Sayım modulu kapalıdır. Sistem yöneticinizle görüşün!", "Upps!", new onPositiveListener() {
//                @Override
//                public void onPositiveButton(int index, String item) {
//                    finish();
//                }
//            }, new onPositiveListener() {
//                @Override
//                public void onPositiveButton(int index, String item) {
//                    finish();
//                }
//            });
//        } else {
//            GetPackageCycleCountM();
//        }

        if (terminalParameter == null) {
            ScreenHelper.showAlert(PackageCountingActivity.this, "Terminal parametresi tanımlı değil. Sistem yöneticinizle görüşün!", "Upps!", new onPositiveListener() {
                @Override
                public void onPositiveButton(int index, String item) {
                    finish();
                }
            }, new onPositiveListener() {
                @Override
                public void onPositiveButton(int index, String item) {
                    finish();
                }
            });
        } else {
            package_cycle_count_barcode_limit = terminalParameter.getBarcode_qty();
        }

        GetPackageCycleCountM();

//        if (!mainPreferences.getBoolean("packageinf", false)) {
//            mainHelper.CallToastMessage(PackageCountingActivity.this, "Listeden eleman silmek için uzun basın.");
//            mainPrefsEditor.putBoolean("packageinf", true);
//        }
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
                    filter.id = 5; // ambalaj sayim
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
                        showAlert("Hata:" + result.ErrorMessage + result.Result);
//                        mainHelper.CallAlertMessage(PackageCountingActivity.this, "Hata:" + result.ErrorMessage + result.Result);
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

    public void savePackageCountingMethod() {//todo kaydet
        if (packageList == null || packageList.size() == 0) {
            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Ambalaj okutulmalıdır.");
            return;
        }
        if (whouseModel == null) {
            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Depo seçilmelidir! Hedef ve kaynak depo seçilmelidir.");
            return;
        }
        if (editDocNo.getText() == null || editDocNo.getText().toString().equalsIgnoreCase("")) {
            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Belge No girilmedi! Belge no girin.");
            return;
        }
        if (editDocDate.getText() == null || editDocDate.getText().toString().equalsIgnoreCase("")) {
            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Belge tarih girilmedi! Belge tarih girin.");
            return;
        }

        Date docdate;
        try {
            docdate = new SimpleDateFormat("dd/MM/yyyy").parse(editDocDate.getText().toString());
        } catch (ParseException e) {              // Insert this block.
            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Belge tarih hatalı! Belge tarih formatını kontrol edin.");
            return;
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.ProcessType = PackageDetailModel.AMBALAJ_SAYIM;
        filter.DocDate = docdate;
        filter.DocNo = editDocNo.getText().toString();
        filter.WhouseId = whouseModel.WhouseId;
//        filter.PackageDList = packageList;
//        filter.Note = editDescription.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (result != null && result.Result != null) {
                if (result.Success) {
                    packageList = new ArrayList<>();
                    editPackageNo.setText("");
                    mainHelper.CallToastMessage(PackageCountingActivity.this, "İşlem tamamlandı");
                    finish();
                } else {
                    mainHelper.CallAlertMessage(PackageCountingActivity.this, result.ErrorMessage);
                }
            } else {
                mainHelper.CallAlertMessage(PackageCountingActivity.this, "Belge kaydedilemedi!");
                editPackageNo.requestFocus();
                editPackageNo.setText("");
            }

            if (progress != null) progress.dismiss();

        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    public void searchPackageMethod() {//todo barkod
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
                packageAdapter = new PackageItemAdapter(PackageCountingActivity.this, packageList, false);
                listView.setAdapter(packageAdapter);
            }
            return;
        }

        if (whouseModel == null) {
            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Depo ve Raf seçilmelidir! Ana ekrandan depo bu ekrandan Raf seçin.");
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
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (result != null) {
                if (result.Success) {
                    PackageDetailModel packageInf = result.Result.get(0);
                    packageInf.PackageNo = barcode;
                    if (locationModel != null) {
                        packageInf.LocationId = locationModel.WhouseId;
                    }
                    if (packageList.size() > 0) {

                        for (int loop = 0; loop < packageList.size(); loop++) {
                            if (packageList.get(loop).PackageDId == packageInf.PackageDId) {
                                if (progress != null) progress.dismiss();
                                mainHelper.CallAlertMessage(PackageCountingActivity.this, "Ambalaj daha önce okutulmuştur. " + barcode);
                                editPackageNo.setText("");
                                editPackageNo.requestFocus();
                                return;
                            }
                        }

                        packageInf.LineNo = 10 * (packageList.size() + 1);
                    } else {
                        packageInf.LineNo = 10;
                    }
                    packageList.add(packageInf);
                    editPackageNo.setText("");
                    editPackageNo.requestFocus();
                    packageAdapter = new PackageItemAdapter(PackageCountingActivity.this, packageList, false);
                    listView.setAdapter(packageAdapter);
                } else {
                    mainHelper.CallAlertMessage(PackageCountingActivity.this, result.ErrorMessage);
                    editPackageNo.setText("");
                    editPackageNo.requestFocus();
                }
            } else {
                mainHelper.CallAlertMessage(PackageCountingActivity.this, "Ambalaj Bulunamamıştır.");
                editPackageNo.requestFocus();
                editPackageNo.setText("");
            }

            if (progress != null) progress.dismiss();

        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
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

                    DatePickerDialog dpd = new DatePickerDialog(PackageCountingActivity.this, new DatePickerDialog.OnDateSetListener() {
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
        ScreenHelper.showAlert(PackageCountingActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
            @Override
            public void onPositiveButton(int index, String item) {
                isclosed = true;
                finish();
            }
        });
    }

    void showAlert(String msg) {
        showAlert("Uyarı", msg);
    }

    void showAlert(String title, String msg) {
        try {
            new AlertDialog.Builder(PackageCountingActivity.this)
                    .setTitle(title)
                    .setMessage(msg)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setCancelable(false)
                    .setPositiveButton("Tamam", (dialog, whichButton) -> {
                        editPackageNo.requestFocus();
                    })
                    .show();
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        closingCheck();
    }

    private void AddPackageCycleCount() {

        try {

            if (checksil.isChecked() == false
                    && packageList != null && package_cycle_count_barcode_limit > 0 && package_cycle_count_barcode_limit <= package_cycle_count_barcode_count) {
//                mainHelper.CallAlertMessage(PackageCountingActivity.this, "Bir belgede " + package_cycle_count_barcode_limit + " satır okutma yapabilirsiniz! Belgeyi kaydedin ve yeni belge açın.");
                showAlert("Bir belgede " + package_cycle_count_barcode_limit + " satır okutma yapabilirsiniz! Belgeyi kaydedin ve yeni belge açın.");
                return;
            }

            if (editPackageNo.getText() == null || editPackageNo.getText().toString().equalsIgnoreCase("")) {
                return;
            }

            String barcode = StringHelper.getBarcode(editPackageNo.getText().toString());
            if (StringHelper.isAlphabetic(barcode.charAt(0))) {
                if (barcode.length() != 10) {
//                    mainHelper.CallAlertMessage(PackageCountingActivity.this, "Hatalı barkod okutuldu!!");
                    showAlert("Hatalı barkod okutuldu!!");
                    return;
                }
            } else {
                if (barcode.length() != 9) {
//                    mainHelper.CallAlertMessage(PackageCountingActivity.this, "Hatalı barkod okutuldu!!!");
                    showAlert("Hatalı barkod okutuldu!!");
                    return;
                }
            }

            progress.show();

            SelectParam param = new SelectParam();
            param.setAction("AddPackageCycleCountMethod");
            param.setToken(token);
            param.setGetBaseInfo(checksil.isChecked());
            param.setSearchEntity(barcode);
            if (locationModel != null)
                param.setIsItemPicking(locationModel.WhouseId);
            param.setDepotId(whouseModel.WhouseId);
            param.setInfoId(package_cycle_count_m_id);

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
//                        mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + e.getMessage());
                        showAlert("Sunucu hatasi! " + e.getMessage());
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<List<PackageDetailModel>> result = (JsonResult<List<PackageDetailModel>>) jsonresult;
                    runOnUiThread(() -> {
                        if (result != null && result.getStatus()) {

                            packageList = result.getValues();
                            package_cycle_count_barcode_count = result.getRowCount();

//                            if (result.getRowCount() != null)
//                                package_cycle_count_m_id = result.getRowCount();

                            if (result.getValues() != null) {
                                packageAdapter = new PackageItemAdapter(PackageCountingActivity.this, packageList, false);
                                listView.setAdapter(packageAdapter);
                                editDescription.setText("Okunan: " + package_cycle_count_barcode_count + ",Barkod:" + packageList.size());
                                editPackageNo.requestFocus();
                                ScreenHelper.hideKeyboard(PackageCountingActivity.this);
                            }
                        } else {
                            runOnUiThread(() -> {
                                showAlert("Sunucu hatasi! " + result.getMessage());
//                                mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());
                            });
                        }
                    });
                }
            }, new TypeToken<JsonResult<List<PackageDetailModel>>>() {
            }.getType());
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        editPackageNo.setText("");
        editPackageNo.requestFocus();
        checksil.setChecked(false);

    }

    private void SavePackageCycleCount() {

        try {

            progress.show();

            SelectParam param = new SelectParam();
            param.setAction("ClosePackageCycleCountMethod");
            param.setToken(token);
            param.setInfoId(package_cycle_count_m_id);

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        showAlert("Sunucu hatasi! " + e.getMessage());
//                        mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + e.getMessage());
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<Boolean> result = (JsonResult<Boolean>) jsonresult;
                    if (result != null && result.getStatus()) {
                        finish();
                    } else {
                        runOnUiThread(() -> {
                            showAlert("Sunucu hatasi! " + result.getMessage());
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());
                        });
                    }
                }
            }, Boolean.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }

    }

    private void GetPackageCycleCountM() {

        try {

            SelectParam param = new SelectParam();
            param.setAction("GetPackageCycleCountMethod");
            param.setToken(token);
            param.setFilter(editDocNo.getText().toString());
            param.setDepotId(whouseModel.WhouseId);
            param.setInfoId(0);

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        showAlert("Sunucu hatasi! " + e.getMessage());
//                        mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + e.getMessage());
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    if (progress != null) progress.dismiss();
                    final JsonResult<List<PackageDetailModel>> result = (JsonResult<List<PackageDetailModel>>) jsonresult;
                    if (result != null && result.getStatus()) {

                        packageList = result.getValues();

                        if (result.getRowCount() != null)
                            package_cycle_count_m_id = result.getRowCount();

                        if (result.getValues() != null) {
                            runOnUiThread(() -> {

                                if (result.getMessage() != null) {
                                    String[] data = result.getMessage().split(";");
                                    if (data != null) {
                                        if (data.length > 0)
                                            editDocNo.setText(data[0]);
                                        if (data.length > 1)
                                            editDocDate.setText(data[1]);
                                    }
                                }
                                int adet = 0;
                                for (int loop = 0; loop < result.getValues().size(); loop++) {
                                    adet += result.getValues().get(loop).getAdet();
                                }

                                packageAdapter = new PackageItemAdapter(PackageCountingActivity.this, packageList, false);
                                listView.setAdapter(packageAdapter);
                                editDescription.setText("Okunan: " + adet + ",Ok:" + packageList.size());
                                editPackageNo.requestFocus();
                            });
                        }
                    } else {
                        runOnUiThread(() -> {
                            showAlert("Sunucu hatasi! " + result.getMessage());
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());
                        });
                    }
                }
            }, new TypeToken<JsonResult<List<PackageDetailModel>>>() {
            }.getType());
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        editPackageNo.requestFocus();

    }

}