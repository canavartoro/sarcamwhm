package com.uyumsoft.sarcamwhm.activities;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.enums.DocumentType;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StaticConfig;
import com.uyumsoft.sarcamwhm.models.VehicleModel;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectDoctraAdapter;
import com.uyumsoft.sarcamwhm.adapters.TempDocumentDProcessAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.AssetLocationModel;
import com.uyumsoft.sarcamwhm.models.BaseIdModel;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ProjectModel;
import com.uyumsoft.sarcamwhm.models.PurchaseOrderDModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentDModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

public class TempDocumentMProcess extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Context context = this;
    EditText editTextDoctra, editTextProject, editTextDate, editTextDocNo, editTextSerialNumber,
            editTextSortNo, editTextEntity, editTextAssetLocation, editTextWhouse, editTextDescription,
            editTextvehicle;
    Button btnSearchDoctra, btnClearProject, btnSearchProject, btnSearchDate, btnSaveWaybill,
            btnSearchEntity, btnSearchWhouse, btnClearWhouse2, btnClearDoctra, btnClearEntity,
            btnSearchAssetLocation, btnClearAssetLocation, btnSearchvehicle, btnSearchDocNo;
    TextView textTempDInfo, textProjectName, textConstProjectCode, textConstProjectName,
            textCreateMPurchaseWaybillHeader, textEntityName, textDoctraDesc, textWhouseDesc,
            textConstEntityCode, textConstEntityName, textvehicleName,
            textConstDoctraDesc, textConstDoctraCode, textConstWhouse2Code, textConstWhouse2Desc,
            textAssetLocationName, textConstAssetLocationCode, textConstAssetLocationName;
    LinearLayout projectLayouts, projectConstLayouts, whouse2Layouts, doctraLayouts,
            assetLocationLayouts, assetLocationConstLayouts, entityLayouts, whouse2ConstLayouts,
            doctraConstLayouts, entityConstLayouts, layoutDocDate, layoutDocNo, layoutDocSerial,
            layoutDescription, vehicleLayouts;
    CheckBox checkIsCountWithLocation;
    TempDocumentMModel tempDocumentMModel;
    DoctraModel selectedDoctra;
    BranchWhouseModel selectedWhouse;
    CoEntityModel selectedCoEntity;
    AssetLocationModel selectedAssetLocation;
    String Tempdate;
    Date Docdate;
    Bundle beforeBundle;
    String menuTitle, header;
    Integer tempDocumentMId = 0;
    boolean IsShowWhose2, IsShowProject, IsShowLocation, IsShowEntity, IsShowDoctra, IsShowDocDate,
            IsShowDocNo, IsShowDescription, IsAssetCard, IsEndScreen;
    String dateformatfilter;
    String dateformat;
    int DocumentType, doctraType, entityIdForOrder = 0;
    ProjectModel selectedProject;
    VehicleModel selectedVehicle;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temp_document_mprocess);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        //standart end
        beforeBundle = getIntent().getExtras();
        IsShowWhose2 = beforeBundle.getBoolean("IsShowWhose2");
        IsShowEntity = beforeBundle.getBoolean("IsShowEntity");
        IsShowDoctra = beforeBundle.getBoolean("IsShowDoctra");
        IsShowDocDate = beforeBundle.getBoolean("IsShowDocDate");
        IsShowDocNo = beforeBundle.getBoolean("IsShowDocNo");
        IsShowDescription = beforeBundle.getBoolean("IsShowDescription");
        IsShowLocation = beforeBundle.getBoolean("IsShowLocation");
        Boolean closeWehicle = beforeBundle.getBoolean("CloseWehicle", false);
        DocumentType = beforeBundle.getInt("DocumentType", 0);
        IsAssetCard = beforeBundle.getBoolean("IsAssetCard");
        IsEndScreen = beforeBundle.getBoolean("IsEndScreen");
        tempDocumentMId = beforeBundle.getInt("tempDocumentMId", 0);
        doctraType = beforeBundle.getInt("doctraType");
        header = beforeBundle.getString("header");
        entityIdForOrder = beforeBundle.getInt("entityIdForOrder", 0);

        textCreateMPurchaseWaybillHeader = findViewById(R.id.textCreateMPurchaseWaybillHeader);
        textCreateMPurchaseWaybillHeader.setText(header);

        //standart end

        textProjectName = findViewById(R.id.textProjectName);
        textConstProjectCode = findViewById(R.id.textConstProjectCode);
        textConstProjectName = findViewById(R.id.textConstProjectName);
        btnClearProject = findViewById(R.id.btnClearProject);
        btnSearchProject = findViewById(R.id.btnSearchProject);
        editTextProject = findViewById(R.id.editTextProject);
        projectConstLayouts = (LinearLayout) findViewById(R.id.projectConstLayouts);
        projectLayouts = (LinearLayout) findViewById(R.id.projectLayouts);
        vehicleLayouts = (LinearLayout) findViewById(R.id.vehicleLayouts);

        layoutDescription = findViewById(R.id.layoutDescription);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextDoctra = findViewById(R.id.editTextDoctra);
        editTextDate = findViewById(R.id.editTextDate);
        editTextDocNo = findViewById(R.id.editTextDocNo);
        editTextSerialNumber = findViewById(R.id.editTextSerialNumber);
        editTextSortNo = findViewById(R.id.editTextSortNo);
        btnSearchDoctra = findViewById(R.id.btnSearchDoctra);
        btnSearchDate = findViewById(R.id.btnSearchDate);
        btnSaveWaybill = findViewById(R.id.btnSaveWaybill);
        btnSearchvehicle = findViewById(R.id.btnSearchvehicle);
        textTempDInfo = findViewById(R.id.textTempDInfo);
        editTextEntity = findViewById(R.id.editTextEntity);
        btnSearchEntity = findViewById(R.id.btnSearchEntity);
        textEntityName = findViewById(R.id.textEntityName);
        textDoctraDesc = findViewById(R.id.textDoctraDesc);
        editTextvehicle = findViewById(R.id.editTextvehicle);
        textvehicleName = findViewById(R.id.textvehicleName);

        entityLayouts = (LinearLayout) findViewById(R.id.entityLayouts);
        whouse2Layouts = (LinearLayout) findViewById(R.id.whouse2Layouts);
        doctraLayouts = (LinearLayout) findViewById(R.id.doctraLayouts);
        entityConstLayouts = (LinearLayout) findViewById(R.id.entityConstLayouts);
        whouse2ConstLayouts = (LinearLayout) findViewById(R.id.whouse2ConstLayouts);
        doctraConstLayouts = (LinearLayout) findViewById(R.id.doctraConstLayouts);
        layoutDocDate = (LinearLayout) findViewById(R.id.layoutDocDate);
        layoutDocNo = (LinearLayout) findViewById(R.id.layoutDocNo);
        layoutDocSerial = (LinearLayout) findViewById(R.id.layoutDocSerial);
        btnSearchWhouse = findViewById(R.id.btnSearchWhouse);
        editTextWhouse = findViewById(R.id.editTextWhouse);
        textWhouseDesc = findViewById(R.id.textWhouseDesc);
        btnClearWhouse2 = findViewById(R.id.btnClearWhouse2);
        btnClearDoctra = findViewById(R.id.btnClearDoctra);
        btnClearEntity = findViewById(R.id.btnClearEntity);
        btnSearchDocNo = findViewById(R.id.btnSearchDocNo);
        textConstEntityCode = findViewById(R.id.textConstEntityCode);
        textConstEntityName = findViewById(R.id.textConstEntityName);
        textConstDoctraDesc = findViewById(R.id.textConstDoctraDesc);
        textConstDoctraCode = findViewById(R.id.textConstDoctraCode);
        textConstWhouse2Code = findViewById(R.id.textConstWhouse2Code);
        textConstWhouse2Desc = findViewById(R.id.textConstWhouse2Desc);

        btnSearchAssetLocation = findViewById(R.id.btnSearchAssetLocation);
        textConstAssetLocationCode = findViewById(R.id.textConstAssetLocationCode);
        textConstAssetLocationName = findViewById(R.id.textConstAssetLocationName);
        editTextAssetLocation = findViewById(R.id.editTextAssetLocation);
        btnClearAssetLocation = findViewById(R.id.btnClearAssetLocation);
        textAssetLocationName = findViewById(R.id.textAssetLocationName);
        assetLocationConstLayouts = (LinearLayout) findViewById(R.id.assetLocationConstLayouts);
        assetLocationLayouts = (LinearLayout) findViewById(R.id.assetLocationLayouts);
        checkIsCountWithLocation = findViewById(R.id.checkIsCountWithLocation);

        if (closeWehicle || !StaticConfig.getEIrsaliye()) {
            ((LinearLayout) findViewById(R.id.eirsaliyeLayout)).setVisibility(View.GONE);
        }
        if (DocumentType == com.uyumsoft.sarcamwhm.enums.DocumentType.SAYIM.getDocumentType()) {
            findViewById(R.id.layoutIsCountWithLocation).setVisibility(View.VISIBLE);
        }

        editTextSerialNumber.setEnabled(false);
        editTextSortNo.setEnabled(false);
        editTextDate.setEnabled(false);
        editTextDate.setText("");
        editTextDocNo.setText("");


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

                                editTextDate.setText(dayOfMonth + "." + month + "." + year);
                                Tempdate = year + "-" + month + "-" + dayOfMonth;
                                try {
                                    Docdate = new SimpleDateFormat("dd/MM/yyyy").parse(Tempdate);
                                } catch (ParseException e) {              // Insert this block.
                                    // TODO Auto-generated catch block
                                    e.printStackTrace();
                                }

                            }
                        }, yil, ay, gun);

                dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Seç", dpd);
                dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
                dpd.show();

            }
        });

        btnSearchDoctra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectDoctra.class);
                intent.putExtra("doctraType", doctraType);
                startActivityForResult(intent, 2);

            }
        });

        btnSearchEntity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectCoEntity.class);
                startActivityForResult(intent, 1);

            }
        });

        btnSearchAssetLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectAssetLocation.class);
                startActivityForResult(intent, 12);

            }
        });
        btnSearchWhouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 5);

            }
        });

        btnSearchProject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectProject.class);
                startActivityForResult(intent, 15);

            }
        });

        btnSearchvehicle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), selectVehicleActivity.class);
                startActivityForResult(intent, 18);
            }
        });

        btnClearProject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                selectedProject = null;
                projectConstLayouts.setVisibility(View.GONE);
                projectLayouts.setVisibility(View.VISIBLE);

            }
        });

        btnClearEntity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                selectedCoEntity = null;
                entityConstLayouts.setVisibility(View.GONE);
                entityLayouts.setVisibility(View.VISIBLE);

            }
        });

        btnClearAssetLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                selectedAssetLocation = null;
                assetLocationConstLayouts.setVisibility(View.GONE);
                assetLocationLayouts.setVisibility(View.VISIBLE);

            }
        });

        btnClearDoctra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedDoctra = null;
                doctraConstLayouts.setVisibility(View.GONE);
                doctraLayouts.setVisibility(View.VISIBLE);
            }
        });

        btnClearWhouse2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedWhouse = null;
                whouse2ConstLayouts.setVisibility(View.GONE);
                whouse2Layouts.setVisibility(View.VISIBLE);
                btnSaveWaybill.setVisibility(View.VISIBLE);
            }
        });

        btnSearchDocNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (DocumentType == 30) {
                    getCycleDocNo();
                } else {
                    if ((editTextDate.getText() == null || editTextDate.getText().toString().equals(""))) {
                        mainHelper.CallToastMessage(getApplication(), "Belge Tarihi giriniz.");
                        return;
                    }

                    if (!(selectedDoctra != null && selectedDoctra.DOC_TRA_ID > 0)) {
                        mainHelper.CallToastMessage(getApplication(), "Hareket Türü Seçiniz.");
                        return;
                    }

                    createDocNumber();
                }
            }
        });

        btnSaveWaybill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int aa = 1;
                if (!(selectedCoEntity != null && selectedCoEntity.EntityId > 0) && IsShowEntity == true) {
                    mainHelper.CallToastMessage(getApplication(), "Cari Seçiniz.");
                    if (progress != null) progress.dismiss();
                } else if (!(selectedDoctra != null && selectedDoctra.DOC_TRA_ID > 0) && IsShowDoctra == true) {
                    mainHelper.CallToastMessage(getApplication(), "Hareket Türü Seçiniz.");
                    if (progress != null) progress.dismiss();

                } else if (!(selectedAssetLocation != null && selectedAssetLocation.ASSET_LOCATION_ID > 0) && IsShowLocation == true) {
                    mainHelper.CallToastMessage(getApplication(), "Lokasyon Seçiniz.");
                    if (progress != null) progress.dismiss();

                } else if (!(selectedProject != null && selectedProject.PROJECT_M_ID > 0) && IsShowProject == true) {
                    mainHelper.CallToastMessage(getApplication(), "Proje Seçiniz.");
                    if (progress != null) progress.dismiss();

                } else if (!(selectedWhouse != null && selectedWhouse.WhouseId > 0) && IsShowWhose2 == true) {
                    mainHelper.CallToastMessage(getApplication(), "Depo Seçiniz.");
                    if (progress != null) progress.dismiss();
                } else if (IsShowDocDate == true && (editTextDate.getText() == null || editTextDate.getText().toString().equals(""))) {
                    mainHelper.CallToastMessage(getApplication(), "Belge Tarihi giriniz.");
                    if (progress != null) progress.dismiss();
                } else if (IsShowDocNo == true && (editTextDocNo.getText() == null || editTextDocNo.getText().toString().equals(""))) {
                    mainHelper.CallToastMessage(getApplication(), "Belge No Giriniz.");
                    if (progress != null) progress.dismiss();
                } else if (IsShowDocNo == true && editTextDocNo.getText().toString() != "" && (editTextSerialNumber.getText() == null || editTextSerialNumber.getText().toString().equals(""))) {
                    mainHelper.CallToastMessage(getApplication(), "Belge No girdikten sonra Enter'a basınız.");
                    if (progress != null) progress.dismiss();
                } else {
                    int DoctraId = 0, WhouseId = 0, EntityId = 0, AssetLocationId = 0, ProjectMId = 0;
                    if (IsShowDoctra == true) {
                        DoctraId = selectedDoctra.DOC_TRA_ID;
                    }
                    if (IsShowWhose2 == true) {
                        WhouseId = selectedWhouse.WhouseId;
                    }
                    if (IsShowEntity == true) {
                        EntityId = selectedCoEntity.EntityId;
                    }

                    if (IsShowProject == true) {
                        ProjectMId = selectedProject.PROJECT_M_ID;
                    }
                    if (entityIdForOrder > 0) {
                        EntityId = entityIdForOrder;
                    }

                    if (IsShowLocation == true) {
                        AssetLocationId = selectedAssetLocation.ASSET_LOCATION_ID;
                    }


                    int vehicleId = 0;
                    String plaka = "";
                    if (selectedVehicle != null) {
                        vehicleId = selectedVehicle.getVehicleId();
                        plaka = selectedVehicle.getLicensePlate();
                    }

                    tempDocumentMModel = new TempDocumentMModel(tempDocumentMId, DocumentType, token.getUserId(), Tempdate, editTextDocNo.getText().toString(),
                            token.getWhouseId(), WhouseId, ProjectMId, token.getBranchId(), editTextSerialNumber.getText().toString(),
                            editTextSortNo.getText().toString(), DoctraId, EntityId, AssetLocationId, editTextDescription.getText().toString(), vehicleId, plaka,checkIsCountWithLocation.isChecked());

                    if (editTextDocNo.getTag() != null) {
                        tempDocumentMModel.DOC_NO_ID = Integer.valueOf(editTextDocNo.getTag().toString());
                    }

                    if (StaticConfig.getEIrsaliye()) {
                        EditText txtSHIPPINGDESC1 = (EditText) findViewById(R.id.editTextShippingDesc1);
                        tempDocumentMModel.SHIPPINGDESC1 = txtSHIPPINGDESC1.getText().toString();

                        EditText txtTRANSPORTEQUIPMENT = (EditText) findViewById(R.id.editTextTransportEquipment);
                        tempDocumentMModel.TRANSPORTEQUIPMENT = txtTRANSPORTEQUIPMENT.getText().toString();

                        EditText txtDRIVERIDENTIFYNO = (EditText) findViewById(R.id.editTextDriverIdentifyNo);
                        tempDocumentMModel.DRIVERIDENTIFYNO = txtDRIVERIDENTIFYNO.getText().toString();

                        EditText txtDRIVERNAME = (EditText) findViewById(R.id.editTextDriverName);
                        tempDocumentMModel.DRIVERNAME = txtDRIVERNAME.getText().toString();

                        EditText txtDRIVERFAMILYNAME = (EditText) findViewById(R.id.editTextDriverSurname);
                        tempDocumentMModel.DRIVERFAMILYNAME = txtDRIVERFAMILYNAME.getText().toString();

                        EditText txtDRIVERGSMNO = (EditText) findViewById(R.id.editTextDriverGsmNo);
                        tempDocumentMModel.DRIVERGSMNO = txtDRIVERGSMNO.getText().toString();

                    }

                    if (tempDocumentMId > 0) {
                        UpdateTempDocumentM();
                    } else {
                        InsertTempDocumentM();
                    }
                }


            }
        });

        editTextDocNo.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    prepareSerialnumber();
                    btnSaveWaybill.requestFocus();

                    return true;
                }
                return false;
            }
        });

        controls();
    }

    public void controls() {

        if (IsShowDocDate == true) {
            layoutDocDate.setVisibility(View.VISIBLE);
            dateformatfilter = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            dateformat = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date());
            Tempdate = dateformatfilter;
            try {
                Docdate = new SimpleDateFormat("dd/MM/yyyy").parse(Tempdate);
            } catch (ParseException e) {              // Insert this block.
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            editTextDate.setText(dateformat);

        }

        if (IsShowDocNo == true) {
            layoutDocNo.setVisibility(View.VISIBLE);
            layoutDocSerial.setVisibility(View.VISIBLE);
        }

        if (IsShowEntity == true) {
            entityLayouts.setVisibility(View.VISIBLE);
            vehicleLayouts.setVisibility(View.VISIBLE);
        }

        if (IsShowLocation == true) {
            assetLocationLayouts.setVisibility(View.VISIBLE);
        }

        if (IsShowDoctra == true) {
            doctraLayouts.setVisibility(View.VISIBLE);
        }

        if (IsShowWhose2 == true) {
            whouse2Layouts.setVisibility(View.VISIBLE);

        }
        if (IsShowDescription == true) {
            layoutDescription.setVisibility(View.VISIBLE);

        }
        if (IsShowProject == true) {
            projectLayouts.setVisibility(View.VISIBLE);

        }

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2 && resultCode == 2) {
            if (data != null && !(data.getStringExtra("selectedDoctra").toString().equals(""))) {
                selectedDoctra = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                DoctraModel model = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                textConstDoctraCode.setText(model.DOC_TRA_CODE);
                textConstDoctraDesc.setText(model.DOC_TRA_NAME);
                doctraConstLayouts.setVisibility(View.VISIBLE);
                doctraLayouts.setVisibility(View.GONE);
            }
        }

        if (requestCode == 1 && resultCode == 1) {
            if (data != null && !(data.getStringExtra("selectedCoEntity").toString().equals(""))) {
                CoEntityModel model = (CoEntityModel) gson.create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                selectedCoEntity = (CoEntityModel) gson.create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                textConstEntityCode.setText(model.EntityCode);
                textConstEntityName.setText(model.EntityName);
                entityConstLayouts.setVisibility(View.VISIBLE);
                entityLayouts.setVisibility(View.GONE);

            }
        }

        if (requestCode == 12 && resultCode == 12) {
            if (data != null && !(data.getStringExtra("selectedAssetLocation").toString().equals(""))) {
                AssetLocationModel model = (AssetLocationModel) gson.create().fromJson(data.getStringExtra("selectedAssetLocation").toString(), AssetLocationModel.class);
                selectedAssetLocation = (AssetLocationModel) gson.create().fromJson(data.getStringExtra("selectedAssetLocation").toString(), AssetLocationModel.class);
                textConstAssetLocationCode.setText(model.LOCATION_CODE);
                textConstAssetLocationName.setText(model.LOCATION_NAME);
                assetLocationConstLayouts.setVisibility(View.VISIBLE);
                assetLocationLayouts.setVisibility(View.GONE);

            }
        }

        if (requestCode == 5 && resultCode == 5) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                BranchWhouseModel model = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                selectedWhouse = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                textConstWhouse2Code.setText(model.WhouseCode);
                textConstWhouse2Desc.setText(model.WhouseName);
                whouse2ConstLayouts.setVisibility(View.VISIBLE);
                whouse2Layouts.setVisibility(View.GONE);
                btnSaveWaybill.setVisibility(View.VISIBLE);


            }
        }

        if (requestCode == 15 && resultCode == 15) {
            if (data != null && !(data.getStringExtra("selectedProject").toString().equals(""))) {
                ProjectModel model = (ProjectModel) gson.create().fromJson(data.getStringExtra("selectedProject").toString(), ProjectModel.class);
                selectedProject = (ProjectModel) gson.create().fromJson(data.getStringExtra("selectedProject").toString(), ProjectModel.class);
                textConstProjectCode.setText(model.PROJECT_CODE);
                textConstProjectName.setText(model.DESCRIPTION);
                projectConstLayouts.setVisibility(View.VISIBLE);
                projectLayouts.setVisibility(View.GONE);
                btnSaveWaybill.setVisibility(View.VISIBLE);


            }
        }

        if (requestCode == 18 && resultCode == 18) {
            if (data != null && !(data.getStringExtra("selectedVehicle").toString().equals(""))) {
                selectedVehicle = (VehicleModel) gson.create().fromJson(data.getStringExtra("selectedVehicle").toString(), VehicleModel.class);
                editTextvehicle.setText(selectedVehicle.getLicensePlate());
                textvehicleName.setText(selectedVehicle.getDescription());

            }
        }


        if (requestCode == 1 && resultCode == 99) {
            Intent intent = new Intent();
            intent.putExtra("isFinish", true);
            setResult(99, intent);
            finish();
        }
    }

    public void DocNoControl() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<Boolean>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<Boolean>>() {
            @Override
            protected ServiceResultModel<Boolean> doInBackground(Void... params) {
                ServiceResultModel<Boolean> serviceResult = new ServiceResultModel<Boolean>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "DocNoControl";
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
                    pi.setName("t_controlDocNo");
                    pi.setValue(gson.create().toJson(editTextDocNo.getText().toString()));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<Boolean> tmpModel = new ServiceResultModel<Boolean>();
                    tmpModel = (ServiceResultModel<Boolean>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        serviceResult.Result = tmpModel.Result;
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
            protected void onPostExecute(ServiceResultModel<Boolean> result) {
                try {
                    if (result.Success) {
                        //editTextDocNo.setText(result.Result);
                        prepareSerialnumber();
//                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, "Ä°ÅŸleminiz baÅŸarÄ±yla gerÃ§ekleÅŸtirilmiÅŸtir.");

                    } else {
                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, result.ErrorMessage);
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

    public void InsertTempDocumentM() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "InsertTempDocumentM";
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
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        TempDocumentMModel modelVal = gson.create().fromJson(valueJson, TempDocumentMModel.class);
                        serviceResult.Result = modelVal;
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
                        if (result.Result.DOCUMENT_M_ID > 0) {
                            if (IsAssetCard == false) {
                                if (DocumentType == 20) {
                                    Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                    intent.putExtra("documentMId", result.Result.DOCUMENT_M_ID);
                                    intent.putExtra("isAddNewDetail", true);
                                    intent.putExtra("DocumentType", DocumentType);
                                    intent.putExtra("header", "Direkt Kabul");

                                    startActivityForResult(intent, 1);
                                }

                                if (DocumentType == 30) {
                                    Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                    intent.putExtra("documentMId", result.Result.DOCUMENT_M_ID);
                                    intent.putExtra("isAddNewDetail", true);
                                    intent.putExtra("IsCountWithLocation", tempDocumentMModel.COUNT_WITH_LOCATION);
                                    intent.putExtra("header", "Depo Sayım");
                                    intent.putExtra("DocumentType", DocumentType);

                                    startActivityForResult(intent, 1);
                                }

                                if (DocumentType == 50) {
                                    Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                                    intent.putExtra("documentMId", result.Result.DOCUMENT_M_ID);
                                    intent.putExtra("isAddNewDetail", true);
                                    intent.putExtra("header", "Direkt Sevk");
                                    intent.putExtra("DocumentType", DocumentType);

                                    startActivityForResult(intent, 1);
                                }
                            } else {

                                Intent intent = new Intent(getApplicationContext(), AssetLocationProcess.class);
                                intent.putExtra("documentMId", result.Result.DOCUMENT_M_ID);
                                intent.putExtra("isAddNewDetail", true);
                                intent.putExtra("DocumentType", DocumentType);
                                intent.putExtra("locationId", selectedAssetLocation.ASSET_LOCATION_ID);
                                intent.putExtra("locationCode", selectedAssetLocation.LOCATION_NAME);

                                startActivityForResult(intent, 1);
                            }

                        } else {
                            mainHelper.CallAlertMessage(TempDocumentMProcess.this, "Geçici belge oluşturmada hata.");
                        }

                    } else {
                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, result.ErrorMessage);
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

    public void createDocNumber() {
        progress.show();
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
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    filter.doc_date = editTextDate.getText().toString();
                    filter.id = selectedDoctra.DOC_TRA_ID;
                    filter.filterId = 210;//GNL/SourceApplication/Stok = 210,
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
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
                            editTextDocNo.setText(docnoparser.nextToken());
                            editTextDocNo.setTag(docnoparser.nextToken());
                            prepareSerialnumber();
                        }
                        //mainHelper.CallAlertMessage(TempDocumentMProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
                    } else {
                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, "Hata:" + result.ErrorMessage + result.Result);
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

    public void getCycleDocNo() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<String>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<String>>() {
            @Override
            protected ServiceResultModel<String> doInBackground(Void... params) {
                ServiceResultModel<String> serviceResult = new ServiceResultModel<String>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "CreateDocNo";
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
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<String> tmpModel = new ServiceResultModel<String>();

                    tmpModel = (ServiceResultModel<String>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        serviceResult.Result = tmpModel.Result;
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
            protected void onPostExecute(ServiceResultModel<String> result) {
                try {
                    if (result.Success) {
                        editTextDocNo.setText(result.Result);
                        prepareSerialnumber();
//                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");

                    } else {
                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, result.ErrorMessage);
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

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState, @Nullable PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);

    }

    public void UpdateTempDocumentM() {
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
        QueryHelper<PurchaseOrderDModel> t = new QueryHelper<PurchaseOrderDModel>(new OnCustomQueryEventListener<PurchaseOrderDModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<PurchaseOrderDModel>> result) {
                if (result != null) {


                    transferTempDocument();


                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
                mainHelper.hideKeyboard(TempDocumentMProcess.this);
            }
        }, mainHelper);
        progress.show();
        t.getList("UpdateTempDocumentM", piList, PurchaseOrderDModel.class);
    }

    public void transferTempDocument() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "TransferTempDocument";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    filter.id = tempDocumentMModel.DOCUMENT_M_ID;
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<BaseIdModel> tmpModel = new ServiceResultModel<BaseIdModel>();

                    tmpModel = (ServiceResultModel<BaseIdModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        TempDocumentMModel modelVal = gson.create().fromJson(valueJson, TempDocumentMModel.class);
                        serviceResult.Result = modelVal;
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

                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
                        Intent intent = new Intent();
                        intent.putExtra("isFinish", true);
                        setResult(99, intent);
                        finish();

                    } else {
                        mainHelper.CallAlertMessage(TempDocumentMProcess.this, result.ErrorMessage);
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

    void prepareSerialnumber() {
        try {
            String words[] = editTextDocNo.getText().toString().split("-");
            if (words.length > 0) {
                if (words[0] != null) {
                    if (words[0].length() > 3)
                        editTextSerialNumber.setText(words[0].substring(0, 3));
                    else
                        editTextSerialNumber.setText(words[0]);
                    editTextSortNo.setText("");
                }
            }
            if (words.length > 1) {
                if (words[1] != null) {
                    if (words[1].length() > 3)
                        editTextSortNo.setText(words[1].substring(0, 3));
                    else
                        editTextSortNo.setText(words[1]);
                }
            }
            mainHelper.hideKeyboard(TempDocumentMProcess.this);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }


}

