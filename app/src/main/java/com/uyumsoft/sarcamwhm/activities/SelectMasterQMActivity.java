package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.MasterQMAdapter;
import com.uyumsoft.sarcamwhm.adapters.ReferralOrderAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.MasterQM;
import com.uyumsoft.sarcamwhm.rest.ReferralInfo;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.ksoap2.serialization.PropertyInfo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class SelectMasterQMActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<MasterQM> selectList;

    ListView listView;
    EditText editMasterQM, editDocDate1,editDocDate2;
    Date date1,date2;
    SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
    Boolean measurementOk = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_master_qmactivity);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            measurementOk = bundle.getBoolean("MeasurementOk");
        }

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        editDocDate1 = findViewById(R.id.editDocDate1);
        findViewById(R.id.btnDocDate1).setOnClickListener(view -> {
            final Calendar calendar = Calendar.getInstance();
            int yil = calendar.get(Calendar.YEAR);
            int ay = calendar.get(Calendar.MONTH);
            int gun = calendar.get(Calendar.DAY_OF_MONTH);


            DatePickerDialog dpd = new DatePickerDialog(SelectMasterQMActivity.this,
                    new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                            // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                            // değeri 1 artırarak gösteriyoruz.
                            month += 1;
                            editDocDate1.setText(dayOfMonth + "." + month + "." + year);
                            String tempdate = year + "-" + month + "-" + dayOfMonth;
                            try {
                                date1 = sdf1.parse(tempdate);
                            } catch (ParseException e) {              // Insert this block.
                                e.printStackTrace();
                            }

                        }
                    }, yil, ay, gun);

            dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Seç", dpd);
            dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
            dpd.show();
        });
        editDocDate2 = findViewById(R.id.editDocDate2);
        findViewById(R.id.btnDocDate2).setOnClickListener(view -> {
            final Calendar calendar = Calendar.getInstance();
            int yil = calendar.get(Calendar.YEAR);
            int ay = calendar.get(Calendar.MONTH);
            int gun = calendar.get(Calendar.DAY_OF_MONTH);


            DatePickerDialog dpd = new DatePickerDialog(SelectMasterQMActivity.this,
                    new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                            // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                            // değeri 1 artırarak gösteriyoruz.
                            month += 1;
                            editDocDate2.setText(dayOfMonth + "." + month + "." + year);
                            String tempdate = year + "-" + month + "-" + dayOfMonth;
                            try {
                                date2 = sdf1.parse(tempdate);
                            } catch (ParseException e) {              // Insert this block.
                                e.printStackTrace();
                            }

                        }
                    }, yil, ay, gun);

            dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Seç", dpd);
            dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
            dpd.show();
        });
        editMasterQM = findViewById(R.id.editMasterQM);
        editMasterQM.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on key press
                    chekDocument();
                    return true;
                }
                return false;
            }
        });
        listView = findViewById(R.id.listViewMasterQM);
        listView.setClickable(true);
        listView.setOnItemClickListener((arg0, arg1, position, arg3) -> {
            MasterQM model = selectList.get(position);
            Intent data = new Intent();
            data.putExtra("selectedMasterQM", new Gson().toJson(model));
            setResult(20, data);
            finish();
        });
        findViewById(R.id.btnMasterQM).setOnClickListener(view -> getList());

        editMasterQM.requestFocus();
        Calendar c1 = Calendar.getInstance();
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE, -4);  // number of days to add, can also use Calendar.DAY_OF_MONTH in place of Calendar.DATE
        date1 = c.getTime();
        editDocDate1.setText(sdf1.format(date1));
        date2 = c1.getTime();
        editDocDate2.setText(sdf1.format(date2));
    }

    public void chekDocument() {

        getProgress().show();

        try {

            SelectParam param = new SelectParam();
            param.setAction("QualityReControlGetMethod");
            param.setToken(token);
            param.setInfoId(3);
            param.setSearchEntity(editMasterQM.getText().toString());

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        mainHelper.CallToastMessage(SelectMasterQMActivity.this,"Sunucu hatasi! " + e.getMessage());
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
                                getList();
                            } else {
                                mainHelper.CallAlertMessage(SelectMasterQMActivity.this,result.getMessage());
                            }
                        });
                    } else {
                        mainHelper.CallToastMessage(SelectMasterQMActivity.this,"Sunucu hatasi! ");
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());

                    }
                }
            }, Integer.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void getList() {
        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetMasterQMMethod");
        prm.setFilter(editMasterQM.getText().toString());
        prm.setGetBaseInfo(measurementOk);
        prm.setSearchDate(date1);
        prm.setSearchEntity(new SimpleDateFormat("yyyy-MM-dd").format(date2));
        prm.setToken(token);

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                final String message = e.getMessage();
                runOnUiThread(() -> {
                    if (progress != null) progress.dismiss();
                    mainHelper.CallToastMessage(getApplicationContext(), message);
                });
            }

            @Override
            public void onResponse(final Object jsonresult) {
                runOnUiThread(() -> {
                    if (progress != null) progress.dismiss();
                    JsonResult<List<MasterQM>> result = (JsonResult<List<MasterQM>>) jsonresult;
                    if (result != null && result.getStatus()) {
                        selectList = result.getValues();
                        MasterQMAdapter adapter = new MasterQMAdapter(SelectMasterQMActivity.this, new ArrayList<>(selectList));
                        listView.setAdapter(adapter);
                    }
                });
            }
        }, new TypeToken<JsonResult<List<MasterQM>>>() {
        }.getType());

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
}