package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectRafActivity;
import com.uyumsoft.sarcamwhm.adapters.RafHareketDetayAdapter;
import com.uyumsoft.sanicawhm.enums.InventoryStatus;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.DocTra;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.RafHareketD;
import com.uyumsoft.sarcamwhm.models.RafHareketM;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.RafHareketParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class RafHareketiActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Bundle beforeBundle;
    Date Docdate;

    CheckBox chkSil;
    ListView lstDetails;

    EditText txtHareketKod, txtRafCikis, txtRafGiris, txtStok, dcQty, dteDocDate;

    BranchWhouseModel selectedWhouse, targetWhouse;
    List<RafHareketD> details;

    private Boolean FirstLoad;
    private int RafHareketMId;
    private KmkTransferDInfo _SelectedItem;
    private BranchWhouseModel _SelectedRaf1;
    private BranchWhouseModel _SelectedRaf2;
    private DocTra _SelectedDocTra;
    private BranchWhouseModel _Depot;

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 7 && resultCode == 7) {
            if (data != null && !(data.getStringExtra("selectedRaf").toString().equals(""))) {
                BranchWhouseModel model = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedRaf").toString(), BranchWhouseModel.class);
                if (model != null) {
                    txtRafCikis.setText(model.getWhouseCode());
                    _SelectedRaf1 = model;
                }
            }
        }

        if (requestCode == 8 && resultCode == 7) {
            if (data != null && !(data.getStringExtra("selectedRaf").toString().equals(""))) {
                BranchWhouseModel model = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedRaf").toString(), BranchWhouseModel.class);
                if (model != null) {
                    txtRafGiris.setText(model.getWhouseCode());
                    _SelectedRaf2 = model;
                }
            }
        }

        if (requestCode == 2 && resultCode == 2) {
            if (data != null && !(data.getStringExtra("selectedDoctra").toString().equals(""))) {
                DoctraModel doctra = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                if (doctra != null) {
                    _SelectedDocTra = new DocTra();
                    _SelectedDocTra.setId(doctra.getDOC_TRA_ID());
                    _SelectedDocTra.setDocTraCode(doctra.DOC_TRA_CODE);
                    _SelectedDocTra.setStatus(doctra.INVENTORY_STATUS);
                    txtHareketKod.setText(doctra.DOC_TRA_CODE);
                    ((TextView) findViewById(R.id.txtHareketDesc_raf_hareket_activity)).setText(doctra.DOC_TRA_NAME);

                    if (_SelectedDocTra.getStatus() == InventoryStatus.Giris.getInventoryStatus() || _SelectedDocTra.getStatus() == InventoryStatus.Devir.getInventoryStatus()) {
                        txtRafGiris.setEnabled(true);
                        txtRafCikis.setEnabled(false);
                    } else if (_SelectedDocTra.getStatus() == InventoryStatus.Cikis.getInventoryStatus()) {
                        txtRafGiris.setEnabled(false);
                        txtRafCikis.setEnabled(true);
                    } else if (_SelectedDocTra.getStatus() == InventoryStatus.Transfer.getInventoryStatus()) {
                        txtRafGiris.setEnabled(true);
                        txtRafCikis.setEnabled(true);
                    }
                }
            }
        }

        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    txtStok.setText(barkod);
                    OnItemBarkod();
                }
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_raf_hareketi);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        if (!mainPreferences.getString("branchWhouse", "").equals("")) {
            selectedWhouse = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (selectedWhouse != null) {
                ((TextView) findViewById(R.id.lblTargetDepo_stok_hareket_activity)).setText(String.format("%s,  %s", selectedWhouse.WhouseCode, selectedWhouse.WhouseName));
            }
        }

        txtHareketKod = findViewById(R.id.txtHareketKod_raf_hareket_activity);
        txtRafCikis = findViewById(R.id.txtRaf);
        txtRafGiris = findViewById(R.id.txtRafGiris_raf_hareket_activity);

        txtStok = findViewById(R.id.txtStok_raf_hareket_activity);
        dcQty = findViewById(R.id.dcQty_raf_hareket_activity);
        dteDocDate = findViewById(R.id.dteDocDate_raf_hareket_activity);
        chkSil = findViewById(R.id.chkSil_raf_hareket_activity);

        beforeBundle = getIntent().getExtras();
        targetWhouse = (BranchWhouseModel) gson.create().fromJson(beforeBundle.getString("selectedBranchWhouse").toString(), BranchWhouseModel.class);
        if (targetWhouse != null) {
            ((TextView) findViewById(R.id.lblDepo_stok_hareket_activity)).setText(String.format("%s,  %s", targetWhouse.WhouseCode, targetWhouse.WhouseName));
        }

        lstDetails = findViewById(R.id.list_raf_hareket_activity);
        lstDetails.setClickable(true);
        lstDetails.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
//                BranchWhouseModel model = (BranchWhouseModel)lstDetails.getAdapter().getItem(position);
            }
        });
        lstDetails.setAdapter(new RafHareketDetayAdapter(RafHareketiActivity.this, details));

        findViewById(R.id.btnStok_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(RafHareketiActivity.this, true, false);
                RafHareketiActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        findViewById(R.id.btnHareketKod_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectDoctra.class);
                intent.putExtra("doctraType", 60);
                startActivityForResult(intent, 2);
            }
        });

        findViewById(R.id.btnRafCikis_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectRafActivity.class);
                startActivityForResult(intent, 7);
            }
        });

        findViewById(R.id.btnRafGiris_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectRafActivity.class);
                startActivityForResult(intent, 8);
            }
        });

        txtStok.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    //incele barkod okutma
                    OnItemBarkod();
                    return true;
                }
                return false;
            }
        });

        findViewById(R.id.btnDocDate_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar calendar = Calendar.getInstance();
                int yil = calendar.get(Calendar.YEAR);
                int ay = calendar.get(Calendar.MONTH);
                int gun = calendar.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog dpd = new DatePickerDialog(RafHareketiActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                                // değeri 1 artırarak gösteriyoruz.
                                month += 1;
                                dteDocDate.setText(dayOfMonth + "." + month + "." + year);
                                String tempdate = year + "-" + month + "-" + dayOfMonth;
                                try {
                                    Docdate = new SimpleDateFormat("dd/MM/yyyy").parse(tempdate);
                                } catch (ParseException e) {              // Insert this block.
                                    e.printStackTrace();
                                }

                            }
                        }, yil, ay, gun);

                dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Seç", dpd);
                dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
                dpd.show();
            }
        });

        Calendar calendar = Calendar.getInstance();
        int yil = calendar.get(Calendar.YEAR);
        int ay = calendar.get(Calendar.MONTH) + 1;
        int gun = calendar.get(Calendar.DAY_OF_MONTH);
        dteDocDate.setText(gun + "." + ay + "." + yil);

        findViewById(R.id.btnClose_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        findViewById(R.id.btnKaydet_raf_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (RafHareketMId == 0) {
                    showMessage("Raf Hareketi Bulunamadı...");
                    return;
                }

                getProgress().show();

                SelectParam prm = new SelectParam();
                prm.setAction("RafHareketKaydet");
                prm.setToken(token);
                prm.setInfoId(RafHareketMId);

                restClient.getInstance().execute(prm, new RestCallback() {
                    @Override
                    public void onFailure(Exception e) {
                        showMessage(e.getMessage());
                    }

                    @Override
                    public void onResponse(Object jsonresult) {
                        final JsonResult<Boolean> result = (JsonResult<Boolean>) jsonresult;
                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                            @Override
                            public void run() {
                                if (progress != null) progress.dismiss();
                                if (result.getStatus() && result.getValues() != null) {

                                    RafHareketMId = 0;
                                    FirstLoad = true;
                                    _SelectedItem = null;
                                    _SelectedRaf1 = null;
                                    _SelectedRaf2 = null;
                                    _SelectedDocTra = null;

                                    txtHareketKod.setText("");
                                    txtRafCikis.setText("");
                                    txtRafGiris.setText("");
                                    txtStok.setText("");
                                    dcQty.setText("1");
                                    details = new ArrayList<>();
                                    lstDetails.setAdapter(new RafHareketDetayAdapter(RafHareketiActivity.this, details));
                                    showMessage("Kayıt Yapıldı");
                                } else {
                                    showMessage(result.getMessage());
                                }
                            }
                        });
                    }
                }, Boolean.class);
            }
        });

        _LoadItem();
    }

    private void OnItemBarkod() {
        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetItemInfo");
        prm.setToken(token);
        prm.setDepotId(token.getWhouseId());
        prm.setFilter(txtStok.getText().toString());

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<KmkTransferDInfo> result = (JsonResult<KmkTransferDInfo>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (result.getStatus() && result.getValues() != null) {
                            _SelectedItem = result.getValues();

                            if (_SelectedDocTra == null) {
                                showMessage("Hareket kodu seçiniz");
                                return;
                            }
                            if (_SelectedItem == null) {
                                showMessage("Stok seçiniz");
                                return;
                            }
                            if (_SelectedRaf1 == null && _SelectedRaf2 == null) {
                                showMessage("Raf Giriniz.");
                                return;
                            }
                            if (txtRafCikis.isEnabled() && txtRafGiris.isEnabled() && (_SelectedRaf1 == null || _SelectedRaf2 == null)) {
                                showMessage("Raf Giriniz.");
                                //throw new Exception("Raf giriniz.");
                                return;
                            }

                            double inmiktar = 1;
                            double miktar = 0;
                            try {
                                miktar = inmiktar = Double.parseDouble(dcQty.getText().toString());
                                if (_SelectedItem.getQty() > 0)
                                    miktar = inmiktar * _SelectedItem.getQty();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }


                            int lstItem = -1;
                            RafHareketD detay = null;
                            String rafName = "";
                            String rafName2 = "";
                            int rafId = 0;
                            int raf2Id = 0;
                            if (_SelectedRaf1 != null) {
                                rafId = _SelectedRaf1.WhouseId;
                                rafName = _SelectedRaf1.WhouseCode;
                            }
                            if (_SelectedRaf2 != null) {
                                raf2Id = _SelectedRaf2.WhouseId;
                                rafName2 = _SelectedRaf2.WhouseCode;
                            }
                            if (rafId == 0) {
                                rafId = raf2Id;
                                rafName = rafName2;
                                raf2Id = 0;
                                rafName2 = "";
                            }

                            for (int i = 0; i < details.size(); i++) {

                                if (details.get(i).getLocationId() == rafId && details.get(i).getLocationId2() == raf2Id && details.get(i).getItemId() == _SelectedItem.getItemId()) {
                                    lstItem = i;
                                    detay = details.get(i);
                                    break;
                                }
                            }
                            if (detay != null) {
                                if (chkSil.isChecked()) {
                                    if (miktar > detay.getQtyPrm()) {
                                        showMessage("Varolandan daha fazla urun siliyorsunuz");
                                        return;
//                                        throw new Exception("Varolandan daha fazla urun siliyorsunuz");
                                    }
                                    detay.setQtyPrm(detay.getQtyPrm() - miktar);
                                } else {
                                    detay.setQtyPrm(detay.getQtyPrm() + miktar);
                                }
                            } else {
                                if (chkSil.isChecked()) {
                                    showMessage("Bu stok zaten bu sayimda yok");
                                    return;
//                                    throw new Exception("Bu stok zaten bu sayimda yok");
                                }
                                detay = new RafHareketD();
                                detay.setQtyPrm(miktar);
                                detay.setItemCode(_SelectedItem.getItemCode());
                                detay.setItemId(_SelectedItem.getItemId());
                                detay.setUnitId(_SelectedItem.getUnitId());

                                if (rafId != 0) {
                                    detay.setLocationCode(rafName);
                                    detay.setLocationId(rafId);
                                }
                                if (raf2Id != 0) {
                                    detay.setLocationId2(raf2Id);
                                }
                            }
                            if (lstItem == -1) {
                                details.add(0, detay);
                                lstDetails.setAdapter(new RafHareketDetayAdapter(RafHareketiActivity.this, details));
                            } else {
                                if (detay.getQtyPrm() == 0) {
                                    details.remove(lstItem);
                                    lstDetails.setAdapter(new RafHareketDetayAdapter(RafHareketiActivity.this, details));
                                } else
                                    _SetItemDetails(detay, lstItem);
                            }
                            if (FirstLoad) {

                                RafHareketParam prm = new RafHareketParam();
                                prm.setToken(token);
                                prm.setWhouseId(token.getWhouseId());
                                prm.setWhouse2Id(targetWhouse.WhouseId);
                                prm.setDocDate(Docdate);
                                prm.setItemId(_SelectedItem.getItemId());
                                prm.setUnitId(_SelectedItem.getUnitId());
                                prm.setQtyPrm(details.get(lstItem).getQtyPrm());
                                prm.setLocationId(rafId);
                                prm.setRafHareketMId(RafHareketMId);
                                if (_SelectedRaf1 != null && _SelectedRaf2 != null) {
                                    prm.setLocationId2(_SelectedRaf2.WhouseId);
                                }

                                restClient.getInstance().execute(prm, new RestCallback() {
                                    @Override
                                    public void onFailure(Exception e) {
                                        showMessage(e.getMessage());
                                    }

                                    @Override
                                    public void onResponse(Object jsonresult) {
                                        final JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                                            @Override
                                            public void run() {
                                                if (progress != null) progress.dismiss();
                                                if (result.getStatus() && result.getValues() != null) {
                                                    RafHareketMId = result.getValues();
                                                    FirstLoad = false;
                                                    RafHareketMId = result.getValues();
                                                    _SelectedItem = null;
                                                    txtStok.setText("");
                                                    txtStok.requestFocus();
                                                    dcQty.setText("1");
                                                } else {
                                                    showMessage(result.getMessage());
                                                }
                                            }
                                        });
                                    }
                                }, Integer.class);
                            } else {

                                RafHareketD rafHareket = details.get(lstItem);

                                RafHareketParam prm = new RafHareketParam();
                                prm.setToken(token);
                                prm.setWhouseId(token.getWhouseId());
                                prm.setRafHareketDetail(rafHareket);
                                prm.setRafHareketMId(RafHareketMId);

                                restClient.getInstance().execute(prm, new RestCallback() {
                                    @Override
                                    public void onFailure(Exception e) {
                                        showMessage(e.getMessage());
                                    }

                                    @Override
                                    public void onResponse(Object jsonresult) {
                                        final JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                                        new Handler(Looper.getMainLooper()).post(new Runnable() {
                                            @Override
                                            public void run() {
                                                if (progress != null) progress.dismiss();
                                                if (result.getStatus() && result.getValues() != null) {
                                                    RafHareketMId = result.getValues();
                                                    _SelectedItem = null;
                                                    txtStok.setText("");
                                                    txtStok.requestFocus();
                                                    dcQty.setText("1");
                                                } else {
                                                    showMessage(result.getMessage());
                                                }
                                            }
                                        });
                                    }
                                }, Integer.class);
                            }
                        } else {
                            showMessage(result.getMessage());
                        }
                    }
                });
            }
        }, KmkTransferDInfo.class);
    }

    private void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                mainHelper.CallToastMessage(getApplicationContext(), message);
            }
        });
    }

    public ProgressDialog getProgress() {
        if (progress == null) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    private void _LoadItem() {

        FirstLoad = true;

        dcQty.setText("1");
        dcQty.setEnabled(false);

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("RafHareketIlkYukleme");
        prm.setToken(token);
        prm.setDepotId(token.getWhouseId());

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<RafHareketM> result = (JsonResult<RafHareketM>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        if (result.getStatus() && result.getValues() != null) {
                            FirstLoad = false;
                            RafHareketMId = result.getValues().getId();
                            _SelectedDocTra = new DocTra();

                            txtHareketKod.setText(result.getValues().getDocTra().getDocTraCode());
                            dteDocDate.setText(StringHelper.convertTime(result.getValues().getDocDate()));

                            txtRafCikis.setEnabled(true);
                            txtRafGiris.setEnabled(true);
                            if (result.getValues().getDocTra().getStatus() == InventoryStatus.Giris.getInventoryStatus()) {
                                txtRafCikis.setEnabled(false);
                            }

                            if (result.getValues().getDocTra().getStatus() == InventoryStatus.Cikis.getInventoryStatus()) {
                                txtRafGiris.setEnabled(false);
                            }

                            txtHareketKod.setEnabled(false);

                            details = result.getValues().getRafHareketDetayList();
                            if (details == null) details = new ArrayList<>();
                            lstDetails.setAdapter(new RafHareketDetayAdapter(RafHareketiActivity.this, details));
                        } else {
                            showMessage(result.getMessage());
                        }
                    }
                });
            }
        }, RafHareketM.class);

    }

    private void _SetItemDetails(RafHareketD detay, int item) {
        details.get(item).setItemCode(detay.getItemCode());
        details.get(item).setQtyPrm(detay.getQtyPrm());
        lstDetails.setAdapter(new RafHareketDetayAdapter(RafHareketiActivity.this, details));
    }
}