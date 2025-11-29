package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.OrdersAdapter;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.OrderM;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.PackageFilterModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class RevortPackageActivity extends AppCompatActivity {

    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel whouseModel;
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    private String[] depots = null;
    private EditText editPackageNo;
    private TextView textPackageNo;
    private EditText editWhouseCode;
    private TextView textWhouseName;
    private CheckBox checkBox;
    private ListView listView;
    private SwipeRefreshLayout swipeRefreshLayout;
    private Button btnRevortPackage;
    private boolean isclosed = false;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                whouseModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                if (whouseModel.WhouseId > 0) {

                    /*if (depots == null) {//ermas ozel kod kaldirildi
                        clearDepots();
                        mainHelper.CallAlertMessage(RevortPackageActivity.this, "Ambalaj çözme depoları tanımlı değil. Web servisten Ambalaj çözme depolarını tanımlayın");
                        return;
                    } else if (!Arrays.asList(depots).contains(whouseModel.WhouseCode)) {
                        clearDepots();
                        mainHelper.CallAlertMessage(RevortPackageActivity.this, "Seçilen depoda ambalaj çözme işlemi yapılamaz!");
                        return;
                    }*/
                    //toro depo secilince ambalajlari getir
                    editWhouseCode.setText(whouseModel.WhouseCode);
                    textWhouseName.setText(whouseModel.WhouseName);
//                    getPackages(); // okutarak cozme olacak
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

    private void clearDepots() {
        editWhouseCode.setText("");
        textWhouseName.setText("");
        whouseModel = null;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_revort_package);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        editWhouseCode = findViewById(R.id.editWhouseCode_revort_packager);
        textWhouseName = findViewById(R.id.textWhouseName_revort_package);
        textPackageNo = findViewById(R.id.textPackageNo_revort_package);
        editPackageNo = findViewById(R.id.editPackageNo_revort_package);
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
        findViewById(R.id.btnClose_revort_package).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closingCheck();
            }
        });

        checkBox = findViewById(R.id.checkBox_revort_package);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (listView.getAdapter() != null) {
                    List<PackageDetailModel> packageList = ((PackageAdapter) listView.getAdapter()).getItems();
                    for (int loop = 0; loop < packageList.size(); loop++) {
                        packageList.get(loop).Selected = b;
                    }
                    listView.setAdapter(new PackageAdapter(RevortPackageActivity.this, packageList, true));
                }
            }
        });
        btnRevortPackage = findViewById(R.id.btnRevortPackage_revort_package);
        findViewById(R.id.btnSearchPackageNo_revort_package).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                searchPackageMethod();
            }
        });

        findViewById(R.id.btnSearchWhouse_revort_package).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 6);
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
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(RevortPackageActivity.this, true, false);
                RevortPackageActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        findViewById(R.id.btnRevortPackage_revort_package).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ScreenHelper.showAlert(RevortPackageActivity.this, "Belge kayıt edilsin mi? Ambalaj çözme işlemi geri alınamaz.", "Dikkat", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        revortPackageMethod();
                    }
                });
            }
        });
        findViewById(R.id.btnClearPackageNo_revort_package).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textPackageNo.setText("");
                editPackageNo.setText("");
                editPackageNo.requestFocus();
                clearDepots();
                listView.setAdapter(new PackageAdapter(RevortPackageActivity.this, new ArrayList<PackageDetailModel>(), true));
            }
        });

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
                editWhouseCode.setText(whouseModel.WhouseCode);
                textWhouseName.setText(whouseModel.WhouseName);
            }
        }


        swipeRefreshLayout = findViewById(R.id.swiperefresh_package_revort);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                if (whouseModel != null) {
                    //toro depo secilince ambalajlari getir
                    editWhouseCode.setText(whouseModel.WhouseCode);
                    textWhouseName.setText(whouseModel.WhouseName);
                    //getPackages();
                }
            }
        });
        listView = findViewById(R.id.list_package_revort);
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                PackageDetailModel packageDetail = ((PackageAdapter) listView.getAdapter()).getItem(i);
                if (packageDetail != null) {
                    List<PackageDetailModel> packageList = ((PackageAdapter) listView.getAdapter()).getItems();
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
                            PackageAdapter packageAdapter = new PackageAdapter(RevortPackageActivity.this, packageList, false);
                            listView.setAdapter(packageAdapter);
                            editPackageNo.setText("");
                            editPackageNo.requestFocus();
                        }
                    }
                }
                return false;
            }
        });

//        getRevortDepots();

//        if (mainPreferences.getString("branchWhouse", "") != null) {
//            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
//            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
//                token.setWhouseId(whouseModel.WhouseId);
//                editWhouseCode.setText(whouseModel.WhouseCode);
//                textWhouseName.setText(whouseModel.WhouseName);
//            }
//        }
    }

    public void revortPackageMethod() {

        if (listView.getAdapter() == null) {
            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Liste boş.");
            return;
        }

        List<PackageDetailModel> packageList = ((PackageAdapter) listView.getAdapter()).getItems();
        if (!(packageList != null && packageList.size() > 0)) {
            btnRevortPackage.setEnabled(false);
            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Ambalaj okutulmalıdır.");
            return;
        }
        if (whouseModel == null) {
            btnRevortPackage.setEnabled(false);
            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Depo seçilmelidir! Ana ekrandan depo seçin.");
            return;
        }

        for (int loop = 0; loop < packageList.size(); loop++) {
            PackageDetailModel packageInf = packageList.get(loop);
            if (packageInf.Selected) {
                List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                PropertyInfo pi = new PropertyInfo();
                pi.setName("tokenJson");
                pi.setValue(gson.create().toJson(token));
                pi.setType(String.class);
                piList.add(pi);
                final PackageFilterModel filter = new PackageFilterModel();
                filter.ProcessType = PackageDetailModel.AMBALAJ_COZ;
                filter.PackageDId = packageInf.PackageDId;
                filter.PackageNo = packageInf.PackageNo;
                filter.WhouseId = whouseModel.WhouseId;
                pi = new PropertyInfo();
                pi.setName("filterJson");
                pi.setValue(gson.create().toJson(filter));
                pi.setType(String.class);
                piList.add(pi);
                QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
                    if (result != null && result.Result != null) {
                        if (!result.Success) {
                            mainHelper.CallAlertMessage(RevortPackageActivity.this, result.ErrorMessage);
                        }
                        else {
                            textPackageNo.setText("");
                            editPackageNo.setText("");
                            editPackageNo.requestFocus();
                            PackageAdapter myAdapter = new PackageAdapter(RevortPackageActivity.this, new ArrayList<>(), true);
                            listView.setAdapter(myAdapter);
                        }
                    }
                    if (progress != null) progress.dismiss();
                }, mainHelper);
                progress.show();
                t.getList("searchPackageMethod", piList, PackageDetailModel.class);
            }
        }
        mainHelper.CallToastMessage(RevortPackageActivity.this, "İşlem tamamlandıktan sonra listeyi aşağı çekerek güncelleyin");
    }

    public void searchPackageMethod() {

        if (editPackageNo.getText() == null || editPackageNo.getText().toString().equalsIgnoreCase("")) {
            btnRevortPackage.setEnabled(false);
            return;
        }
        if (whouseModel == null) {
            btnRevortPackage.setEnabled(false);
            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Depo seçilmelidir! Depo seçin.");
            return;
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.PackageNo = editPackageNo.getText().toString();
        filter.ProcessType = PackageDetailModel.AMBALAJ_BUL;
        filter.WhouseId = whouseModel.WhouseId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (progress != null) progress.dismiss();
            if (result != null) {
                if (result.Success) {
                    PackageDetailModel packageInf = result.Result.get(0);
                    btnRevortPackage.setEnabled(true);
                    List<PackageDetailModel> packageList = null;
                    if (listView.getAdapter() != null) {
                        packageList = ((PackageAdapter) listView.getAdapter()).getItems();
                    }
                    if (packageList == null) {
                        packageList = new ArrayList<>();
                    } else {
                        Boolean finded = false;
                        for (int loop = 0; loop < packageList.size(); loop++) {
                            if (packageList.get(loop).PackageNo.equalsIgnoreCase(packageInf.PackageNo)) {
                                packageList.get(loop).Selected = !packageList.get(loop).Selected;
                                finded = true;
                                break;
                            }
                        }
                        if (finded) {
                            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Ambalaj listede ekli!");
                            return;
                        }
                    }
                    packageInf.Selected = true;
                    packageList.add(packageInf);
                    PackageAdapter myAdapter = new PackageAdapter(RevortPackageActivity.this, packageList, true);
                    listView.setAdapter(myAdapter);
                } else {
                    mainHelper.CallAlertMessage(RevortPackageActivity.this, result.ErrorMessage);
                    btnRevortPackage.setEnabled(false);
                    textPackageNo.setText("");
                    editPackageNo.setText("");
                }
            } else {
                mainHelper.CallAlertMessage(RevortPackageActivity.this, "Ambalaj Bulunamamıştır.");
                editPackageNo.requestFocus();
                editPackageNo.setText("");
                btnRevortPackage.setEnabled(false);
            }

        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    public void getPackages() {

        if (whouseModel == null) {
            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Depo seçilmelidir!");
            return;
        }
        if (token == null) {
            mainHelper.CallAlertMessage(RevortPackageActivity.this, "Login bilgisi alınamadı! Yeniden login olunmalı.");
            return;
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.PackageNo = editPackageNo.getText().toString();
        filter.ProcessType = PackageDetailModel.AMBALAJLARI_AL;
        filter.WhouseId = whouseModel.WhouseId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>(new OnCustomQueryEventListener<PackageDetailModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<PackageDetailModel>> result) {
                PackageAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        textPackageNo.setText(String.format("Ambalaj sayısı:%d", result.Result.size()));
                        myAdapter = new PackageAdapter(RevortPackageActivity.this, result.Result, true);
                    } else {
                        myAdapter = new PackageAdapter(RevortPackageActivity.this, new ArrayList<PackageDetailModel>(), true);
                        ScreenHelper.showAlert(RevortPackageActivity.this, result.ErrorMessage, "Hata");
                    }
                } else {
                    myAdapter = new PackageAdapter(RevortPackageActivity.this, new ArrayList<PackageDetailModel>(), true);
                    ScreenHelper.showAlert(RevortPackageActivity.this, "Sonuca ulaşılamadı tekrar deneyiniz.", "Hata");
                }
                listView.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                if (swipeRefreshLayout.isRefreshing()) swipeRefreshLayout.setRefreshing(false);
            }
        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    public void getRevortDepots() {

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        filter.ProcessType = PackageDetailModel.COZ_DEPO;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>(new OnCustomQueryEventListener<PackageDetailModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<PackageDetailModel>> result) {
                PackageAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        depots = result.ErrorMessage.split(";");
                    } else {
                        myAdapter = new PackageAdapter(RevortPackageActivity.this, new ArrayList<PackageDetailModel>(), true);
                        ScreenHelper.showAlert(RevortPackageActivity.this, result.ErrorMessage, "Hata");
                    }
                } else {
                    myAdapter = new PackageAdapter(RevortPackageActivity.this, new ArrayList<PackageDetailModel>(), true);
                    ScreenHelper.showAlert(RevortPackageActivity.this, "Sonuca ulaşılamadı tekrar deneyiniz.", "Hata");
                }
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }

    private void closingCheck() {
        ScreenHelper.showAlert(RevortPackageActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
            @Override
            public void onPositiveButton(int index, String item) {
                isclosed = true;
                finish();
            }
        });
    }

    @Override
    public void onBackPressed() {
        closingCheck();
    }
}