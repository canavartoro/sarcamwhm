package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import java.util.Calendar;

public class PurchaseOrderWaybill extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Context context = this;

    EditText editTextDoctra , editTextDate ,editTextDocNo , editTextSerialNumber , editTextSortNo;
    Button btnSearchDoctra , btnSearchDate ,btnSaveWaybill,btnSearchEntity;
    TextView textTempDInfo ,textCreateMPurchaseWaybillHeader  ,textDoctraDesc;
    TempDocumentMModel tempDocumentMModel;
    DoctraModel selectedDoctra;
    CoEntityModel selectedCoEntity;
    String Docdate;
    Bundle beforeBundle;
    String menuTitle;
    Integer terminalParamsId;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_purchase_order_waybill);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if(mainPreferences.getString("user", "") != null){
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""),UserModel.class);
        }
        if(!mainPreferences.getString("token", "").equals("")){
            token = new Gson().fromJson(mainPreferences.getString("token", ""),MobileToken.class);
        }
        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        beforeBundle = getIntent().getExtras();
        menuTitle = beforeBundle.getString("menuTitle");
        terminalParamsId = beforeBundle.getInt("terminalParamsId");

        //standart end
        editTextDoctra = findViewById(R.id.editTextDoctra);
        editTextDate = findViewById(R.id.editTextDate);
        editTextDocNo = findViewById(R.id.editTextDocNo);
        editTextSerialNumber = findViewById(R.id.editTextSerialNumber);
        editTextSortNo = findViewById(R.id.editTextSortNo);
        btnSearchDoctra = findViewById(R.id.btnSearchDoctra);
        btnSearchDate = findViewById(R.id.btnSearchDate);
        btnSaveWaybill = findViewById(R.id.btnSaveWaybill);
        textTempDInfo = findViewById(R.id.textTempDInfo);
        btnSearchEntity = findViewById(R.id.btnSearchEntity);
        textDoctraDesc = findViewById(R.id.textDoctraDesc);
        textCreateMPurchaseWaybillHeader = findViewById(R.id.textCreateMPurchaseWaybillHeader);

        textCreateMPurchaseWaybillHeader.setText(menuTitle);


        btnSearchDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Şimdiki zaman bilgilerini alıyoruz. güncel yıl, güncel ay, güncel gün.
                final Calendar calendar = Calendar.getInstance();
                int yil = calendar.get(Calendar.YEAR);
                int ay = calendar.get(Calendar.MONTH);
                int gun = calendar.get(Calendar.DAY_OF_MONTH);
                //date = calendar.get(Calendar.)

                DatePickerDialog dpd = new DatePickerDialog(context,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                                // değeri 1 artırarak gösteriyoruz.
                                month += 1;
                                // year, month ve dayOfMonth değerleri seçilen tarihin değerleridir.
                                // Edittextte bu değerleri gösteriyoruz.
                                editTextDate.setText(dayOfMonth + "." + month + "." + year);
                                Docdate=year+"-"+month+"-"+dayOfMonth;

                            }
                        }, yil, ay, gun);
                // datepicker açıldığında set edilecek değerleri buraya yazıyoruz.
                // şimdiki zamanı göstermesi için yukarda tanmladığımz değşkenleri kullanyoruz.

                // dialog penceresinin button bilgilerini ayarlıyoruz ve ekranda gösteriyoruz.
                dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Seç", dpd);
                dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
                dpd.show();

            }
        });

        btnSearchDoctra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(),SelectDoctra.class);
                startActivity(intent);

            }
        });


        editTextDocNo.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    String words[]=editTextDocNo.getText().toString().split("-");
                    if(words.length >0) {
                        if (words[0] != null) {
                            editTextSerialNumber.setText(words[0]);
                            editTextSortNo.setText("");
                        }
                    }
                    if(words.length >1)
                    {
                        if(words[1] != null)
                        {
                            editTextSortNo.setText(words[1]);
                        }
                    }
                    mainHelper.hideKeyboard(PurchaseOrderWaybill.this);
                    btnSaveWaybill.requestFocus();


                    return true;
                }
                return false;
            }
        });


        btnSaveWaybill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(PurchaseOrderWaybill.this,"Denem",Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 2 && resultCode == 2) {
            selectedDoctra = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);

            if (data != null && !(data.getStringExtra("selectedDoctra").toString().equals(""))) {
                DoctraModel model = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                editTextDoctra.setText(model.DOC_TRA_CODE);
                textDoctraDesc.setText(model.DOC_TRA_NAME);
                textDoctraDesc.setVisibility(View.VISIBLE);
            }
        }

    }

}

