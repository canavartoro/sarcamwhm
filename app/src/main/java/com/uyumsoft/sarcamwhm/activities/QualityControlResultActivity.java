

package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.MasterQMAdapter;
import com.uyumsoft.sarcamwhm.adapters.QualityPointAdapter;
import com.uyumsoft.sarcamwhm.helper.LayoutAsTabPage;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.AppdUser;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.MasterQD;
import com.uyumsoft.sarcamwhm.rest.MasterQM;
import com.uyumsoft.sarcamwhm.rest.PointDetail;
import com.uyumsoft.sarcamwhm.rest.ReferralInfo;
import com.uyumsoft.sarcamwhm.rest.SaveLqcMasterParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.List;

public class QualityControlResultActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    MainHelper mainHelper = new MainHelper();
    MasterQM masterQM = null;
    UserModel currentUser;
    MobileToken token;

    EditText editDocNo, editDocDate, editNote;

    TextView txtIsEmriNo, txtAmbalajNo, txtItemCode, txtItemName, txtControlQty, txtUnitCode, txtUser;

    ListView listDetaylar;
    LinearLayout linearuygunluk, linearOlcum;

    List<AppdUser> userList;
    List<MasterQD> controlPoints;
    int selectedIndex = -1;
    int resultType = -1;
    MasterQD controlPoint;

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == 20 && requestCode == 20) {
            if (data != null && !(data.getStringExtra("selectedMasterQM").equals(""))) {
                masterQM = (MasterQM) getGson().fromJson(data.getStringExtra("selectedMasterQM"), MasterQM.class);
                if (masterQM != null) {
                    editDocNo.setText(masterQM.getLqc_no());
                    editDocDate.setText(masterQM.getLqc_date());

                    txtIsEmriNo.setText(masterQM.getDoc_no());
                    txtAmbalajNo.setText(masterQM.getPackage_no());

                    txtItemCode.setText(masterQM.getItem_code());
                    txtItemName.setText(masterQM.getItem_name());

                    txtControlQty.setText(StringHelper.numberFormat(masterQM.getControl_qty()));
                    txtUnitCode.setText(masterQM.getUnit_code());

                    txtUser.setText(masterQM.getUs_name() + " " + masterQM.getUs_surname());
                    getPointDetail();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quality_control_result);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        editDocNo = findViewById(R.id.editDocNo_result);
        editDocDate = findViewById(R.id.editDocDate_result);
        editNote = findViewById(R.id.editNote_result);

        txtItemCode = findViewById(R.id.txtItemCode_result);
        txtItemName = findViewById(R.id.txtItemName_result);
        txtControlQty = findViewById(R.id.txtControlQty_result);
        txtUnitCode = findViewById(R.id.txtUnitCode_result);
        txtIsEmriNo = findViewById(R.id.txtIsEmriNo_result);
        txtAmbalajNo = findViewById(R.id.txtAmbalajNo_result);
        txtUser = findViewById(R.id.txtUser_result);

        findViewById(R.id.btnRed_result).setOnClickListener(view -> {
            if (masterQM == null) return;
            resultType = 2;

            if (!(editNote.getText() != null && editNote.getText().toString().length() > 0)) {
                ScreenHelper.showAlert(QualityControlResultActivity.this,"Açıklama girmelisiniz!","Dikkat");
                return;
            }

            ScreenHelper.showAlert(QualityControlResultActivity.this, "Belge kaydedilsin mi?", "Dikkat", (index, item) -> saveMasterQM());
        });
        findViewById(R.id.btnSave_result).setOnClickListener(view -> {
            if (masterQM == null) return;
            resultType = 1;
            ScreenHelper.showAlert(QualityControlResultActivity.this, "Belge kaydedilsin mi?", "Dikkat", (index, item) -> saveMasterQM());
        });

        listDetaylar = findViewById(R.id.list_detaylar_result);
        listDetaylar.setClickable(true);
        listDetaylar.setOnItemClickListener((arg0, arg1, position, arg3) -> {
            controlPoint = controlPoints.get(position);
            ((QualityPointAdapter) listDetaylar.getAdapter()).setSelectedIndex(position);
            selectedIndex = position;
        });

        findViewById(R.id.btnCik_result).setOnClickListener(view -> closingCheck());

        findViewById(R.id.btnSelectMasterQM_result).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), SelectMasterQMActivity.class);
            intent.putExtra("MeasurementOk", true);
            startActivityForResult(intent, 20);
        });

    }


    private void saveMasterQM() {

        getProgress().show();

        masterQM.setDescription4(editNote.getText().toString());

        SaveLqcMasterParam prm = new SaveLqcMasterParam();
        prm.setToken(token);
        prm.setAction("SaveLqcResultMethod");
        prm.setMaster(masterQM);
        prm.setResult(resultType);
        prm.setDetails(controlPoints);

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                final String message = e.getMessage();
                runOnUiThread(() -> {
                    if (progress != null) progress.dismiss();
                    mainHelper.CallToastMessage(QualityControlResultActivity.this, message);
                });
            }

            @Override
            public void onResponse(final Object jsonresult) {
                runOnUiThread(() -> {
                    if (progress != null) progress.dismiss();
                    JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                    if (result != null && result.getStatus()) {
                        mainHelper.CallToastMessage(QualityControlResultActivity.this, "İşlem tamamlandı " + result.getValues());
                        finish();
                    } else {
                        mainHelper.CallAlertMessage(QualityControlResultActivity.this, "Hata: " + result.getMessage());
                    }
                });
            }
        }, Integer.class);
    }

    private void getPointDetail() {

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetLQCDetailMethod");
        prm.setInfoId(masterQM.getId());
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
                    JsonResult<List<MasterQD>> result = (JsonResult<List<MasterQD>>) jsonresult;
                    if (result != null && result.getStatus()) {
                        controlPoints = result.getValues();
                        if (controlPoints != null) {
                            QualityPointAdapter adapter = new QualityPointAdapter(QualityControlResultActivity.this, new ArrayList<>(controlPoints));
                            listDetaylar.setAdapter(adapter);
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<MasterQD>>>() {
        }.getType());

    }

    private Gson gson = null;

    public Gson getGson() {
        if (gson == null) {
            gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
//            gson = new GsonBuilder().setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").create();
        }
        return gson;
    }

    ProgressDialog progress;

    public ProgressDialog getProgress() {
        if (progress == null) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    private boolean isclosed = false;

    private void closingCheck() {
        ScreenHelper.showAlert(QualityControlResultActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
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