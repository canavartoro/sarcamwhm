package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.Dialog;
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
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectRafActivity;
import com.uyumsoft.sarcamwhm.adapters.RafHareketDetayAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.RafHareketD;
import com.uyumsoft.sarcamwhm.models.RafHareketM;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.FindPrdWorderParam;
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

public class StokHareketiActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;

    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Bundle beforeBundle;
    Date Docdate;

    CheckBox chkSil;
    ListView lstDetails;

    EditText txtRafCikis, txtRafGiris, txtItemCode, txtMiktar, dtDocDate;

    BranchWhouseModel selectedWhouse, targetWhouse, _SelectedRaf1, _SelectedRaf2;
    KmkTransferDInfo _SelectedItem;
    List<RafHareketD> details = new ArrayList<>();

    boolean FirstLoad = true;
    int RafHareketMId;

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 7 && resultCode == 7) {
            if (data != null && !(data.getStringExtra("selectedRaf").toString().equals(""))) {
                _SelectedRaf1 = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedRaf").toString(), BranchWhouseModel.class);
                if (_SelectedRaf1 != null) {
                    txtRafCikis.setText(_SelectedRaf1.getWhouseCode());
                }
            }
        }

        if (requestCode == 8 && resultCode == 7) {
            if (data != null && !(data.getStringExtra("selectedRaf").toString().equals(""))) {
                _SelectedRaf2 = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedRaf").toString(), BranchWhouseModel.class);
                if (_SelectedRaf2 != null) {
                    txtRafGiris.setText(_SelectedRaf2.getWhouseCode());
                }
            }
        }

        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    txtItemCode.setText(barkod);
                    OnItemBarkod();
                }
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_hareketi);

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

        txtRafCikis = findViewById(R.id.txtRafCikis_stok_hareket_activity);
        txtRafGiris = findViewById(R.id.txtRafGiris_stok_hareket_activity);
        txtItemCode = findViewById(R.id.txtItemCode_stok_hareket_activity);
        txtMiktar = findViewById(R.id.txtMiktar_stok_hareket_activity);
        dtDocDate = findViewById(R.id.dtDocDate_stok_hareket_activity);
        chkSil = findViewById(R.id.chkSil_stok_hareket_activity);

        beforeBundle = getIntent().getExtras();
        if (beforeBundle != null) {
            targetWhouse = (BranchWhouseModel) gson.create().fromJson(beforeBundle.getString("selectedBranchWhouse").toString(), BranchWhouseModel.class);
            if (targetWhouse != null) {
                ((TextView) findViewById(R.id.lblDepo_stok_hareket_activity)).setText(String.format("%s,  %s", targetWhouse.WhouseCode, targetWhouse.WhouseName));
            }
        } else {
            targetWhouse = selectedWhouse;
            if (targetWhouse != null) {
                ((TextView) findViewById(R.id.lblDepo_stok_hareket_activity)).setText(String.format("%s,  %s", targetWhouse.WhouseCode, targetWhouse.WhouseName));
            }
        }

        lstDetails = findViewById(R.id.list_stok_hareket_activity);
        lstDetails.setClickable(true);
        lstDetails.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
//                BranchWhouseModel model = (BranchWhouseModel)lstDetails.getAdapter().getItem(position);
            }
        });
        lstDetails.setAdapter(new RafHareketDetayAdapter(StokHareketiActivity.this, details));

        findViewById(R.id.btnItemCode_stok_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(StokHareketiActivity.this, true, false);
                StokHareketiActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        findViewById(R.id.btnRafcikis_stok_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectRafActivity.class);
//                intent.putExtra("whouseId", token.getWhouseId());
                startActivityForResult(intent, 7);
            }
        });

        findViewById(R.id.btnRafGiris_stok_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectRafActivity.class);
//                intent.putExtra("whouseId", token.getWhouseId());
                startActivityForResult(intent, 8);
            }
        });

        txtItemCode.setOnKeyListener(new View.OnKeyListener() {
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

        findViewById(R.id.btnDocDate_stok_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar calendar = Calendar.getInstance();
                int yil = calendar.get(Calendar.YEAR);
                int ay = calendar.get(Calendar.MONTH);
                int gun = calendar.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog dpd = new DatePickerDialog(StokHareketiActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                                // değeri 1 artırarak gösteriyoruz.
                                month += 1;
                                dtDocDate.setText(dayOfMonth + "." + month + "." + year);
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
        dtDocDate.setText(gun + "." + ay + "." + yil);

        findViewById(R.id.btnClose_stok_hareket_activity).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        findViewById(R.id.btnKaydet_stok_hareket_activity).setOnClickListener(new View.OnClickListener() {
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

                                    txtRafCikis.setText("");
                                    txtRafGiris.setText("");
                                    txtItemCode.setText("");
                                    txtMiktar.setText("1");

                                    details = new ArrayList<>();
                                    lstDetails.setAdapter(new RafHareketDetayAdapter(StokHareketiActivity.this, details));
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

//        _LoadItem();
    }

    private void OnItemBarkod() {
        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetItemInfo");
        prm.setToken(token);
        prm.setDepotId(token.getWhouseId());
        prm.setFilter(txtItemCode.getText().toString());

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

                            if (_SelectedRaf1 == null && _SelectedRaf2 == null) {
                                showMessage("Raf seçin!");
                                return;
                            }

                            if (txtRafCikis.isEnabled() && txtRafGiris.isEnabled() && (_SelectedRaf1 == null || _SelectedRaf2 == null)) {
                                showMessage("Raf seçin!");
                                return;
                            }

                            double inmiktar = 1;
                            double miktar = 0;
                            try {
                                if (txtMiktar.getText() != null && txtMiktar.getText().toString().length() > 0) {
                                    miktar = inmiktar = Double.parseDouble(txtMiktar.getText().toString());
                                }
                                if (_SelectedItem.getQty() > 0)
                                    miktar = inmiktar * _SelectedItem.getQty();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                            RafHareketD detay = null;
                            int lstItem = -1;

                            for (int i = 0; i < details.size(); i++) {
                                RafHareketD detail = details.get(i);
                                if (detail.getLocationId() == _SelectedRaf1.WhouseId && detail.getItemId() == _SelectedItem.getItemId()) {
                                    lstItem = i;
                                    detay = detail;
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
                                    showMessage("Bu stok zaten bu listede yok!");
                                    return;
                                }
                                detay = new RafHareketD();
                                detay.setQtyPrm(miktar);
                                detay.setItemCode(_SelectedItem.getItemName());
                                detay.setItemId(_SelectedItem.getItemId());
                                detay.setUnitId(_SelectedItem.getUnitId());
                                detay.setLocationCode(_SelectedRaf1.getWhouseCode());
                                detay.setLocationId(_SelectedRaf1.getWhouseId());
                            }
                            if (lstItem == -1) {
                                details.add(0, detay);
                                lstDetails.setAdapter(new RafHareketDetayAdapter(StokHareketiActivity.this, details));

                            } else {
                                if (detay.getQtyPrm() == 0)
                                    details.remove(detay);
                                else
                                    _SetItemDetails(detay, lstItem);
                            }

                            if (FirstLoad) {
                                RafHareketParam prm = new RafHareketParam();
                                prm.setToken(token);
                                prm.setAction("InsertRafHareketFisiFirst");
                                prm.setWhouseId(token.getWhouseId());
                                prm.setRafHareketDetail(detay);
                                prm.setWhouse2Id(targetWhouse.WhouseId);
                                prm.setDocDate(Docdate);
                                prm.setItemId(_SelectedItem.getItemId());
                                prm.setUnitId(_SelectedItem.getUnitId());
                                prm.setQtyPrm(_SelectedItem.getQty());
//                                prm.setQtyPrm(details.get(lstItem).getQtyPrm());
                                if (_SelectedRaf1 != null)
                                    prm.setLocationId(_SelectedRaf1.getWhouseId());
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
                                                    FirstLoad = false;
                                                    RafHareketMId = result.getValues();
                                                    _SelectedItem = null;
                                                    txtItemCode.setText("");
                                                    txtItemCode.requestFocus();
                                                    txtMiktar.setText("1");
                                                } else {
                                                    showMessage(result.getMessage());
                                                }
                                            }
                                        });
                                    }
                                }, Integer.class);
                                FirstLoad = false;
                            } else {

                                RafHareketD rafHareket = details.get(lstItem);

                                RafHareketParam prm = new RafHareketParam();
                                prm.setToken(token);
                                prm.setWhouseId(token.getWhouseId());
                                prm.setWhouse2Id(targetWhouse.WhouseId);
                                prm.setRafHareketDetail(rafHareket);
                                prm.setRafHareketMId(RafHareketMId);
                                prm.setQtyPrm(detay.getQtyPrm());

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
                                                    txtItemCode.setText("");
                                                    txtItemCode.requestFocus();
                                                    txtMiktar.setText("1");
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

        txtMiktar.setText("1");
        txtMiktar.setEnabled(false);

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("RafHareketIlkYukleme");
        prm.setToken(token);
        prm.setDepotId(token.getWhouseId());
        prm.setFilter(txtItemCode.getText().toString());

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
                            dtDocDate.setText(StringHelper.convertTime(result.getValues().getDocDate()));
                            details = result.getValues().getRafHareketDetayList();
                            if (details == null) details = new ArrayList<>();
                            lstDetails.setAdapter(new RafHareketDetayAdapter(StokHareketiActivity.this, details));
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
        lstDetails.setAdapter(new RafHareketDetayAdapter(StokHareketiActivity.this, details));
    }
}