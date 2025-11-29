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
import android.util.Log;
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
import com.uyumsoft.sarcamwhm.adapters.ProductRemainAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.models.WstationModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.KmkTransferParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

public class ProductRemainActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    private Date belgeTarih = null;
    private WstationModel selectedWstation = null;
    private DoctraModel selectedDoctra = null;
    private BranchWhouseModel selectedWhouse = null;
    private ArrayList<KmkTransferDInfo> details = null;

    private TextView textCikanDepo = null;
    private EditText editBelgeTarih = null, editIstasyon = null, editIrsaliyeNo = null, editHareketkod = null, editCikanDepo = null, editAcik1 = null, editAcik2 = null, editBarkod = null, editMiktar = null;
    private ListView listView = null;
    private CheckBox checkGeri = null;
    Gson gson = null;
    GsonBuilder gsonBuilder = new GsonBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_remain);

        details = new ArrayList<>();

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = gson.fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = gson.fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        editBelgeTarih = findViewById(R.id.belge_tarihi_activity_product_remain);
        editIstasyon = findViewById(R.id.istasyon_activity_product_remain);
        editIrsaliyeNo = findViewById(R.id.irsaliye_no_activity_product_remain);
        editHareketkod = findViewById(R.id.hareket_activity_product_remain);
        editCikanDepo = findViewById(R.id.cikan_depo_activity_product_remain);
        editAcik1 = findViewById(R.id.aciklama1_activity_product_remain);
        editAcik2 = findViewById(R.id.aciklama2_activity_product_remain);
        editBarkod = findViewById(R.id.barkod_activity_product_remain);
        editMiktar = findViewById(R.id.miktar_activity_product_remain);
        editMiktar.setText("1");
        checkGeri = findViewById(R.id.chk_geriokut_activity_product_remain);
        textCikanDepo = findViewById(R.id.lbl_girendepo_activity_product_remain);
        listView = findViewById(R.id.list_activity_product_remain);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {


            }
        });
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                final KmkTransferDInfo transferDInfo = ((ProductRemainAdapter) listView.getAdapter()).getItem(i);
                if (transferDInfo != null) {
                    ScreenHelper.showAlert(ProductRemainActivity.this, "Seçilen satır silienecek onaylıyor musunuz?", "Dikkat", new onPositiveListener() {
                        @Override
                        public void onPositiveButton(int index, String item) {
                            details.remove(transferDInfo);
                            ProductRemainAdapter adapter1 = new ProductRemainAdapter(ProductRemainActivity.this, details);
                            listView.setAdapter(adapter1);
                        }
                    });

                }
                return false;
            }
        });

        editBelgeTarih.setText(new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date()));
        belgeTarih = new Date();

        findViewById(R.id.btnPackageNo).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(ProductRemainActivity.this, true, false);
                ProductRemainActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        editBarkod.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_UP) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    String str = editBarkod.getText().toString().trim();
                    editBarkod.setText("");
                    editBarkod.requestFocus();
                    if (str != null && str.length() > 0) {
                        processBarcode(str);
                    }
                    return true;
                }
                return false;
            }
        });


        findViewById(R.id.btn_vazgec_activity_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setResult(0);
                finish();
            }
        });

        findViewById(R.id.btn_kaydet_activity_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ScreenHelper.showAlert(ProductRemainActivity.this, "Belge kaydedilecek onaylıyor musunuz?", "Kaydet!", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        if (selectedDoctra == null) {
                            ScreenHelper.showAlert(ProductRemainActivity.this, "Hareket kodu seçilmelidir!", "Upps!");
                            return;
                        }

                        if (selectedWstation == null) {
                            ScreenHelper.showAlert(ProductRemainActivity.this, "İstasyon kodu seçilmelidir!", "Upps!");
                            return;
                        }

                        if (selectedWhouse == null) {
                            ScreenHelper.showAlert(ProductRemainActivity.this, "Depo kodu seçilmelidir!", "Upps!");
                            return;
                        }

                        if (StringHelper.isEmpty(editIrsaliyeNo.getText().toString())) {
                            ScreenHelper.showAlert(ProductRemainActivity.this, "Belge no zorunludur!", "Upps!");
                            return;
                        }

                        if (!(details != null && details.size() > 0)) {
                            ScreenHelper.showAlert(ProductRemainActivity.this, "Okutma yapılmalıdır! Okutma yapılmadı.", "Upps!");
                            return;
                        }

                        saveDocument();
                    }
                });
            }
        });

        findViewById(R.id.btn_cikan_depo_activity_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 5);
            }
        });

        findViewById(R.id.btn_hareket_activity_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectDoctra.class);
                intent.putExtra("IsDoctra2", true);
                startActivityForResult(intent, 2);
            }
        });

        findViewById(R.id.btn_istasyon_activity_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectWstationActivity.class);
                startActivityForResult(intent, 1);
            }
        });

        findViewById(R.id.btn_belge_tarihi_activity_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Şimdiki zaman bilgilerini alıyoruz. güncel yıl, güncel ay, güncel gün.
                final Calendar calendar = Calendar.getInstance();
                int yil = calendar.get(Calendar.YEAR);
                int ay = calendar.get(Calendar.MONTH);
                int gun = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dpd = new DatePickerDialog(ProductRemainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                                // değeri 1 artırarak gösteriyoruz.
                                month += 1;
                                editBelgeTarih.setText(dayOfMonth + "." + month + "." + year);
                                String tempdate = dayOfMonth + "-" + month + "-" + year;
                                try {
                                    belgeTarih = new SimpleDateFormat("dd-MM-yyyy").parse(tempdate);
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

        findViewById(R.id.btnDocNo_product_remain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selectedDoctra != null) {
                    createDocNumber();
                } else {
                    ScreenHelper.showAlert(ProductRemainActivity.this, "Lütfen önce hareket kodu seçin.", "Upps!");
                }
            }
        });
    }

    public void createDocNumber() {
        getProgress().show();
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
                    pi.setValue(gsonBuilder.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    filter.doc_date = editBelgeTarih.getText().toString();
                    filter.id = selectedDoctra.DOC_TRA_ID;
                    filter.filterId = 130027;//GNL/SourceApplication/KmkMalzemeTransferi = 130027,
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gsonBuilder.create().toJson(filter));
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
                    if (result.Success && result.Result.indexOf("|") != -1) {
                        StringTokenizer docnoparser = new StringTokenizer(result.Result, "|");
                        if (docnoparser.hasMoreTokens()) {
                            editIrsaliyeNo.setText(docnoparser.nextToken());
                            editIrsaliyeNo.setTag(docnoparser.nextToken());
//                            prepareSerialnumber();
                        }
                        //mainHelper.CallAlertMessage(TempDocumentMProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
                    } else {
                        mainHelper.CallAlertMessage(ProductRemainActivity.this, "Hata:" + result.ErrorMessage + result.Result);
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

    private void processBarcode(String barcode) {

        getProgress().show();

        SelectParam param = new SelectParam();
        param.setAction("GetBarcodeMethod");
        param.setToken(token);
        param.setSearchEntity(barcode);

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                final String message = e.getMessage();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        mainHelper.CallToastMessage(getApplicationContext(), message);
                    }
                });
            }

            @Override
            public void onResponse(Object jsonresult) {
                JsonResult<KmkTransferDInfo> result = (JsonResult<KmkTransferDInfo>) jsonresult;
                if (result.getStatus()) {
                    final KmkTransferDInfo dInfo = result.getValues();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null) progress.dismiss();
                            addBarcode(dInfo);
                        }
                    });
                } else {
                    final String message = result.getMessage();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null) progress.dismiss();
                            mainHelper.CallToastMessage(ProductRemainActivity.this, "Sunucu hatası " + message);
                        }
                    });
                }
            }
        }, KmkTransferDInfo.class);

    }

    private void addBarcode(KmkTransferDInfo dInfo) {

        if (dInfo == null) return;

        Double miktar = 0.0;
        try {
            if (!StringHelper.isEmpty(editMiktar.getText().toString())) {
                miktar = Double.parseDouble(editMiktar.getText().toString());
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        if (miktar < 1) miktar = 1.0;
        Boolean isStatu = false;
        for (int loop = 0; loop < details.size(); loop++) {
            KmkTransferDInfo f = details.get(loop);
            if (f.getItemId() == dInfo.getItemId() && f.getLotId() == dInfo.getLotId() && f.getQualityId() == dInfo.getQualityId() &&
                    f.getColorId() == dInfo.getColorId() && f.getItemAttribute1Id() == dInfo.getItemAttribute1Id() &&
                    f.getItemAttribute2Id() == dInfo.getItemAttribute2Id() && f.getItemAttribute3Id() == dInfo.getItemAttribute3Id() &&
                    f.getPackageTypeId() == dInfo.getPackageTypeId()) {
                if (checkGeri.isChecked()) {
                    f.setQty(f.getQty() - dInfo.getQty() * miktar);
                    if (f.getQty() < 0) f.setQty(0.0);
                } else {
                    f.setQty(f.getQty() + dInfo.getQty() * miktar);
                }
                isStatu = true;
                details.set(loop, f);
            }
        }
        if (!isStatu) {
            dInfo.setQty(miktar * dInfo.getQty());
            dInfo.setLineNo((details.size() + 1) * 10);
            details.add(dInfo);
        }
        ProductRemainAdapter adapter = new ProductRemainAdapter(ProductRemainActivity.this, details);
        listView.setAdapter(adapter);
    }

    private void saveDocument() {

        getProgress().show();

        KmkTransferParam param = new KmkTransferParam();
        param.setToken(token);
        param.setDocDate(belgeTarih);
        param.setDocNo(editIrsaliyeNo.getText().toString());
        param.setDocTraId(selectedDoctra.DOC_TRA_ID);
        param.setNote1(editAcik1.getText().toString());
        param.setNote2(editAcik2.getText().toString());
        param.setMaterialOutputWhouseId(selectedWstation.getMaterialOutputWhouseId());
        param.setWstationId(selectedWstation.getId());
        param.setOutputWhouseId(selectedWhouse.WhouseId);
        param.setDetails(details);

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                final String message = e.getMessage();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        mainHelper.CallAlertMessage(ProductRemainActivity.this, message);
                    }
                });
            }

            @Override
            public void onResponse(final Object jsonresult) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                        if (result.getStatus()) {
                            finish();
                        } else {
                            mainHelper.CallAlertMessage(ProductRemainActivity.this, result.getMessage());
                        }
                    }
                });
            }
        }, Integer.class);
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 1 && resultCode == 1) {
            if (data != null && !(data.getStringExtra("selectedWstation").toString().equals(""))) {
                selectedWstation = (WstationModel) gson.fromJson(data.getStringExtra("selectedWstation").toString(), WstationModel.class);
                editIstasyon.setText(selectedWstation.getWstationCode());
                textCikanDepo.setText(selectedWstation.getMaterialOutputWhouseCode());
            }
        }
        if (requestCode == 2 && resultCode == 2) {
            if (data != null && !(data.getStringExtra("selectedDoctra").toString().equals(""))) {
                selectedDoctra = (DoctraModel) gson.fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                editHareketkod.setText(selectedDoctra.DOC_TRA_CODE);
                if (!selectedDoctra.DOC_TRA_CODE.isEmpty())
                    createDocNumber();
            }
        }
        if (requestCode == 5 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                selectedWhouse = (BranchWhouseModel) gson.fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                editCikanDepo.setText(selectedWhouse.WhouseCode);
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
//                    editBarkod.setText(barkod);
                    processBarcode(barkod);
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}