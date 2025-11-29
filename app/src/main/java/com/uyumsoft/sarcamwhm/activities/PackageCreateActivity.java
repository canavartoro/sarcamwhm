package com.uyumsoft.sarcamwhm.activities;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.common.UserParamUtility;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.NumberHelper;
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
import com.uyumsoft.sarcamwhm.models.PackageTypeModel;
import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.NameIdItem;
import com.uyumsoft.sarcamwhm.rest.SarcamLocation;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.TransportTypesInf;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PackageCreateActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    MainHelper mainHelper = new MainHelper();
    GsonBuilder gson = new GsonBuilder();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    BranchWhouseModel whouseModel;
    PackageTypeModel packageTypeModel;
    ReferralOrderDetail orderDetailModel;
    PackageDetailModel packageDetail = null;
    PackageDetailModel createdPackage;

    private ArrayList<PackageDetailModel> packageList = null;
    private PackageAdapter packageAdapter = null;
    private PackageDetailModel packageM = new PackageDetailModel();

//    private Spinner cmdRafkod;

    private ListView listView;
    private CheckBox checksil, checkPrint;
    private EditText editNote;
    private EditText editPackageType;
    private EditText editBarcode;
    private EditText editPackageNo;
    private Button btnSavePackage_package_create;
    private EditText editAgirlik;
    private EditText editBrutAgirlik;
    private EditText editNetAgirlik;
    private EditText editDara;

    private String PageCode = "FRM_PALETOLUSTUR";

    private Boolean _MusteriKontrol = false;
    private Boolean _KontrolluKoli = false;
    private Boolean _KontrolluPalet = false;
    private Boolean _SipariseBagla = false;
    private int _KontrolluSipDetId = 0;
    private int _KontrolluEntityId = 0;
    private String _KontrolluEntityName = "";
    private int _KontrolluItemId = 0;
    private String _KontrolluItemName = "";
    private int _LineNo = 0;
    private float _TotalLineGrossTotal = 0;
    private Boolean _KarmaPaketIzinVar = false;
    private ControlItem _ControlItemNew = null;
    private int Depo2Id = 0;
    private TextView textCaption;
    private SarcamLocation sarcamLocation = null;

    private EditText editRafKod;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedPackageType").toString().equals(""))) {
                packageTypeModel = gson.create().fromJson(data.getStringExtra("selectedPackageType").toString(), PackageTypeModel.class);
                if (packageTypeModel.PackageTypeId > 0) {
                    editPackageType.setText(packageTypeModel.PackageTypeCode);
                    if (_MusteriKontrol && _SipariseBagla) {
                        String koliTip = UserParamUtility.getInstance().get(PageCode, "AMBTIP_KOLI").getValue();
                        _KontrolluKoli = !koliTip.isEmpty() && koliTip.equals(packageTypeModel.PackageTypeCode.trim());
                        String paletTip = UserParamUtility.getInstance().get(PageCode, "AMBTIP_PALET").getValue();
                        _KontrolluPalet = !paletTip.isEmpty() && paletTip.equals(packageTypeModel.PackageTypeCode.trim());
                    }
                }
            }
        }
        if (requestCode == 2 && resultCode == 2) {
            _KontrolluSipDetId = 0;
            if (data != null && !(data.getStringExtra("selectedOrderD").toString().equals(""))) {
                orderDetailModel = gson.create().fromJson(data.getStringExtra("selectedOrderD").toString(), ReferralOrderDetail.class);
                PackageDetailModel packageD = gson.create().fromJson(data.getStringExtra("packageD"), PackageDetailModel.class);

                if (orderDetailModel.SourceDId > 0) {
                    _KontrolluSipDetId = orderDetailModel.getSourceDId();
                }
                if (_KontrolluSipDetId > 0) {
                    _KontrolluEntityId = packageD.EntityId;
                    _KontrolluEntityName = packageD.EntityName;
                    _KontrolluItemId = packageD.ItemId;
                    _KontrolluItemName = packageD.ItemName;
                }
                processing(packageDetail);
            }
        }
        if (requestCode == 6 && resultCode == 12) {
            if (data != null && !(data.getStringExtra("selectedLocation").toString().equals(""))) {
                sarcamLocation = gson.create().fromJson(data.getStringExtra("selectedLocation").toString(), SarcamLocation.class);
                if (sarcamLocation.getSarcam_location_id() > 0) {
                    editRafKod.setText(sarcamLocation.getLocation_code());
                }
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editBarcode.setText(barkod);
                    getList();
                    editBarcode.setText("");
                }
            }
        }
        if (requestCode == 1209) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editRafKod.setText(barkod);
                    GetSarcamLocations();
                }
            }
        }

        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_create);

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

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        listView = findViewById(R.id.list_package_create);

        textCaption = findViewById(R.id.textCaption_package_counting);
        btnSavePackage_package_create = findViewById(R.id.btnSavePackage_package_create);
        editPackageNo = (EditText) findViewById(R.id.editPackageNo);
        editAgirlik = (EditText) findViewById(R.id.editAgirlik);
        editBrutAgirlik = (EditText) findViewById(R.id.editBrutAgirlik);
        editNetAgirlik = (EditText) findViewById(R.id.editNetAgirlik);
        checksil = findViewById(R.id.checksil_package_counting);
        checkPrint = findViewById(R.id.checkprint);
        editPackageType = findViewById(R.id.editPackageType);
        editNote = findViewById(R.id.editNote);
        editDara = findViewById(R.id.editDara);
        editRafKod = findViewById(R.id.editRafKod);
//        cmdRafkod = findViewById(R.id.cmdRafkod);

        _KarmaPaketIzinVar = true;//UserParamUtility.getInstance().get(PageCode, "KARMA_PALET").ToBool(); // Frm_PaletOlustur //buna bakma simdilik
        _MusteriKontrol = UserParamUtility.getInstance().get(PageCode, "MUSTERI_KONTROL").ToBool(); // AllPages
        if (_MusteriKontrol) {
            _SipariseBagla = UserParamUtility.getInstance().get(PageCode, "SIPARISE_BAGLA").ToBool(); // Frm_PaletOlustur
        }

        findViewById(R.id.btnBarcodeItem).setOnClickListener(view -> {
            Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(PackageCreateActivity.this, true, false);
            PackageCreateActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
        });

        findViewById(R.id.btnClose_package_counting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closingCheck();
            }
        });

        listView.setOnItemLongClickListener((adapterView, view, i, l) -> {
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
                        packageAdapter = new PackageAdapter(PackageCreateActivity.this, packageList, false);
                        listView.setAdapter(packageAdapter);
                        editPackageNo.setText("");
                        editPackageNo.requestFocus();
                    }
                }
            }
            return false;
        });

        findViewById(R.id.btnBarcodeRaf).setOnClickListener(view -> {
            Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(PackageCreateActivity.this, true, false);
            PackageCreateActivity.this.startActivityForResult(launchIntent, 1209);
        });

        findViewById(R.id.btnSearch_package_type).setOnClickListener(view -> {
            Intent intent = new Intent(PackageCreateActivity.this, SelectPackageTypeActivity.class);
            startActivityForResult(intent, 6);
        });

        findViewById(R.id.btnSearch_rafkod).setOnClickListener(view -> {
            Intent intent = new Intent(PackageCreateActivity.this, SarcamLocationActivity.class);
            startActivityForResult(intent, 6);
        });

        btnSavePackage_package_create.setOnClickListener(view -> ScreenHelper.showAlert(PackageCreateActivity.this, "Belge kayıt edilsin mi?", "Dikkat", (index, item) -> savePackageCreateMethod()));

        findViewById(R.id.btnPrintBarcode).setOnClickListener(view -> {
            if (editPackageNo.getText() == null || editPackageNo.getText().length() == 0) {
                ScreenHelper.showShortToastMessage(PackageCreateActivity.this, "Yazdırılacak palet barkodunu okutun!");
                return;
            }
            ScreenHelper.showAlert(PackageCreateActivity.this, "Etiket yazdırılsın mı?", "Dikkat", (index, item) -> printBarcode());
        });

        findViewById(R.id.btnClearPage).setOnClickListener(view -> {
            packageList = new ArrayList<>();
            packageAdapter = new PackageAdapter(PackageCreateActivity.this, packageList, false);
            listView.setAdapter(packageAdapter);

//            cmdRafkod.setSelection(-1);

            editRafKod.setText("");
            editPackageNo.setText("");
            editAgirlik.setText("0");
            editBrutAgirlik.setText("0");
            editNetAgirlik.setText("0");
            editNote.setText("");

            btnSavePackage_package_create.setEnabled(true);
            editBarcode.setEnabled(true);
            editAgirlik.setEnabled(true);
            packageTypeModel = null;
            editPackageType.setText("");

            _TotalLineGrossTotal = 0;

            _KontrolluKoli = false;
            _KontrolluPalet = false;
        });

        packageList = new ArrayList<>();

        editBarcode = findViewById(R.id.editBarcode);
        editBarcode.setOnKeyListener((v, keyCode, event) -> {
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                getList();
                editBarcode.setText("");
                return true;
            }
            return false;
        });
        editRafKod.setOnKeyListener((v, keyCode, event) -> {
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                GetSarcamLocations();
                return true;
            }
            return false;
        });

        editAgirlik.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                float agirlikValue = NumberHelper.parseFloat(String.valueOf(editAgirlik.getText()));
                float brut = (_TotalLineGrossTotal + agirlikValue);
                editBrutAgirlik.setText(String.valueOf(brut));
            }
        });

        //GetSarcamLocations();
    }

    public void printBarcode() {//todo yazdirma
        getProgress(true).show();
        SelectParam param = new SelectParam();
        param.setToken(token);
        param.setFilter(editPackageNo.getText().toString());
        if (createdPackage != null)
            param.setInfoId(createdPackage.PackageMId);
        param.setAction("SendDirectReport2Method");
        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                final String err = e.getMessage();
                runOnUiThread(() -> {
                    ScreenHelper.showAlert(PackageCreateActivity.this, err, "Hata!");
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                if (progress != null) progress.dismiss();
                final JsonResult<String> result = (JsonResult<String>) jsonresult;
                runOnUiThread(() -> {
                    if (result.getStatus() == false) {
                        ScreenHelper.showAlert(PackageCreateActivity.this, result.getMessage(), "Yazdırma hatası!");
                    } else {
                        ScreenHelper.showShortToastMessage(PackageCreateActivity.this, "Yazdırma başarılı ...");
                    }
                });
            }
        }, String.class);

        /*List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.barcode = editPackageNo.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (result != null) {
                if (result.Success) {
                    runOnUiThread(() -> {
                        mainHelper.CallToastMessage(PackageCreateActivity.this, "İşlem tamamlandı.");
                    });
                } else {
                    final String errmsj = result.ErrorMessage;
                    runOnUiThread(() -> {
                        mainHelper.CallToastMessage(PackageCreateActivity.this, errmsj);
                    });
                }
            } else {
                runOnUiThread(() -> {
                    mainHelper.CallToastMessage(PackageCreateActivity.this, "Hata oluştu.");
                });
            }
            if (progress != null) progress.dismiss();
            mainHelper.hideKeyboard(PackageCreateActivity.this);
        }, mainHelper);
        progress.show();
        t.getList("PrintBarcode", piList, PackageDetailModel.class);
        */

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

    public void getList() {//todo getpackageinf

        getProgress(true).show();

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.barcode = editBarcode.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (progress != null) progress.dismiss();
            if (result != null) {
                if (result.Success) {
                    PackageDetailModel _PacKageD = result.Result.get(0);

                    if (!_KarmaPaketIzinVar && _ControlItemNew != null && !_ControlItemNew.IsPacKageDSame(_PacKageD)) {
                        runOnUiThread(() -> {
                            mainHelper.CallToastMessage(PackageCreateActivity.this, "Okunan Veri Liste ile Uyumlu Değil");
                        });
                        return;
                    }

                    if (!_KarmaPaketIzinVar && _PacKageD.HasDetail) {
                        runOnUiThread(() -> {
                            mainHelper.CallToastMessage(PackageCreateActivity.this, "Detay İşaretli Kayıt Seçilemez");
                        });
                        return;
                    }

                    if (_PacKageD.Revort) {
                        runOnUiThread(() -> {
                            mainHelper.CallToastMessage(PackageCreateActivity.this, "Çözüldü İşaretli Kayıt Seçilemez");
                        });
                        return;
                    }

                    // OĞUZHAN START
                    if (_MusteriKontrol && _SipariseBagla) {
                        if (_KontrolluKoli) {
                            if (packageList.size() == 0) {
                                _KontrolluSipDetId = 0;
                                _KontrolluEntityId = 0;
                                _KontrolluItemId = 0;
                                _KontrolluEntityName = "";
                                _KontrolluItemName = "";

                                packageDetail = _PacKageD;

                                Intent intent = new Intent(PackageCreateActivity.this, SelectOrderDetailActivity.class);
                                intent.putExtra("packageD", new Gson().toJson(_PacKageD));
                                startActivityForResult(intent, 2);
                                return;

                            } else {
                                if (_KontrolluEntityId > 0 && _PacKageD.EntityId > 0 && _KontrolluEntityId != _PacKageD.EntityId) {
                                    final String errmsj = "Bu koliye ancak " + _KontrolluEntityName + " müşterisinin malı konulabilir";
                                    runOnUiThread(() -> {
                                        mainHelper.CallToastMessage(PackageCreateActivity.this, errmsj);
                                    });
                                    return;
                                }
                                if (_KontrolluItemId > 0 && _PacKageD.ItemId > 0 && _KontrolluItemId != _PacKageD.ItemId) {
                                    final String errmsj = "Bu koliye ancak " + _KontrolluItemName + " stoğu konulabilir";
                                    runOnUiThread(() -> {
                                        mainHelper.CallToastMessage(PackageCreateActivity.this, errmsj);
                                    });
                                    return;
                                }
                            }
                        } else if (_KontrolluPalet) {
                            if (packageList.size() == 0 || _KontrolluEntityId == 0) {
                                _KontrolluSipDetId = 0;
                                _KontrolluEntityId = 0;
                                _KontrolluItemId = 0;
                                _KontrolluEntityName = "";
                                _KontrolluItemName = "";

                                if (_PacKageD.EntityId > 0) {
                                    _KontrolluEntityId = _PacKageD.EntityId;
                                    _KontrolluEntityName = _PacKageD.EntityName;
                                    _KontrolluItemId = _PacKageD.ItemId;
                                    _KontrolluItemName = _PacKageD.ItemName;
                                }
                            } else {
                                if (_KontrolluEntityId > 0 && _PacKageD.EntityId > 0 && _KontrolluEntityId != _PacKageD.EntityId) {
                                    final String errmsj = "Bu palete ancak " + _KontrolluEntityName + " müşterisinin malı konulabilir";
                                    runOnUiThread(() -> {
                                        mainHelper.CallToastMessage(PackageCreateActivity.this, errmsj);
                                    });
                                    return;
                                }
                            }
                        }
                    }
                    // OĞUZHAN END
                    processing(_PacKageD);

                } else {
                    packageAdapter = new PackageAdapter(PackageCreateActivity.this, new ArrayList<PackageDetailModel>(), false);
                    final String errmsj = result.ErrorMessage;
                    runOnUiThread(() -> {
                        mainHelper.CallAlertMessage(PackageCreateActivity.this, errmsj);
                    });
                    return;
                }
            } else {
                packageAdapter = new PackageAdapter(PackageCreateActivity.this, new ArrayList<PackageDetailModel>(), false);
                runOnUiThread(() -> {
                    mainHelper.CallAlertMessage(PackageCreateActivity.this, "Sonuca ulaşılamadı tekrar deneyiniz.");
                });
                return;
            }
            listView.setAdapter(packageAdapter);
            mainHelper.hideKeyboard(PackageCreateActivity.this);
        }, mainHelper);
        t.getList("GetPackageMInfo", piList, PackageDetailModel.class);
    }

    private void processing(PackageDetailModel _PacKageD) {
        if (!checksil.isChecked()) {//ITEM_M_TMP ve ITEM_D_TMP Ekleme
            boolean update = false;
            for (int loop = 0; loop < packageList.size(); loop++) {
                if (packageList.get(loop).getPackageMId() == _PacKageD.getPackageMId()) {
                    update = true;
                    break;
                }
            }
            if (!update) packageList.add(_PacKageD);
            else {
                runOnUiThread(() -> {
                    mainHelper.CallAlertMessage(PackageCreateActivity.this, "Bu ambalaj daha önce okutulmuştur!");
                });
                return;
            }

            textCaption.setText(packageList.size() + " adet");

            if (!_KarmaPaketIzinVar) {
                if (_ControlItemNew == null) {
                    PackageDetailModel V = _PacKageD;
                    _ControlItemNew = new ControlItem(V.ItemId,
                            V.ItemAttribute1Id,
                            V.ItemAttribute2Id,
                            V.ItemAttribute3Id,
                            V.QualityId,
                            V.LotId,
                            V.ColorId,
                            V.PackageTypeId,
                            V.FreePrmMId);
                }
            }

        } else {//ITEM_D_TMP QtyPRM update > Satırda Okutulan Barkodu silmek içindir.

            if (packageList != null && packageList.size() > 0) {
                int index = -1;
                for (int loop = 0; loop < packageList.size(); loop++) {
                    if (packageList.get(loop).PackageMId == _PacKageD.PackageMId) {
                        index = loop;
                        _LineNo--;
                        break;
                    }
                }
                if (index != -1) {
                    packageList.remove(index);
                }
            }
            if (packageList != null && packageList.size() == 0) _ControlItemNew = null;
        }

        packageAdapter = new PackageAdapter(PackageCreateActivity.this, packageList, false);
        listView.setAdapter(packageAdapter);
//                        editPackageNo.setText("");
//                        editPackageNo.requestFocus();
        editBarcode.requestFocus();

        float grossTotal = 0, NetTotal = 0, agirlikValue = 0;

        for (PackageDetailModel item : packageList) {
            grossTotal += item.GrossWeight;
            NetTotal += item.NetWeight;
        }

        agirlikValue = NumberHelper.parseFloat(editAgirlik.getText().toString());

        _TotalLineGrossTotal = grossTotal;
        float brut = grossTotal + agirlikValue;
        editBrutAgirlik.setText(String.valueOf(brut));
        editNetAgirlik.setText(String.valueOf(NetTotal));
    }

    public void savePackageCreateMethod() {//todo kayit islemi

        if (packageList == null || packageList.size() == 0) {

            /*new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    Log.d("UI thread", "I am the UI thread");
                    mainHelper.CallAlertMessage(PackageCreateActivity.this, "Ambalaj okutulmalıdır.");

                }
            });*/

            runOnUiThread(() -> {
                mainHelper.CallAlertMessage(PackageCreateActivity.this, "Ambalaj okutulmalıdır.");
            });
            return;
        }

        if (whouseModel == null) {
            runOnUiThread(() -> {
                mainHelper.CallAlertMessage(PackageCreateActivity.this, "Ana ekrandan depo seçin.");
            });
            return;
        }
        if (packageTypeModel == null) {
            runOnUiThread(() -> {
                mainHelper.CallAlertMessage(PackageCreateActivity.this, "Ambalaj tipi seçin.");
            });
            return;
        }

        btnSavePackage_package_create.setEnabled(false);
        Depo2Id = whouseModel.WhouseId;
        packageM.Note = String.valueOf(editNote.getText());

        if (_ControlItemNew != null) {
            if (!_KarmaPaketIzinVar) {
                packageM.ColorId = _ControlItemNew.ColorId;
                packageM.ItemAttribute1Id = _ControlItemNew.ItemAttribute1Id;
                packageM.ItemAttribute2Id = _ControlItemNew.ItemAttribute2Id;
                packageM.ItemAttribute3Id = _ControlItemNew.ItemAttribute3Id;
                packageM.LotId = _ControlItemNew.LotId;
                packageM.ItemId = _ControlItemNew.ItemId;
                packageM.PackageTypeId = _ControlItemNew.PackageTypeId;
                packageM.QualityId = _ControlItemNew.QualityId;
            }
        }

        float totalQty = 0;
        for (PackageDetailModel item : packageList) {
            totalQty += item.Qty;
        }

        if (editDara.getText() != null && editDara.getText().toString().length() > 0) {
            packageM.setTare(StringHelper.stringToFloat(editDara.getText().toString()));
        }

        if (!_KarmaPaketIzinVar) {
            packageM.Qty = totalQty;
            packageM.setGrossWeight(NumberHelper.parseFloat(String.valueOf(editAgirlik.getText())));
        }

        if (_MusteriKontrol && _SipariseBagla && _KontrolluSipDetId > 0) {
            Depo2Id = _KontrolluSipDetId == 0 ? _KontrolluEntityId * -1 : _KontrolluSipDetId; // Alan açmak yerine bu alanı kullanmayı yeğliyorum. Sunucu tarafında Depo2Id = DepotId eşitliği yeniden sağlanacak
            packageM.EntityId = _KontrolluEntityId;
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final PackageFilterModel filter = new PackageFilterModel();
        if (packageTypeModel != null) {
            filter.setPackageTypeId(packageTypeModel.getPackageTypeId());
            filter.setPackageTypeCode(packageTypeModel.getPackageTypeCode());
        }
        filter.PackageNo = editPackageNo.getText().toString();
        filter.ProcessType = PackageDetailModel.PALET_OLUSTUR;
        filter.WhouseId = whouseModel.WhouseId;
        filter.Whouse2Id = Depo2Id;
        filter.PackageM = packageM;
        filter.Note = editNote.getText().toString();
        filter.setDocDate(new Date());
        filter.setPrint(checkPrint.isChecked());
        filter.PackageDList = packageList;
        if(sarcamLocation != null)
        {
            filter.LocationId = sarcamLocation.getSarcam_location_id();
        }
//        if (cmdRafkod.getSelectedItem() != null && cmdRafkod.getSelectedItemPosition() > 1 && locationList != null) {
//            SarcamLocation lc = locationList.get(cmdRafkod.getSelectedItemPosition() - 1);
//            filter.LocationId = lc.getSarcam_location_id();
//        }
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<PackageDetailModel> t = new QueryHelper<PackageDetailModel>((OnCustomQueryEventListener<PackageDetailModel>) result -> {
            if (result != null) {
                if (result.Success) {
                    //mainHelper.CallAlertMessage(PackageCreateActivity.this, "Belge kaydedildi " + result.ErrorMessage);
                    //Intent intent = getIntent();
                    //finish();
                    //startActivity(intent);

                    //ekrani yenileme
                    //mainHelper.DeleteDialogHepler(PackageCreateActivity.this,"OK","Belge kaydedildi " + result.ErrorMessage, this::recreate);

                    btnSavePackage_package_create.setEnabled(false);
                    if (result.Result != null && result.Result.size() > 0) {
                        createdPackage = result.Result.get(0);
                        editPackageNo.setText(createdPackage.PackageNo);
                    }
                    editBarcode.setEnabled(false);
                    editAgirlik.setEnabled(false);
                    editNetAgirlik.setText("");
                    editBrutAgirlik.setText("");
                    editDara.setText("");
                    editNote.setText("");
                    editRafKod.setText("");
//                    cmdRafkod.setSelection(-1);
                    btnSavePackage_package_create.setEnabled(true);
                    mainHelper.CallAlertMessage(PackageCreateActivity.this, "Belge kaydedildi " + result.ErrorMessage);
                    packageList = new ArrayList<>();
                    packageAdapter = new PackageAdapter(PackageCreateActivity.this, new ArrayList<PackageDetailModel>(), false);
                    listView.setAdapter(packageAdapter);
                } else {
                    mainHelper.CallAlertMessage(PackageCreateActivity.this,"Kayıt hatası:" + result.ErrorMessage);
                    btnSavePackage_package_create.setEnabled(false);
                    editPackageNo.setText("");
                    editPackageNo.requestFocus();
                    btnSavePackage_package_create.setEnabled(true);
                }
            } else {
                runOnUiThread(() -> {
                    mainHelper.CallAlertMessage(PackageCreateActivity.this, "Ambalaj Bulunamamıştır.");
                });
                editPackageNo.requestFocus();
                editPackageNo.setText("");
            }

            if (progress != null) progress.dismiss();

        }, mainHelper);
        progress.show();
        t.getList("searchPackageMethod", piList, PackageDetailModel.class);
    }



    public class ControlItem {
        public int ItemId;
        public int ItemAttribute1Id;
        public int ItemAttribute2Id;
        public int ItemAttribute3Id;
        public int QualityId;
        public int LotId;
        public int ColorId;
        public int PackageTypeId;
        public int FreePrmMId;

        public ControlItem(int itemId, int itemAttribute1Id, int itemAttribute2Id, int itemAttribute3Id, int qualityId,
                           int lotId, int colorId, int packageTypeId, int freePrmMId) {
            this.ItemId = itemId;
            this.ItemAttribute1Id = itemAttribute1Id;
            this.ItemAttribute2Id = itemAttribute2Id;
            this.ItemAttribute3Id = itemAttribute3Id;
            this.QualityId = qualityId;
            this.LotId = lotId;
            this.ColorId = colorId;
            this.PackageTypeId = packageTypeId;
            this.FreePrmMId = freePrmMId;
        }

        public Boolean IsPacKageDSame(PackageDetailModel V) {
            return
                    this.ItemId == V.ItemId &&
                            this.ItemAttribute1Id == V.ItemAttribute1Id &&
                            this.ItemAttribute2Id == V.ItemAttribute2Id &&
                            this.ItemAttribute3Id == V.ItemAttribute3Id &&
                            this.QualityId == V.QualityId &&
                            this.LotId == V.LotId &&
                            this.ColorId == V.ColorId &&
                            this.FreePrmMId == V.FreePrmMId &&
                            this.PackageTypeId == V.PackageTypeId;

        }

    }

    private void GetSarcamLocations() {
        try {

            getProgress(true).show();

            SelectParam param = new SelectParam();
            param.setToken(token);
            param.setAction("GetSarcamLocationsMethod");
            if (editRafKod.getText() != null && editRafKod.getText().toString().length() > 0) {
                param.setFilter(editRafKod.getText().toString());
            }
            if (whouseModel != null)
                param.setDepotId(whouseModel.WhouseId);
            else
                param.setDepotId(token.getWhouseId());

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    getProgress(false).dismiss();
                    new Handler(Looper.getMainLooper()).post(() -> mainHelper.CallAlertMessage(PackageCreateActivity.this, e.getMessage()));
                }

                @Override
                public void onResponse(Object jsonresult) {
                    getProgress(false).dismiss();
                    if (jsonresult != null) {
                        final JsonResult<List<SarcamLocation>> result = (JsonResult<List<SarcamLocation>>) jsonresult;
                        runOnUiThread(() -> {
                            if (result.getStatus() && result.getValues() != null && result.getValues().size() > 0) {
                                sarcamLocation = result.getValues().get(0);
                                editRafKod.setText(sarcamLocation.getLocation_code());
                                /*locationList = result.getValues();
                                if (locationList != null && locationList.size() > 0) {
//                                    List<String> items1 = new ArrayList<>();
//                                    items1.add("Yok");
//                                    for (int loop = 0; loop < locationList.size(); loop++) {
//                                        items1.add(locationList.get(loop).getLocation_code());
//                                    }
//                                    ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(PackageCreateActivity.this, android.R.layout.simple_list_item_1, items1);
//                                    cmdRafkod.setAdapter(adapter1);
//                                    cmdRafkod.setFocusable(true);
//                                    cmdRafkod.setFocusableInTouchMode(true);
                                }*/
                            }
                        });
                    }
                }
            }, new TypeToken<JsonResult<List<SarcamLocation>>>() {
            }.getType());
        } catch (Exception exception) {
            exception.printStackTrace();
            mainHelper.CallAlertMessage(PackageCreateActivity.this, exception.getMessage());
        }
    }

    private boolean isclosed = false;

    private void closingCheck() {
        ScreenHelper.showAlert(PackageCreateActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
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