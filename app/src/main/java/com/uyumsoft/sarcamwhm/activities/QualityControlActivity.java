package com.uyumsoft.sarcamwhm.activities;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.adapters.MasterQMAdapter;
import com.uyumsoft.sarcamwhm.adapters.QualityPointAdapter;
import com.uyumsoft.sarcamwhm.dialogs.DialogIrsaliye;
import com.uyumsoft.sarcamwhm.dialogs.DialogReasonList;
import com.uyumsoft.sarcamwhm.helper.LayoutAsTabPage;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.TerminalParameter;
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

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class QualityControlActivity extends AppCompatActivity {
    private static final int REQUEST_CAMERA = 112;
    private final int PICK_IMAGE_CAMERA = 1, PICK_IMAGE_GALLERY = 2;
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    MainHelper mainHelper = new MainHelper();
    MasterQM masterQM = null;
    UserModel currentUser;
    MobileToken token;
    CheckBox checkMeasurementOk;

    androidx.appcompat.widget.AppCompatSpinner cmbKabulRed;
    Spinner cmbUser, cmbDeger;

    EditText editDocNo, editDocDate, editMinDeger, editDeger, editMaxDeger, editNote;

    TextView txtIsEmriNo, txtAmbalajNo, txtItemCode, txtItemName, txtControlQty, txtUnitCode;

    ListView listDetaylar;
    LinearLayout linearuygunluk, linearOlcum;

    String reasonDesc = "";
    Integer resultType = 0;
    List<AppdUser> userList;
    List<MasterQD> controlPoints;
    int selectedIndex = -1;
    MasterQD controlPoint;
    Integer userId = null;
    Button btnBul;
    ArrayList<Bitmap> images = new ArrayList<>();
    TextView lblImages;
    TerminalParameter terminalParameter;

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == 20 && requestCode == 20) {
            if (data != null && !(data.getStringExtra("selectedMasterQM").equals(""))) {
                masterQM = (MasterQM) getGson().fromJson(data.getStringExtra("selectedMasterQM"), MasterQM.class);
                if (masterQM != null) {
//                    getList(qm);
                    editDocNo.setText(masterQM.getLqc_no());
                    editDocDate.setText(masterQM.getLqc_date());

                    txtIsEmriNo.setText(masterQM.getDoc_no());
                    txtAmbalajNo.setText(masterQM.getPackage_no());

                    txtItemCode.setText(masterQM.getItem_code());
                    txtItemName.setText(masterQM.getItem_name());

                    txtControlQty.setText(StringHelper.numberFormat(masterQM.getControl_qty()));
                    txtUnitCode.setText(masterQM.getUnit_code());
                    getPointDetail();
                }
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editDocNo.setText(barkod);
                    getMasterQM();
                }
            }
        }
//        if (requestCode == REQUEST_CAMERA && resultCode == Activity.RESULT_OK) {
//            Bitmap photo = (Bitmap) data.getExtras().get("data");
//            if (photo != null) {
//                images.add(photo);
//                lblImages.setText(images.size() + " adet resim");
//            }
//        }
        if (requestCode == PICK_IMAGE_CAMERA && resultCode == Activity.RESULT_OK) {
            try {
                int quality = 100;
                if (terminalParameter != null && terminalParameter.getImage_qlt_rate() != null) {
                    if (terminalParameter.getImage_qlt_rate() > 0 && terminalParameter.getImage_qlt_rate() <= 100) {
                        quality = terminalParameter.getImage_qlt_rate();
                    }
                }
                File imgFile = new File(mCurrentPhotoPath);
                if (imgFile.exists()) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true; // Görüntüyü yükleme, sadece boyutları öğren.
                    BitmapFactory.decodeFile(imgFile.getAbsolutePath(), options);
                    int reqWidth = 768;  // Hedef genişlik
                    int reqHeight = 1024; // Hedef yükseklik
                    options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
                    options.inJustDecodeBounds = false;  // Şimdi görüntüyü gerçekten yükle
                    Bitmap bitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath(), options);
                    Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, reqWidth, reqHeight, true);
                    FileOutputStream out = new FileOutputStream(imgFile);
                    resizedBitmap.compress(Bitmap.CompressFormat.JPEG, quality, out); // Sıkıştırma kalitesini de belirleyin (85%)
                    out.flush();
                    out.close();
                    images.add(resizedBitmap);

                    /*calisan
                    Bitmap bitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                    FileOutputStream out = new FileOutputStream(imgFile);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, quality, out); // 85% quality
                    images.add(bitmap);
                    out.flush();
                    out.close();*/
                }
                //Uri selectedImage = data.getData();
                /*Bitmap  bitmap = (Bitmap) data.getExtras().get("data");
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
                Log.e("Activity", "Pick from Camera::>>> ");
                images.add(bitmap);*/
                lblImages.setText(images.size() + " adet resim");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (requestCode == PICK_IMAGE_GALLERY && resultCode == Activity.RESULT_OK) {
            Uri selectedImage = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImage);
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
                Log.e("Activity", "Pick from Gallery::>>> ");
//                String imgPath = getRealPathFromURI(selectedImage);
//                bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), Uri.parse(imgPath));
                images.add(bitmap);
                lblImages.setText(images.size() + " adet resim");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    public int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        // Görüntünün orijinal genişlik ve yükseklik değerleri
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;

            // inSampleSize'ı 2'nin katları olarak hesapla
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }

        return inSampleSize;
    }

    public String getRealPathFromURI(Uri contentUri) {
        String[] proj = {MediaStore.Audio.Media.DATA};
        Cursor cursor = managedQuery(contentUri, proj, null, null, null);
        int column_index = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA);
        cursor.moveToFirst();
        return cursor.getString(column_index);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quality_control);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        if (mainPreferences.getInt("kaliteUser", 0) > 0) {
            userId = mainPreferences.getInt("kaliteUser", -1);
        }

        editDocNo = findViewById(R.id.editDocNo);
        editDocDate = findViewById(R.id.editDocDate);
        editMinDeger = findViewById(R.id.editMinDeger);
        editDeger = findViewById(R.id.editDeger);
        editDeger.setOnKeyListener((v, keyCode, event) -> {
            if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                    (keyCode == KeyEvent.KEYCODE_ENTER)) {
                if (editDeger.getText() != null && editDeger.getText().toString().length() > 0) {
                    addControl();
                }
                return true;
            }
            return false;
        });
        editMaxDeger = findViewById(R.id.editMaxDeger);
        editNote = findViewById(R.id.editNote_result);
        checkMeasurementOk = findViewById(R.id.checkMeasurementOk);
        lblImages = findViewById(R.id.lblImages);

        txtItemCode = findViewById(R.id.txtItemCode);
        txtItemName = findViewById(R.id.txtItemName);
        txtControlQty = findViewById(R.id.txtControlQty);
        txtUnitCode = findViewById(R.id.txtUnitCode);
        txtIsEmriNo = findViewById(R.id.txtIsEmriNo);
        txtAmbalajNo = findViewById(R.id.txtAmbalajNo);

        linearOlcum = findViewById(R.id.linear_olcum);
        linearuygunluk = findViewById(R.id.linear_uygunluk);
        linearuygunluk.setVisibility(View.GONE);
        linearOlcum.setVisibility(View.GONE);

        findViewById(R.id.kamera_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (Build.VERSION.SDK_INT >= 23) {
                    String[] PERMISSIONS = {android.Manifest.permission.CAMERA};
                    if (!hasPermissions(QualityControlActivity.this, PERMISSIONS)) {
                        ActivityCompat.requestPermissions(QualityControlActivity.this, PERMISSIONS, REQUEST_CAMERA);
                    } else {
                        getImage();
                        //open camera
                    }
                } else {
                    getImage();
                }
            }
        });

        findViewById(R.id.btnDocNo).setOnClickListener(view -> {
            Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(QualityControlActivity.this, true, false);
            QualityControlActivity.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
        });

        findViewById(R.id.btnKaydet1).setOnClickListener(view -> addControl());
        findViewById(R.id.btnKaydet2).setOnClickListener(view -> addControl());
        findViewById(R.id.btnSave).setOnClickListener(view -> {
            if (masterQM == null) return;
            ScreenHelper.showAlert(QualityControlActivity.this, "Belge kaydedilsin mi?", "Dikkat", (index, item) -> saveMasterQM());
        });

        findViewById(R.id.btnRed).setOnClickListener(view -> {

            final DialogReasonList dialog = new DialogReasonList(QualityControlActivity.this, 3, token);
            dialog.setOnDismissListener(dialogInterface -> {
                reasonDesc = dialog.getReasonDesc();
                resultType = 3;
                if (dialog.getReasonId() > 0) {
                    saveMasterQM();
                }
            });
            dialog.show();
        });

        findViewById(R.id.btnSartliKabul).setOnClickListener(view -> {
            final DialogReasonList dialog = new DialogReasonList(QualityControlActivity.this, 2, token);
            dialog.setOnDismissListener(dialogInterface -> {
                reasonDesc = dialog.getReasonDesc();
                resultType = 2;
                if (dialog.getReasonId() > 0) {
                    saveMasterQM();
                }
            });
            dialog.show();
        });

        findViewById(R.id.btnKabul).setOnClickListener(view -> {
            resultType = 1;
            saveMasterQM();
        });

        listDetaylar = findViewById(R.id.list_detaylar);
        listDetaylar.setClickable(true);
        listDetaylar.setOnItemClickListener((arg0, arg1, position, arg3) -> {
            controlPoint = controlPoints.get(position);
            if (controlPoint.getPoint_type() == 1) {
                linearuygunluk.setVisibility(View.VISIBLE);
                linearOlcum.setVisibility(View.GONE);
                if (controlPoint.getNitelDeger() != null) {
                    ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(QualityControlActivity.this, android.R.layout.simple_list_item_1, controlPoint.getNameList());
                    cmbDeger.setAdapter(adapter1);
                    cmbDeger.setFocusable(true);
                    cmbDeger.setFocusableInTouchMode(true);
                    if (controlPoint.getSelectedIndex() != -1)
                        cmbDeger.setSelection(controlPoint.getSelectedIndex());
                }
            } else {
                linearOlcum.setVisibility(View.VISIBLE);
                linearuygunluk.setVisibility(View.GONE);
                editMinDeger.setText(StringHelper.numberFormat3(controlPoint.getMin_point_qty()));
                editMaxDeger.setText(StringHelper.numberFormat3(controlPoint.getMax_point_qty()));
                if (controlPoint.getPoint_qty() > 0) {
                    editDeger.setText(StringHelper.numberFormat3(controlPoint.getPoint_qty()));
                    editDeger.requestFocus();
                } else
                    editDeger.setText("");
            }
            ((QualityPointAdapter) listDetaylar.getAdapter()).setSelectedIndex(position);
            selectedIndex = position;
        });
        cmbUser = findViewById(R.id.cmbUser);
        cmbUser.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                AppdUser kontroleden = userList.get(i);
                mainPrefsEditor.putInt("kaliteUser", kontroleden.getUs_id());
                mainPrefsEditor.commit();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        cmbDeger = findViewById(R.id.cmbDeger);
        cmbKabulRed = findViewById(R.id.cmbkabulred);

        findViewById(R.id.btnCik).setOnClickListener(view -> closingCheck());

        btnBul = findViewById(R.id.btnSelectMasterQM);
        btnBul.setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), SelectMasterQMActivity.class);
            startActivityForResult(intent, 20);
        });

        getAppdUsers();
        btnBul.callOnClick();

        getTerminalParameter();
    }

    public void getList(final MasterQM pQM) {

        if (pQM == null) return;

        getProgress(true);

        try {

            SelectParam param = new SelectParam();
            param.setAction("QualityReControlGetMethod");
            param.setToken(token);
            param.setInfoId(3);
            param.setSearchEntity(pQM.getPackage_no());

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(() -> {
                        showMessage("Sunucu hatasi! " + e.getMessage());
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
                                masterQM = pQM;
                                editDocNo.setText(masterQM.getLqc_no());
                                editDocDate.setText(masterQM.getLqc_date());

                                txtIsEmriNo.setText(masterQM.getDoc_no());
                                txtAmbalajNo.setText(masterQM.getPackage_no());

                                txtItemCode.setText(masterQM.getItem_code());
                                txtItemName.setText(masterQM.getItem_name());

                                txtControlQty.setText(StringHelper.numberFormat(masterQM.getControl_qty()));
                                txtUnitCode.setText(masterQM.getUnit_code());
                                getPointDetail();
                            } else {
                                showMessage(result.getMessage());
                            }
                        });
                    } else {
                        showMessage("Sunucu hatasi! ");
//                            mainHelper.CallAlertMessage(PackageCountingActivity.this, "Sunucu hatasi! " + result.getMessage());

                    }
                }
            }, Integer.class);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void addControl() {

        if (masterQM == null) return;
        if (controlPoint == null) return;

        if (controlPoint.getPoint_type() == 1) {
            if (controlPoint.getNameList() != null && cmbDeger.getSelectedItemPosition() != -1) {
                PointDetail pointDetail = controlPoint.getNitelDeger().get(cmbDeger.getSelectedItemPosition());
                controlPoint.setPoint_detail_id2(pointDetail.getPoint_detail_id());
                controlPoint.setSelectedIndex(cmbDeger.getSelectedItemPosition());
//                controlPoint.setPoint_result(pointDetail.getPoint_detail_id());
//                controlPoint.setSample(pointDetail.getPoint_detail_code());
            }
        } else {
            if (!(editDeger.getText() != null && editDeger.getText().toString().length() > 0)) {
                ScreenHelper.showAlert(QualityControlActivity.this, "Ölçüm değeri zorunludur!", "Giriş hatası!");
                return;
            }
            controlPoint.setPoint_qty(StringHelper.stringToDouble3(editDeger.getText().toString()));
            if (controlPoint.getPoint_qty() >= controlPoint.getMin_point_qty() &&
                    controlPoint.getPoint_qty() <= controlPoint.getMax_point_qty()) {
//                controlPoint.setPoint_result(1);//KABUL
            } else {
//                controlPoint.setPoint_result(2);//RED
            }
        }
        if (controlPoints.size() - 1 > selectedIndex) selectedIndex++;
        else selectedIndex = 0;
        //listDetaylar.setSelection(selectedIndex);
        listDetaylar.performItemClick(null, selectedIndex, 0);
    }

    private void saveMasterQM() {

        if (masterQM == null) return;
        if (controlPoints == null) return;

        if (resultType == 1) {
            boolean checkErr = false;
            for (int loop = 0; loop < controlPoints.size(); loop++) {
                if (controlPoints.get(loop).getPoint_type() == 1) {
                    if (controlPoints.get(loop).getPoint_detail_id() == controlPoints.get(loop).getPoint_detail_id2()) {

                    } else {
                        checkErr = true;
                    }
                } else {
//                    if (controlPoints.get(loop).getPoint_qty() >= (controlPoints.get(loop).getMin_point_qty() - controlPoints.get(loop).getDtolerance_qty()) &&
//                            controlPoints.get(loop).getPoint_qty() <= (controlPoints.get(loop).getMax_point_qty() + controlPoints.get(loop).getUtolerance_qty())) {
                    if (controlPoints.get(loop).getPoint_qty() >= controlPoints.get(loop).getMin_point_qty() &&
                            controlPoints.get(loop).getPoint_qty() <= controlPoints.get(loop).getMax_point_qty()) {

                    } else {
                        checkErr = true;
                    }
                }
            }
            if (checkErr) {
                mainHelper.CallToastMessage(QualityControlActivity.this, "Bu ölçüm onaylanamaz! Ölçüm değerinin Min-Max aralığında olması gerekmektedir.");
                return;
            }
        }

        masterQM.setDescription4(reasonDesc);

        getProgress(true);

        if (cmbUser.getSelectedItem() != null) {
            AppdUser kontroleden = userList.get(cmbUser.getSelectedItemPosition());
            masterQM.setControl_user_id(kontroleden.getUs_id());
            masterQM.setUs_name(kontroleden.getUs_name());
            masterQM.setUs_username(kontroleden.getUs_username());
        }

        masterQM.setMeasurement_Ok(checkMeasurementOk.isChecked());

//        Integer resultType = cmbKabulRed.getSelectedItemPosition() + 1;

        SaveLqcMasterParam prm = new SaveLqcMasterParam();
        prm.setToken(token);
        prm.setMaster(masterQM);
        prm.setDetails(controlPoints);
        prm.setResultType(resultType);
        if (images != null && images.size() > 0) {
            List<String> files = new ArrayList<>();
            for (int loop = 0; loop < images.size(); loop++) {
                try {
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    images.get(loop).compress(Bitmap.CompressFormat.PNG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    String imageEncoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
                    files.add(imageEncoded);
                } catch (Exception ex) {
                    mainHelper.CallAlertMessage(QualityControlActivity.this, "Hata: " + ex.getMessage());
                }
            }
            prm.setFiles(files);
        }

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                final String message = e.getMessage();
                runOnUiThread(() -> {
                    if (progress != null) progress.dismiss();
                    mainHelper.CallToastMessage(QualityControlActivity.this, message);
                });
            }

            @Override
            public void onResponse(final Object jsonresult) {
                runOnUiThread(() -> {
                    if (progress != null) progress.dismiss();
                    JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                    if (result != null && result.getStatus()) {
                        mainHelper.CallToastMessage(QualityControlActivity.this, "İşlem tamamlandı " + result.getValues());
                        finish();
                    } else {
                        mainHelper.CallAlertMessage(QualityControlActivity.this, "Hata: " + result.getMessage());
                    }
                });
            }
        }, Integer.class);
    }

    private void getPointDetail() {

        getProgress(true);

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
                            QualityPointAdapter adapter = new QualityPointAdapter(QualityControlActivity.this, new ArrayList<>(controlPoints));
                            listDetaylar.setAdapter(adapter);
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<MasterQD>>>() {
        }.getType());

    }

    private void getAppdUsers() {
        getProgress(true);

        SelectParam prm = new SelectParam();
        prm.setAction("GetUsersMethod");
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
                    JsonResult<List<AppdUser>> result = (JsonResult<List<AppdUser>>) jsonresult;
                    if (result != null && result.getStatus()) {
                        userList = result.getValues();

                        if (userList != null && userList.size() > 0) {
                            int selectIndex = -1;
                            List<String> items1 = new ArrayList<>();
                            for (int loop = 0; loop < userList.size(); loop++) {
                                if (userId != null && userId.equals(userList.get(loop).getUs_id())) {
                                    selectIndex = loop;
                                }
                                items1.add(userList.get(loop).getTxt());
                            }
                            ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(QualityControlActivity.this, android.R.layout.simple_list_item_1, items1);
                            cmbUser.setAdapter(adapter1);
                            cmbUser.setFocusable(true);
                            cmbUser.setFocusableInTouchMode(true);
                            cmbUser.setSelection(selectIndex);
                        }

                    }
                });
            }
        }, new TypeToken<JsonResult<List<AppdUser>>>() {
        }.getType());

    }

    public void getMasterQM() {
        getProgress(true);

        SelectParam prm = new SelectParam();
        prm.setAction("GetMasterQMMethod");
        prm.setFilter(editDocNo.getText().toString());
        prm.setGetBaseInfo(false);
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
                        if (result.getValues() != null && result.getValues().size() > 0) {
                            masterQM = result.getValues().get(0);
                            if (masterQM != null) {
                                editDocNo.setText(masterQM.getLqc_no());
                                editDocDate.setText(masterQM.getLqc_date());

                                txtIsEmriNo.setText(masterQM.getDoc_no());
                                txtAmbalajNo.setText(masterQM.getPackage_no());

                                txtItemCode.setText(masterQM.getItem_code());
                                txtItemName.setText(masterQM.getItem_name());

                                txtControlQty.setText(StringHelper.numberFormat(masterQM.getControl_qty()));
                                txtUnitCode.setText(masterQM.getUnit_code());
                                getPointDetail();
                            }
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<MasterQM>>>() {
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

    public ProgressDialog getProgress(Boolean isShows) {
        if (progress == null && isShows) {
            if (!isFinishing()) {
                progress = new ProgressDialog(this);
                progress.setTitle("Yükleniyor.");
                progress.setMessage("Lütfen Bekleyiniz.");
                progress.setCancelable(false);
                progress.show();
            }
        }
        return progress;
    }

    private void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
//                mainHelper.CallToastMessage(getApplicationContext(), message);
                mainHelper.CallAlertMessage(QualityControlActivity.this, message);
            }
        });
    }

    private boolean isclosed = false;

    private void closingCheck() {
        ScreenHelper.showAlert(QualityControlActivity.this, "Çıkmak istiyor musunuz?", "Dikkat", new onPositiveListener() {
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

    private void getImage2() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, REQUEST_CAMERA);
    }

    String mCurrentPhotoPath;

    private File createImageFile() throws IOException {
        // Zaman damgası ile benzersiz bir dosya adı oluşturun
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        File image = File.createTempFile(
                imageFileName,  /* dosya adı */
                ".jpg",         /* dosya uzantısı */
                storageDir      /* dizin */
        );

        // Fotoğrafın dosya yolunu kaydedin
        mCurrentPhotoPath = image.getAbsolutePath();
        return image;
    }

    private void getImage() {
        try {
            PackageManager pm = getPackageManager();
            int hasPerm = pm.checkPermission(Manifest.permission.CAMERA, getPackageName());
            if (hasPerm == PackageManager.PERMISSION_GRANTED) {
                final CharSequence[] options = {"Kameradan Al", "Galeriden Al", "Vazgeç"};
                AlertDialog.Builder builder = new AlertDialog.Builder(QualityControlActivity.this);
                builder.setTitle("Resim Seç");
                builder.setItems(options, (dialog, item) -> {
                    if (item == 0) {
                        File photoFile = null;
                        try {
                            photoFile = createImageFile(); // Dosya oluşturacak bir metot tanımlayacağız.
                        } catch (IOException ex) {
                            // Hata durumunu yönetin
                        }
                        dialog.dismiss();
                        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        if (photoFile != null) {
                            Uri photoURI = FileProvider.getUriForFile(this,
//                                    "com.uyumsoft.sarcamwhm.fileprovider",
                                    getApplicationContext().getPackageName() + ".provider",
                                    photoFile);
//                            intent.putExtra("android.intent.extra.videoQuality", 0.6);
                            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                        }
                        startActivityForResult(intent, PICK_IMAGE_CAMERA);
                    } else if (item == 1) {
                        dialog.dismiss();
                        Intent pickPhoto = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        startActivityForResult(pickPhoto, PICK_IMAGE_GALLERY);
                    } else {
                        dialog.dismiss();
                    }
                });
                builder.show();
            } else {
                Toast.makeText(this, "Camera Permission error", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Camera Permission error", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    /*get Permissions Result*/
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case REQUEST_CAMERA: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    getImage();
                }
            }
        }
    }

    /*check permissions  for marshmallow*/

    private static boolean hasPermissions(Context context, String... permissions) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    private void getTerminalParameter() {

        getProgress(true);

        SelectParam prm = new SelectParam();
        prm.setAction("GetTerminalParameterMethod");
        prm.setToken(token);

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                QualityControlActivity.this.runOnUiThread(() -> ScreenHelper.showAlert(QualityControlActivity.this, e.getMessage(), "Sunucu hatası!"));
            }

            @Override
            public void onResponse(final Object jsonresult) {
                if (progress != null) progress.dismiss();
                JsonResult<TerminalParameter> result = (JsonResult<TerminalParameter>) jsonresult;
                QualityControlActivity.this.runOnUiThread(() -> {
                    if (result != null) {
                        if (result.getStatus()) {
                            terminalParameter = result.getValues();
                        } else {
                            ScreenHelper.showAlert(QualityControlActivity.this, result.getMessage(), "Sunucu hatası!");
                        }
                    }
                });
            }
        }, TerminalParameter.class);
    }
}