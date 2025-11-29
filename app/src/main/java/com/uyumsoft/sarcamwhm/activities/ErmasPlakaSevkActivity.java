package com.uyumsoft.sarcamwhm.activities;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.PackageAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BaseIdModel;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.RecordModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class ErmasPlakaSevkActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    MainHelper mainHelper = new MainHelper();
    UserModel currentUser;
    MobileToken token;
    private LinearLayout descLayout;
    private List<String> barcodes = null;
    private CoEntityModel selectedCoEntity;
    private RecordModel selectedRecord;
    private EditText textEntityCode, editTextDate, editTextBarcode, editTextDocNo,
            editTextLicensePlate, editTextDriverName,
            editTextDescription, editTextDescription2;
    private TextView textEntityName;
    private CheckBox checkBoxSil;
    private ListView listView;
    private Date docdate;
    GsonBuilder gson = null;
    private CountDownTimer focusTimer = null;

    ProgressDialog progress;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 1 && resultCode == 1) {
            if (data != null && !(data.getStringExtra("selectedCoEntity").toString().equals(""))) {
                CoEntityModel model = (CoEntityModel) gson.create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                selectedCoEntity = (CoEntityModel) gson.create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                textEntityCode.setText(model.EntityCode);
                textEntityName.setText(model.EntityName);
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                addBarcode(barkod);
            }
        }
        if (requestCode == 120 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedRecord").toString().equals(""))) {
                selectedRecord = (RecordModel) gson.create().fromJson(data.getStringExtra("selectedRecord").toString(), RecordModel.class);
                editTextDocNo.setText(selectedRecord.getDocNo());
                Format format = new SimpleDateFormat("dd/MM/yyyy");
                editTextDate.setText(format.format(selectedRecord.getDocDate()));
                docdate = selectedRecord.getDocDate();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ermas_plaka_sevk);

        gson = new GsonBuilder();
        descLayout = findViewById(R.id.descLayout_ermas_plaka_sevk);

        editTextDriverName = findViewById(R.id.editTextDriverName_ermas_plaka_sevk);
        editTextLicensePlate = findViewById(R.id.editTextlicense_plate_ermas_plaka_sevk);
        editTextDocNo = findViewById(R.id.editDocNo_ermas_plaka_sevk);
        editTextDescription = findViewById(R.id.editTextDescription_ermas_plaka_sevk);
        editTextDescription2 = findViewById(R.id.editTextDescription2_ermas_plaka_sevk);
        textEntityCode = findViewById(R.id.editTextEntity_ermas_plaka_sevk);
        editTextDate = findViewById(R.id.editTextDate_ermas_plaka_sevk);
        textEntityName = findViewById(R.id.textEntityName_ermas_plaka_sevk);
        checkBoxSil = findViewById(R.id.checksil_ermas_plaka_sevk);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        findViewById(R.id.btnSearchDate_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                // Şimdiki zaman bilgilerini alıyoruz. güncel yıl, güncel ay, güncel gün.
                final Calendar calendar = Calendar.getInstance();
                int yil = calendar.get(Calendar.YEAR);
                int ay = calendar.get(Calendar.MONTH);
                int gun = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dpd = new DatePickerDialog(ErmasPlakaSevkActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                                // değeri 1 artırarak gösteriyoruz.
                                month += 1;
                                String Tempdate;
                                editTextDate.setText(dayOfMonth + "." + month + "." + year);
                                Tempdate = year + "-" + month + "-" + dayOfMonth;
                                try {
                                    docdate = new SimpleDateFormat("dd/MM/yyyy").parse(Tempdate);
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

        findViewById(R.id.btnSearchEntity_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectCoEntity.class);
                startActivityForResult(intent, 1);
            }
        });

        findViewById(R.id.btnSearchOrders_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (descLayout.getVisibility() == View.VISIBLE) {
                    descLayout.setVisibility(View.GONE);
                    findViewById(R.id.linearLayout2_ermas_plaka_sevk).setVisibility(View.GONE);
                } else {
                    descLayout.setVisibility(View.VISIBLE);
                    findViewById(R.id.linearLayout2_ermas_plaka_sevk).setVisibility(View.VISIBLE);
                }
            }
        });

        findViewById(R.id.btnPackageNo_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(ErmasPlakaSevkActivity.this, true, false);
                ErmasPlakaSevkActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });

        findViewById(R.id.btnDocNo_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (selectedCoEntity == null) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Cari seçilmedi!");
                    return;
                }

                Intent intList = new Intent(getApplicationContext(), RecordList.class);
                intList.putExtra("DocumentType", 31);
                intList.putExtra("IsConsignment", true);
                intList.putExtra("EntityId", selectedCoEntity.getEntityId());
                startActivityForResult(intList, 120);
            }
        });

        listView = findViewById(R.id.list_ermas_plaka_sevk);
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                removeBarcode(i);
                return false;
            }
        });
        barcodes = new ArrayList<>();
        ArrayAdapter<String> itemsAdapter =
                new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, barcodes);
        listView.setAdapter(itemsAdapter);

        editTextBarcode = findViewById(R.id.editPackageNo_ermas_plaka_sevk);
        editTextBarcode.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    addBarcode(editTextBarcode.getText().toString());
                    editTextBarcode.requestFocus();
                    return true;
                }
                return false;
            }
        });

        findViewById(R.id.btnSavePackage_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (selectedCoEntity == null) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Cari seçilmedi!");
                    return;
                }

                /*if (selectedRecord == null) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Belge seçilmedi!");
                    return;
                }*/

                if (docdate == null) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Tarih girilmedi!");
                    return;
                }

                if (!(editTextDriverName.getText() != null && editTextDriverName.getText().toString().length() > 0)) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Şöför Adı girilmedi!");
                    return;
                }
                if (!(editTextLicensePlate.getText() != null && editTextLicensePlate.getText().toString().length() > 0)) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Araç Plakası girilmedi!");
                    return;
                }
                if (!(barcodes != null && barcodes.size() > 0)) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Barkod okutulmalıdır!");
                    return;
                }
                ScreenHelper.showAlert(ErmasPlakaSevkActivity.this, "Belge kayıt edilsin mi?", "Dikkat", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        saveDocument();
                    }
                });
            }
        });

        findViewById(R.id.btnClose_ermas_plaka_sevk).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closingCheck();
            }
        });



        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        editTextBarcode.setFocusableInTouchMode(true);
        editTextBarcode.setFocusable(true);
        editTextBarcode.requestFocus();

        focusTimer = new CountDownTimer(500,3) {
            @Override
            public void onTick(long l) {

            }

            @Override
            public void onFinish() {
                try {
                    if (editTextBarcode != null) {
                        editTextBarcode.setFocusableInTouchMode(true);
                        editTextBarcode.setFocusable(true);
                        editTextBarcode.requestFocus();
                    }
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        };

//        editTextBarcode.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                editTextBarcode.requestFocus();
//                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(getApplicationContext().INPUT_METHOD_SERVICE);
//                inputMethodManager.showSoftInput(editTextBarcode, InputMethodManager.SHOW_IMPLICIT);
//            }
//        }, 1000);

//        editTextBarcode.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View v, boolean hasFocus) {
//                if(!hasFocus){
//                    editTextBarcode.requestFocus();
//                }
//            }
//        });

//        InputMethodManager imm = (InputMethodManager)getSystemService(this.INPUT_METHOD_SERVICE);
//        imm.toggleSoftInput(InputMethodManager.SHOW_FORCED,InputMethodManager.HIDE_IMPLICIT_ONLY);

    }

    private void addBarcode(String barcode) {

        if (focusTimer != null)focusTimer.cancel();

        if (barcodes == null) barcodes = new ArrayList<>();

        if (barcode != null && barcode.length() > 0) {
            boolean check = true;
            for (int loop = 0; loop < barcodes.size(); loop++) {
                if (barcodes.get(loop).equalsIgnoreCase(barcode)) {
                    check = false;
                    if (checkBoxSil.isChecked()) {
                        removeBarcode(loop);
                    }
                    break;
                }
            }

            if (checkBoxSil.isChecked() && check) {
                mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Barkod okutulmamış!");
                return;
            }

            if (check) {
                barcodes.add(0,barcode);
                ArrayAdapter<String> itemsAdapter =
                        new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, barcodes);
                listView.setAdapter(itemsAdapter);
            } else {
                if (checkBoxSil.isChecked() == false) {
                    mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, "Barkod daha önce okutulmuş!");
                }
            }
        }
        editTextBarcode.setText("");
        editTextBarcode.requestFocus();

        if (focusTimer != null)focusTimer.start();
        /*Handler handler = new Handler();
        Runnable r = new Runnable() {
            public void run() {
                editTextBarcode.requestFocus();
            }
        };
        handler.postDelayed(r, 100);*/

//        InputMethodManager imm = (InputMethodManager) getSystemService(getApplication().INPUT_METHOD_SERVICE);
//        imm.toggleSoftInput(InputMethodManager.SHOW_FORCED, InputMethodManager.HIDE_IMPLICIT_ONLY);
//        editTextBarcode.requestFocus();
//        imm.showSoftInput(editTextBarcode, InputMethodManager.SHOW_FORCED);
    }

    private void removeBarcode(int index) {
        barcodes.remove(index);
        ArrayAdapter<String> itemsAdapter =
                new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, barcodes);
        listView.setAdapter(itemsAdapter);
    }

    private void clearDocument() {
        editTextDescription.setText("");
        editTextDescription2.setText("");
        editTextDriverName.setText("");
        editTextLicensePlate.setText("");
        editTextDate.setText("");
        editTextDocNo.setText("");
        textEntityCode.setText("");
        textEntityName.setText("");
        selectedCoEntity = null;
        selectedRecord = null;
        barcodes = new ArrayList<>();
        ArrayAdapter<String> itemsAdapter =
                new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, barcodes);
        listView.setAdapter(itemsAdapter);
    }

    private void saveDocument() {
        Format format = new SimpleDateFormat("dd/MM/yyyy");
        int docId = 0;
        String docNo = "";
        String docDate = format.format(docdate);
        if (selectedRecord != null) {
            docNo = selectedRecord.getDocNo();
            docId = selectedRecord.getRecordModelId();
            docDate = format.format(selectedRecord.getDocDate());
        }

        final TempDocumentMModel tempDocumentMModel = new TempDocumentMModel(docId, 31, token.getUserId(),
                docDate, docNo, 0, 0,0, token.getBranchId(), "", "", 0, selectedCoEntity.EntityId,
                0, editTextDescription.getText().toString(), 0, editTextLicensePlate.getText().toString(),false);
        tempDocumentMModel.BRANCH_NAME = selectedCoEntity.EntityCode;
        if (editTextDescription.getText() != null) {
            tempDocumentMModel.DOC_TRA_CODE = editTextDescription.getText().toString();
        } else {
            tempDocumentMModel.DOC_TRA_CODE = "";
        }
        if (editTextDescription2.getText() != null) {
            tempDocumentMModel.DOC_TRA_NAME = editTextDescription2.getText().toString();
        } else {
            tempDocumentMModel.DOC_TRA_NAME = "";
        }

        tempDocumentMModel.DRIVERNAME = editTextDriverName.getText().toString();
        tempDocumentMModel.SERIAL_NUMBER = TextUtils.join(";", barcodes);

        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "ErmasPaletSevk";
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
                    pi = new PropertyInfo();
                    pi.setName("tempDocumentMJson");
                    pi.setValue(gson.create().toJson(tempDocumentMModel));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<BaseIdModel> tmpModel = new ServiceResultModel<BaseIdModel>();

                    tmpModel = (ServiceResultModel<BaseIdModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        serviceResult.Result = null;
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
                        mainHelper.CallToastMessage(ErmasPlakaSevkActivity.this, "İşlem tamamlandı.");
                        clearDocument();
                    } else {
                        mainHelper.CallAlertMessage(ErmasPlakaSevkActivity.this, result.ErrorMessage);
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

    private boolean isclosed = false;

    private void closingCheck() {
        ScreenHelper.showAlert(ErmasPlakaSevkActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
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