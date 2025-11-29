package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.models.BaseIdModel;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.ProjectModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

public class ItemProcess extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Context context = this;
    EditText editTextDoctra, editTextProject, editTextEntity, editTextWhouse, editTextDate, editTextDocNo, editTextSerialNumber, editTextSortNo;
    Button btnSearchDoctra, btnSearchEntity, btnClearProject, btnSearchProject, btnSaveWaybill, btnSearchWhouse, btnClearWhouse2, btnClearDoctra, btnClearEntity, btnSearchDate;
    TextView textTempDInfo, textProjectName, textConstProjectCode, textConstProjectName, textCreateMPurchaseWaybillHeader, textEntityName, textDoctraDesc, textWhouseDesc, textConstEntityCode, textConstEntityName,
            textConstDoctraDesc, textConstDoctraCode, textConstWhouse2Code, textConstWhouse2Desc;
    LinearLayout whouse2Layouts, projectConstLayouts, projectLayouts, doctraLayouts, assetLocationLayouts, assetLocationConstLayouts, entityLayouts, whouse2ConstLayouts, doctraConstLayouts, entityConstLayouts;
    TempDocumentMModel tempDocumentMModel;
    DoctraModel selectedDoctra;
    BranchWhouseModel selectedWhouse;
    CoEntityModel selectedCoEntity;
    Bundle beforeBundle;
    String menuTitle, header;
    Integer tempDocumentMId = 0;
    boolean IsShowWhose2, IsShowEntity, IsEndScreen, IsShowProject;
    int DocumentType, doctraType, entityIdForOrder = 0;
    String Tempdate;
    Date Docdate;
    String dateformatfilter, dateformat;
    ProjectModel selectedProject;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_process);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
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
        DocumentType = beforeBundle.getInt("DocumentType", 0);
        IsEndScreen = beforeBundle.getBoolean("IsEndScreen");

        //standart end


        textProjectName = findViewById(R.id.textProjectName);
        textConstProjectCode = findViewById(R.id.textConstProjectCode);
        textConstProjectName = findViewById(R.id.textConstProjectName);
        btnClearProject = findViewById(R.id.btnClearProject);
        btnSearchProject = findViewById(R.id.btnSearchProject);
        editTextProject = findViewById(R.id.editTextProject);
        projectConstLayouts = (LinearLayout) findViewById(R.id.projectConstLayouts);
        projectLayouts = (LinearLayout) findViewById(R.id.projectLayouts);


        editTextDoctra = findViewById(R.id.editTextDoctra);
        btnSearchDoctra = findViewById(R.id.btnSearchDoctra);
        btnSaveWaybill = findViewById(R.id.btnSaveWaybill);
        textTempDInfo = findViewById(R.id.textTempDInfo);
        editTextEntity = findViewById(R.id.editTextEntity);
        textEntityName = findViewById(R.id.textEntityName);
        textDoctraDesc = findViewById(R.id.textDoctraDesc);
        entityLayouts = (LinearLayout) findViewById(R.id.entityLayouts);
        whouse2Layouts = (LinearLayout) findViewById(R.id.whouse2Layouts);
        doctraLayouts = (LinearLayout) findViewById(R.id.doctraLayouts);
        entityConstLayouts = (LinearLayout) findViewById(R.id.entityConstLayouts);
        whouse2ConstLayouts = (LinearLayout) findViewById(R.id.whouse2ConstLayouts);
        doctraConstLayouts = (LinearLayout) findViewById(R.id.doctraConstLayouts);
        btnSearchWhouse = findViewById(R.id.btnSearchWhouse);
        editTextWhouse = findViewById(R.id.editTextWhouse);
        textWhouseDesc = findViewById(R.id.textWhouseDesc);
        btnClearWhouse2 = findViewById(R.id.btnClearWhouse2);
        btnClearDoctra = findViewById(R.id.btnClearDoctra);
        btnClearEntity = findViewById(R.id.btnClearEntity);
        textConstEntityCode = findViewById(R.id.textConstEntityCode);
        textConstEntityName = findViewById(R.id.textConstEntityName);
        textConstDoctraDesc = findViewById(R.id.textConstDoctraDesc);
        textConstDoctraCode = findViewById(R.id.textConstDoctraCode);
        textConstWhouse2Code = findViewById(R.id.textConstWhouse2Code);
        textConstWhouse2Desc = findViewById(R.id.textConstWhouse2Desc);
        btnSearchEntity = findViewById(R.id.btnSearchEntity);
        editTextDate = findViewById(R.id.editTextDate);
        editTextDocNo = findViewById(R.id.editTextDocNo);
        editTextSerialNumber = findViewById(R.id.editTextSerialNumber);
        editTextSortNo = findViewById(R.id.editTextSortNo);
        btnSearchDate = findViewById(R.id.btnSearchDate);


        assetLocationConstLayouts = (LinearLayout) findViewById(R.id.assetLocationConstLayouts);
        assetLocationLayouts = (LinearLayout) findViewById(R.id.assetLocationLayouts);

        ((Button) findViewById(R.id.btnSearchDocNo)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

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
        });

        btnSearchDoctra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectDoctra.class);
                intent.putExtra("IsDoctra2", true);

                startActivityForResult(intent, 2);

            }
        });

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


        editTextDate.setText(new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date()));
        dateformatfilter = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        dateformat = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date());
        Tempdate = dateformatfilter;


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


        btnSearchEntity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectCoEntity.class);
                startActivityForResult(intent, 1);

            }
        });

        btnSearchProject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectProject.class);
                startActivityForResult(intent, 15);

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

        btnSearchWhouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getApplicationContext(), SelectBranchWhouse.class);
                startActivityForResult(intent, 6);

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


        btnClearDoctra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedDoctra = null;
                doctraConstLayouts.setVisibility(View.GONE);
                doctraLayouts.setVisibility(View.VISIBLE);
                selectedWhouse = null;
                selectedCoEntity = null;
                whouse2ConstLayouts.setVisibility(View.GONE);
                btnSaveWaybill.setVisibility(View.GONE);
                entityConstLayouts.setVisibility(View.GONE);
                whouse2Layouts.setVisibility(View.GONE);
                entityLayouts.setVisibility(View.GONE);
                projectLayouts.setVisibility(View.GONE);
                projectConstLayouts.setVisibility(View.GONE);


            }
        });

        btnClearWhouse2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedWhouse = null;
                whouse2ConstLayouts.setVisibility(View.GONE);
                whouse2Layouts.setVisibility(View.VISIBLE);

            }
        });

        btnSaveWaybill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int aa = 1;
                if (!(selectedCoEntity != null && selectedCoEntity.EntityId > 0) && IsShowEntity == true) {
                    mainHelper.CallToastMessage(getApplication(), "Cari Seçiniz.");
                    if (progress != null) progress.dismiss();
                } else if (!(selectedDoctra != null && selectedDoctra.DOC_TRA_ID > 0)) {
                    mainHelper.CallToastMessage(getApplication(), "Hareket Türü Seçiniz.");
                    if (progress != null) progress.dismiss();

                } else if (!(selectedWhouse != null && selectedWhouse.WhouseId > 0) && IsShowWhose2 == true) {
                    mainHelper.CallToastMessage(getApplication(), "Depo Seçiniz.");
                    if (progress != null) progress.dismiss();


                } else {
                    int DoctraId = 0, WhouseId = 0, EntityId = 0, AssetLocationId = 0, ProjectMId = 0;

                    DoctraId = selectedDoctra.DOC_TRA_ID;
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

                    tempDocumentMModel = new TempDocumentMModel(tempDocumentMId, DocumentType, token.getUserId(), Tempdate, editTextDocNo.getText().toString(),
                            token.getWhouseId(), WhouseId, ProjectMId, token.getBranchId(), editTextSerialNumber.getText().toString(),
                            editTextSortNo.getText().toString(), DoctraId, EntityId, AssetLocationId, "", 0, "",false);

                    if (editTextDocNo.getTag() != null) {
                        tempDocumentMModel.DOC_NO_ID = Integer.parseInt(editTextDocNo.getTag().toString());
                    }

                    InsertTempDocumentM();

                }


            }
        });


    }


    public void controls() {


        if (IsShowEntity == true) {
            entityLayouts.setVisibility(View.VISIBLE);
        }


        if (IsShowWhose2 == true) {
            whouse2Layouts.setVisibility(View.VISIBLE);
        }

        if (IsShowProject == true) {
            projectLayouts.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 2 && resultCode == 2) {
            if (data != null && !(data.getStringExtra("selectedDoctra").toString().equals(""))) {
                selectedDoctra = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                DoctraModel model = (DoctraModel) gson.create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                textConstDoctraCode.setText(model.DOC_TRA_CODE);
                textConstDoctraDesc.setText(model.DOC_TRA_NAME);
                doctraConstLayouts.setVisibility(View.VISIBLE);
                doctraLayouts.setVisibility(View.GONE);
                if (selectedDoctra.IS_REQUIRED_ENTITY == true) {
                    IsShowEntity = true;
                }
                if (selectedDoctra.INVENTORY_STATUS == 3) {
                    IsShowWhose2 = true;
                }
                if (selectedDoctra.IS_REQUIRED_PROJECT == true) {
                    IsShowProject = true;

                }
                btnSaveWaybill.setVisibility(View.VISIBLE);

                controls();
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

        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                BranchWhouseModel model = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                selectedWhouse = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                textConstWhouse2Code.setText(model.WhouseCode);
                textConstWhouse2Desc.setText(model.WhouseName);
                whouse2ConstLayouts.setVisibility(View.VISIBLE);
                whouse2Layouts.setVisibility(View.GONE);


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
        if (requestCode == 1 && resultCode == 99) {
            Intent intent = new Intent();
            intent.putExtra("isFinish", true);
            setResult(99, intent);
            finish();
        }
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

                            Intent intent = new Intent(getApplicationContext(), TempDocumentDProcess.class);
                            intent.putExtra("documentMId", result.Result.DOCUMENT_M_ID);
                            intent.putExtra("isAddNewDetail", true);
                            intent.putExtra("header", "Stok Hareket" + " - " + selectedDoctra.DOC_TRA_NAME);
                            startActivityForResult(intent, 1);

                        } else {
                            mainHelper.CallAlertMessage(ItemProcess.this, "Geçici belge oluşturmada hata.");
                        }

                    } else {
                        mainHelper.CallAlertMessage(ItemProcess.this, result.ErrorMessage);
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
                        mainHelper.CallAlertMessage(ItemProcess.this, "Hata:" + result.ErrorMessage + result.Result);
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

    private void prepareSerialnumber() {
        String words[] = editTextDocNo.getText().toString().split("-");
        if (words.length > 0) {
            if (words[0] != null) {
                editTextSerialNumber.setText(words[0]);
                editTextSortNo.setText("");
            }
        }
        if (words.length > 1) {
            if (words[1] != null) {
                editTextSortNo.setText(words[1]);
            }
        }
        mainHelper.hideKeyboard(ItemProcess.this);
    }

}