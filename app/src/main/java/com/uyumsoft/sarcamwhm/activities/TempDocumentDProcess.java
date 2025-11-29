package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.InputType;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.adapters.TempDocumentDProcessAdapter;
import com.uyumsoft.sarcamwhm.enums.DocumentType;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.StaticConfig;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentDModel;
import com.uyumsoft.sarcamwhm.adapters.ItemAttributeAdapter;
import com.uyumsoft.sarcamwhm.adapters.ItemQualityAdapter;
import com.uyumsoft.sarcamwhm.helper.DateDeserializer;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.BaseIdModel;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.models.ItemAttModel;
import com.uyumsoft.sarcamwhm.models.ItemBarcodeModel;
import com.uyumsoft.sarcamwhm.models.ItemLotFilterModel;
import com.uyumsoft.sarcamwhm.models.ItemLotModel;
import com.uyumsoft.sarcamwhm.models.ItemQualityModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.SearchItemModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.TempDocumentMModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TempDocumentDProcess extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;

    List<TempDocumentDModel> selectList;
    ListView listViewProcess;
    TempDocumentDProcessAdapter myAdapter;
    Integer tempDocumentMId;
    TempDocumentDProcessAdapter listAdapter;
    Bundle beforeBundle;
    TextView tempDocumentDInfo, textTempDInfo, textBtnDialog, textViewLotCode;
    EditText editTextSearchItem;
    EditText editLocationCode;
    Button btnSave, btnSearchItem, btnClearItem;
    CheckBox checkIsDelete;
    TempDocumentDModel tempDocumentD;
    ArrayList<SearchItemModel> selectedItemList;
    ArrayList<TempDocumentDModel> detailItemList;
    ViewGroup containerView;
    Boolean isDeleteProcess;
    TempDocumentMModel tempDocumentM;
    ArrayList<BranchWhouseModel> whouseItemList;
    int documentMId, doctraType, entityIdForOrder;
    boolean isAddNewDetail;// detayı sen eklersen
    ItemBarcodeModel selectedItem;
    List<ItemBarcodeModel> itemList;
    List<ItemBarcodeModel> resultList;
    ArrayList<TempDocumentDModel> itemArrayList;
    boolean controlParam2, IsEndScreen = false, MoreThanOrderQty, isCountWithLocation = false;
    Float qtyRead;
    Float qtyUpdate;
    TempDocumentDModel selectedTempD;
    BranchWhouseModel locationModel;
    String header;
    Boolean forDelete = false;
    public int documentType;

    private EditText tempDProcessEditText, txtitemLot;
    private Spinner itemProperty1, itemProperty2, itemProperty3, itemQuality, itemLot;

    //false ise okutulan item var mı diye bak
    //detayda var ise update qty_prm_read

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState, @Nullable PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
    }

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temp_document_dprocess);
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
        documentMId = beforeBundle.getInt("documentMId");
        isAddNewDetail = beforeBundle.getBoolean("isAddNewDetail");
        IsEndScreen = beforeBundle.getBoolean("IsEndScreen");
        MoreThanOrderQty = beforeBundle.getBoolean("MoreThanOrderQty", false);
        isCountWithLocation = beforeBundle.getBoolean("IsCountWithLocation", false);
        header = beforeBundle.getString("header");
        doctraType = beforeBundle.getInt("doctraType");
        documentType = beforeBundle.getInt("DocumentType");
        entityIdForOrder = beforeBundle.getInt("entityIdForOrder", 0);
        if (isCountWithLocation) { //if (documentType == DocumentType.SAYIM.getDocumentType()) {
            findViewById(R.id.LayoutLocation_document_dprocess).setVisibility(View.VISIBLE);
            editLocationCode = findViewById(R.id.editTextLocation_document_dprocess);
            findViewById(R.id.editTextLocation_document_dprocess).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(TempDocumentDProcess.this, true, false);
                    TempDocumentDProcess.this.startActivityForResult(launchIntent, 1002);
                }
            });
            findViewById(R.id.btnSearchlocation_document_dprocess).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(getApplicationContext(), SelectWhouseLocationActivity.class);
                    startActivityForResult(intent, 6);
                }
            });
            findViewById(R.id.btnClearlocation_document_dprocess).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    locationModel = null;
                    editLocationCode.setText("");
                }
            });
            editLocationCode.setOnKeyListener(new View.OnKeyListener() {
                public boolean onKey(View v, int keyCode, KeyEvent event) {
                    // If the event is a key-down event on the "enter" button
                    if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                        //incele barkod okutma
                        searchLocation();
                        return true;
                    }
                    return false;
                }
            });
        }

        ((Button) findViewById(R.id.btnBarcodeItem)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                /*editTextSearchItem.setText("4045-1-117779-20");
                searchItemMethod();*/

                /*ScannedListener.setScannedListener(new IScannedListener() {
                    @Override
                    public void onScanned(Barcode barcode) {
                        if (barcode != null) {
                            editTextSearchItem.setText(barcode.rawValue);
                            searchItemMethod();
                        }
                    }
                });*/
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(TempDocumentDProcess.this, true, false);
                TempDocumentDProcess.this.startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });


        tempDocumentDInfo = findViewById(R.id.tempDocumentDInfo);

        tempDocumentDInfo.setText(header);
        whouseItemList = new ArrayList<BranchWhouseModel>();

        if (!(documentMId > 0)) {
            mainHelper.CallAlertMessage(TempDocumentDProcess.this, "Geçici döküman bilgisi hatalı.");
            finish();
        }
        if (!mainPreferences.getString("whouseList", "").equals(""))
            generateWhouseItemList(mainPreferences.getString("whouseList", ""));
        isDeleteProcess = false;
        containerView = (ViewGroup) findViewById(R.id.container);

        itemList = new ArrayList<>();
        listViewProcess = findViewById(R.id.listViewProcess);
        textTempDInfo = findViewById(R.id.textTempDInfo);
        editTextSearchItem = findViewById(R.id.editTextSearchItem);
        btnSearchItem = findViewById(R.id.btnSearchItem);
        btnClearItem = findViewById(R.id.btnClearItem);
        checkIsDelete = findViewById(R.id.checkIsDelete);

        btnSave = findViewById(R.id.btnSave);

        detailItemList = new ArrayList<TempDocumentDModel>();

        btnSave.setOnClickListener(v -> {
            if (IsEndScreen == true) {
                Intent intent = new Intent(getApplicationContext(), TempDocumentMProcess.class);
                intent.putExtra("IsShowWhose2", false);
                intent.putExtra("IsShowEntity", false);
                intent.putExtra("IsShowDoctra", true);
                intent.putExtra("IsShowDocDate", true);
                intent.putExtra("IsShowDocNo", true);
                intent.putExtra("IsShowDescription", false);
                intent.putExtra("DocumentType", 1);
                intent.putExtra("IsShowLocation", false);
                intent.putExtra("IsAssetCard", false);
                intent.putExtra("IsEndScreen", true);
                intent.putExtra("tempDocumentMId", documentMId);
                intent.putExtra("doctraType", doctraType);
                intent.putExtra("entityIdForOrder", entityIdForOrder);
                intent.putExtra("header", "İrsaliye Oluşturma");

                startActivityForResult(intent, 1);
            } else {
                transferTempDocument();
            }
        });


        listViewProcess.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {

                selectedTempD = detailItemList.get(position);
                if (selectedTempD.DOCUMENT_D_ID > 0) {
                    forDelete = true;
                    setSelectedTempD();
                }
            }
        });
        /*listViewProcess.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {

                selectedTempD = detailItemList.get(i);

                ScreenHelper.showAlert(TempDocumentDProcess.this, "Seçilen satırı silmek istiyor musunuz?", "Sil", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        deleteTempDocument();
                    }
                });
                return false;
            }
        });*/

        btnSearchItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectBwhItem.class);
                startActivityForResult(intent, 3);
            }
        });


        editTextSearchItem.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    //incele barkod okutma
                    searchItemMethod();
                    return true;
                }
                return false;
            }
        });
        editTextSearchItem.requestFocus();
        getMList();

    }

    private void setSelectedTempD() {

        listViewProcess.setClickable(false);
        dialog = new Dialog(TempDocumentDProcess.this);
        dialog.setContentView(R.layout.dialog_update_qty);
        //dialog.setTitle("Title...");

        // set the custom dialog components - text, image and button
        TextView textItemCode = (TextView) dialog.findViewById(R.id.textItemCode);
        TextView textItemName = (TextView) dialog.findViewById(R.id.textItemName);
        TextView textQty = (TextView) dialog.findViewById(R.id.textQty);
        final TextView textViewLotCode = (TextView) dialog.findViewById(R.id.textViewLotCode);
        EditText tempDProcessEditText = (EditText) dialog.findViewById(R.id.tempDProcessEditText);
        itemProperty1 = (Spinner) dialog.findViewById(R.id.tempDProcessDialogSpinner2);
        itemProperty2 = (Spinner) dialog.findViewById(R.id.tempDProcessDialogSpinner3);
        itemProperty3 = (Spinner) dialog.findViewById(R.id.tempDProcessDialogSpinner4);
        itemQuality = (Spinner) dialog.findViewById(R.id.tempDProcessDialogSpinner5);
        itemLot = (Spinner) dialog.findViewById(R.id.tempDProcessDialogSpinner6);
        txtitemLot = (EditText) dialog.findViewById(R.id.tempDProcessDialogSpinner7);
        /*ArrayAdapter<String> adapter = new ArrayAdapter<String>
                (this, android.R.layout.select_dialog_item, lotcodes);
        itemLot.setThreshold(1);//will start working from first character
        itemLot.setAdapter(adapter);//setting the adapter data into the AutoCompleteTextView
        itemLot.setTextColor(Color.RED);*/

        if (StaticConfig.getUseItemProperty()) {
            addItemsOnProperties();
        } else {
            ((LinearLayout) dialog.findViewById(R.id.tempDProcessDialogLayout2)).setVisibility(View.GONE);
            ((LinearLayout) dialog.findViewById(R.id.tempDProcessDialogLayout3)).setVisibility(View.GONE);
            ((LinearLayout) dialog.findViewById(R.id.tempDProcessDialogLayout4)).setVisibility(View.GONE);
        }

        if (StaticConfig.getUseItemQuality()) {
            addItemsOnQuality();
        } else {
            ((LinearLayout) dialog.findViewById(R.id.tempDProcessDialogLayout5)).setVisibility(View.GONE);
        }

        if (StaticConfig.getUseItemLot()) {
            addItemsOnLot();
        } else {
            ((LinearLayout) dialog.findViewById(R.id.tempDProcessDialogLayout6)).setVisibility(View.GONE);
        }


        textItemCode.setText(selectedTempD.ITEM_CODE);
        textItemName.setText(selectedTempD.ITEM_NAME);
        // txtitemLot.setText(selectedTempD.getLOT_CODE());
        if (Float.parseFloat(selectedTempD.QTY) > 0) {

            Float qty = Float.parseFloat(selectedTempD.QTY);

            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
            DecimalFormat format = new DecimalFormat("0.##", symbols);
//            textQty.setText(String.format("%,.0f", qty));

            textQty.setText(format.format(qty));

            textQty.setVisibility(View.VISIBLE);
        } else {
            textQty.setVisibility(View.GONE);
        }

        final EditText editTextQty = dialog.findViewById(R.id.editTextQty);
//        editTextQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_SIGNED);
        editTextQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);

        if (selectedItem != null) {
            if (Float.parseFloat(selectedItem.QTY) > 0) {
                Float qtyRead = Float.parseFloat(selectedItem.QTY);

                DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
                DecimalFormat format = new DecimalFormat("0.##", symbols);
//                textQty.setText(String.format("%,.0f", qty));

                editTextQty.setText(format.format(qtyRead));

            }
        } else {
            if (Float.parseFloat(selectedTempD.QTY_READ) > 0) {
                Float qtyRead = Float.parseFloat(selectedTempD.QTY_READ);

                DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
                DecimalFormat format = new DecimalFormat("0.##", symbols);

                editTextQty.setText(format.format(qtyRead));
            }
        }


        editTextQty.requestFocus();
        Button dialogCancel, dialogUpdateDetail, dialogDeleteDetail;
        dialogCancel = dialog.findViewById(R.id.dialogCancel);
        // if button is clicked, close the custom dialog
        dialogCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dialog != null) dialog.dismiss();
                listViewProcess.setClickable(true);
                mainHelper.hideKeyboard(TempDocumentDProcess.this);

            }
        });
        dialogDeleteDetail = dialog.findViewById(R.id.dialogDeleteDetail);
        // if button is clicked, close the custom dialog
        dialogDeleteDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dialog != null) dialog.dismiss();
                listViewProcess.setClickable(true);
                mainHelper.hideKeyboard(TempDocumentDProcess.this);

                ScreenHelper.showAlert(TempDocumentDProcess.this, "Seçilen satırı silmek istiyor musunuz?", "Sil", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        deleteTempDocumentDetail();
                    }
                });
            }
        });
        if (forDelete) dialogDeleteDetail.setVisibility(View.VISIBLE);
        dialogUpdateDetail = dialog.findViewById(R.id.dialogUpdateDetail);
        // if button is clicked, close the custom dialog
        dialogUpdateDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (editTextQty.getText().toString().equals("")) {
                    new MainHelper().CallToastMessage(getApplicationContext(), "Miktar bilgisi boş geçilemez.");
                } else {
                    qtyUpdate = Float.parseFloat(editTextQty.getText().toString());

                    if (qtyUpdate > selectedTempD.QTY_PRM && isAddNewDetail == false && MoreThanOrderQty == false) {
                        mainHelper.CallToastMessage(getApplicationContext(), "Girilen Miktar Sipariş Miktarından Küçük Olmalıdır.");
                        if (dialog != null) dialog.dismiss();
                    } else {
                        selectedTempD.QTY_READ = qtyUpdate.toString();

                        if (itemProperty1.getSelectedItem() != null && itemProperty1.getSelectedItemPosition() > 0) {
                            ItemAttModel ozellik = (ItemAttModel) itemProperty1.getSelectedItem();
                            selectedTempD.setATTRIBUTE1_ID(ozellik.getITEM_ATTRIBUTE_ID());
                            selectedTempD.setATTRIBUTE1_CODE(ozellik.getITEM_ATTRIBUTE_CODE());
                        } else {
                            selectedTempD.setATTRIBUTE1_ID(0);
                            selectedTempD.setATTRIBUTE1_CODE("");
                        }
                        if (itemProperty2.getSelectedItem() != null && itemProperty2.getSelectedItemPosition() > 0) {
                            ItemAttModel ozellik = (ItemAttModel) itemProperty2.getSelectedItem();
                            selectedTempD.setATTRIBUTE2_ID(ozellik.getITEM_ATTRIBUTE_ID());
                            selectedTempD.setATTRIBUTE2_CODE(ozellik.getITEM_ATTRIBUTE_CODE());
                        } else {
                            selectedTempD.setATTRIBUTE2_ID(0);
                            selectedTempD.setATTRIBUTE2_CODE("");
                        }
                        if (itemProperty3.getSelectedItem() != null && itemProperty3.getSelectedItemPosition() > 0) {
                            ItemAttModel ozellik = (ItemAttModel) itemProperty3.getSelectedItem();
                            selectedTempD.setATTRIBUTE3_ID(ozellik.getITEM_ATTRIBUTE_ID());
                            selectedTempD.setATTRIBUTE3_CODE(ozellik.getITEM_ATTRIBUTE_CODE());
                        } else {
                            selectedTempD.setATTRIBUTE3_ID(0);
                            selectedTempD.setATTRIBUTE3_CODE("");
                        }
                        if (itemQuality.getSelectedItem() != null && itemQuality.getSelectedItemPosition() > 0) {
                            ItemQualityModel kaliteKod = (ItemQualityModel) itemQuality.getSelectedItem();
                            selectedTempD.setQUALITY_ID(kaliteKod.getQUALITY_ID());
                            selectedTempD.setQUALITY_CODE(kaliteKod.getQUALITY_CODE());
                        } else {
                            selectedTempD.setQUALITY_ID(0);
                            selectedTempD.setQUALITY_CODE("");
                        }
//                        if (itemLot.getSelectedItem() != null && itemLot.getSelectedItemPosition() > 0) {
//                            ItemLotModel partiKod = (ItemLotModel) itemLot.getSelectedItem();
//                            selectedTempD.setLOT_ID(partiKod.getLOT_ID());
//                            selectedTempD.setLOT_CODE(partiKod.getLOT_CODE());
//                        } else {
//                            selectedTempD.setLOT_ID(0);
//                            selectedTempD.setLOT_CODE(txtitemLot.getText().toString());
//                        }

                        if (txtitemLot.getText() != null && !txtitemLot.getText().toString().isEmpty()) {
                            selectedTempD.setLOT_ID(0);
                            selectedTempD.setLOT_CODE(txtitemLot.getText().toString());
                        } else {
                            selectedTempD.setLOT_ID(selectedItem != null ? selectedItem.getLOT_ID() : 0);
                            selectedTempD.setLOT_CODE(textViewLotCode.getText().toString());
                        }
                        if (selectedItem != null && selectedItem.getBARCODE() != null && !selectedItem.getBARCODE().isEmpty()) {
                            selectedTempD.setBARCODE_NO(selectedItem.getBARCODE());
                        }

//                        if (txtitemLot.getText() != null && txtitemLot.getText().toString().length() > 0) {
//                            selectedTempD.setLOT_CODE(txtitemLot.getText().toString());
//                        }

                        UpdateTempDetail();
                    }
                }
                mainHelper.hideKeyboard(TempDocumentDProcess.this);
                listViewProcess.setClickable(true);

            }
        });

        dialog.show();
    }

    public void getMList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.id = documentMId;
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<TempDocumentMModel> t = new QueryHelper<TempDocumentMModel>(new OnCustomQueryEventListener<TempDocumentMModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentMModel>> result) {
                SelectBranchAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        for (TempDocumentMModel item : result.Result) {
                            tempDocumentM = item;
                        }
                        getDList();
                    } else {
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
        progress.show();
        t.getList("getTempDocumentMList", piList, TempDocumentMModel.class);
    }

    public void getDList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.id = documentMId;
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<TempDocumentDModel> t = new QueryHelper<TempDocumentDModel>(new OnCustomQueryEventListener<TempDocumentDModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<TempDocumentDModel>> result) {
                TempDocumentDProcessAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        detailItemList = result.Result;
                        myAdapter = new TempDocumentDProcessAdapter(TempDocumentDProcess.this, result.Result);
                    } else {
                        myAdapter = new TempDocumentDProcessAdapter(TempDocumentDProcess.this, new ArrayList<TempDocumentDModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new TempDocumentDProcessAdapter(TempDocumentDProcess.this, new ArrayList<TempDocumentDModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewProcess.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editTextSearchItem.requestFocus();
                mainHelper.hideKeyboard(TempDocumentDProcess.this);
            }
        }, mainHelper);
        progress.show();
        t.getList("getTempDocumentDList", piList, TempDocumentDModel.class);
    }

    public void generateWhouseItemList(String whouseListJson) {
        ArrayList<BranchWhouseModel> whouseList = new ArrayList<BranchWhouseModel>();
        whouseList = gson.create().fromJson(whouseListJson, whouseList.getClass());
        for (int i = 0; i < whouseList.size(); i++) {
            BranchWhouseModel model = gson.create().fromJson(gson.create().toJson(whouseList.get(i)), BranchWhouseModel.class);
            whouseItemList.add(model);
        }
    }

    public void onBackPressed() {
        final Dialog dialogExit = new Dialog(TempDocumentDProcess.this);
        dialogExit.setContentView(R.layout.dialog_temp_d_process_exit);
        Button btnGo = (Button) dialogExit.findViewById(R.id.btnGo);
        LinearLayout layoutGo = (LinearLayout) dialogExit.findViewById(R.id.layoutGo);
        Button btnHalf = (Button) dialogExit.findViewById(R.id.btnHalf);
        LinearLayout layoutHalf = (LinearLayout) dialogExit.findViewById(R.id.layoutHalf);
        Button btnDelete = (Button) dialogExit.findViewById(R.id.btnDelete);
        LinearLayout layoutDelete = (LinearLayout) dialogExit.findViewById(R.id.layoutDelete);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteTempDocument();
            }
        });
        btnHalf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        layoutGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogExit.cancel();
            }
        });

        dialogExit.show();

    }

    public void deleteTempDocument() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentMModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentMModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentMModel> serviceResult = new ServiceResultModel<TempDocumentMModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "DeleteTempMaster";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    filter.id = documentMId;
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempMModelJson");
                    pi.setValue(gson.create().toJson(tempDocumentM));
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
                    if (progress != null) progress.dismiss();
                    if (result.Success) {
                        finish();
//                        getDList();
                    } else {
                        mainHelper.CallAlertMessage(TempDocumentDProcess.this, result.ErrorMessage);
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

    public void deleteTempDocumentDetail() {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<Boolean>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<Boolean>>() {
            @Override
            protected ServiceResultModel<Boolean> doInBackground(Void... params) {
                ServiceResultModel<Boolean> serviceResult = new ServiceResultModel<Boolean>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "DeleteTempDetail";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    filter.id = documentMId;
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempMModelJson");
                    pi.setValue(gson.create().toJson(selectedTempD));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<Boolean> tmpModel = new ServiceResultModel<Boolean>();

                    tmpModel = (ServiceResultModel<Boolean>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        serviceResult.Result = true;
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
                        getDList();
                    } else {
                        mainHelper.CallAlertMessage(TempDocumentDProcess.this, "Sunucu hatası:" + result.ErrorMessage);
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

    public void searchItemMethod() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        final ListFilterModel filter = new ListFilterModel("");
        filter.barcode = editTextSearchItem.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.barcode = editTextSearchItem.getText().toString();
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<ItemBarcodeModel> t = new QueryHelper<ItemBarcodeModel>((OnCustomQueryEventListener<ItemBarcodeModel>) result -> {
            if (result != null && result.Result != null && result.Result.size() != 0) {
                if (result.Success) {

                    editTextSearchItem.requestFocus();
                    editTextSearchItem.setText("");

                    resultList = result.Result;

                    for (ItemBarcodeModel item : resultList) {
                        selectedItem = item;
                        break;
                    }

                    if (selectedItem == null) return;

                    TempDocumentDProcessAdapter adapter = (TempDocumentDProcessAdapter) listViewProcess.getAdapter();
                    if (adapter != null && adapter.getCount() > 0) {
                        for (int loop = 0; loop < adapter.getCount(); loop++) {
                            TempDocumentDModel item = adapter.getItem(loop);
                            if (item.getITEM_ID() == selectedItem.getITEM_ID() && item.getUNIT_ID() == selectedItem.getUNIT_ID()) {
                                selectedTempD = item;
                                break;
                            }
                        }
                    }

                    if (selectedTempD == null && selectedItem != null) {

                        selectedTempD = new TempDocumentDModel(0, documentMId, token.getUserId(), 0, 0, 0, 0, null,
                                "", selectedItem.ITEM_ID, selectedItem.ITEM_NAME, selectedItem.ITEM_CODE, selectedItem.UNIT_ID, selectedItem.UNIT_CODE,
                                selectedItem.LOT_ID, selectedItem.LOT_CODE, "", selectedItem.QTY, selectedItem.QTY, token.getBranchId(),
                                0, locationModel.WhouseId, selectedItem.BARCODE, Float.parseFloat(selectedItem.QTY), "",
                                selectedItem.ATTRIBUTE1_ID, selectedItem.ATTRIBUTE1_CODE, selectedItem.ATTRIBUTE2_ID, selectedItem.ATTRIBUTE2_CODE, selectedItem.ATTRIBUTE3_ID, selectedItem.ATTRIBUTE3_CODE,
                                selectedItem.QUALITY_ID, selectedItem.QUALITY_CODE);
                    }

                    if (detailItemList != null && selectedTempD != null) {
                        if (progress != null) progress.dismiss();

                        if (checkIsDelete.isChecked()) {
                            insertOrUpdateTempD(detailItemList, result.Result);
                        } else {
                            forDelete = false;
                            setSelectedTempD();
                        }
                        return;
                    } else {

                        isAddNewDetail = selectedTempD == null;

                        if (StaticConfig.getManuelInput() && !checkIsDelete.isChecked()) {
                            final ArrayList<ItemBarcodeModel> result1 = result.Result;
                            ScreenHelper.showInput(TempDocumentDProcess.this, "Miktar Giriniz", "Miktar", new onPositiveListener() {
                                @Override
                                public void onPositiveButton(int index, String item) {
                                    result1.get(0).setQTY(item);
                                    insertOrUpdateTempD(detailItemList, result1);
                                }
                            }, InputType.TYPE_CLASS_NUMBER);
                        } else {
                            forDelete = false;
                            setSelectedTempD();
                            //insertOrUpdateTempD(detailItemList, result.Result);
                        }

                    }


                } else {
                    myAdapter = new TempDocumentDProcessAdapter(TempDocumentDProcess.this, new ArrayList<TempDocumentDModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                }

            } else {

                mainHelper.CallAlertMessage(TempDocumentDProcess.this, "Stok Kart Bulunamamıştır.");
                editTextSearchItem.requestFocus();
                editTextSearchItem.setText("");
            }

            if (progress != null) progress.dismiss();

        }, mainHelper);
        progress.show();
        t.getList("searchItemMethod", piList, ItemBarcodeModel.class);
    }

    public void UpdateTempDetail() {
        progress.show();
        final TempDocumentDModel tempSelected = selectedTempD;
        AsyncTask<Void, Void, ServiceResultModel<TempDocumentDModel>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<TempDocumentDModel>>() {
            @Override
            protected ServiceResultModel<TempDocumentDModel> doInBackground(Void... params) {
                ServiceResultModel<TempDocumentDModel> serviceResult = new ServiceResultModel<TempDocumentDModel>();
                // serviceResult.Result.DOCUMENT_M_ID = 0;
                try {
                    mainHelper.METHOD_NAME = "UpdateTempDetail";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    filter.id = documentMId;

                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempDModelJson");
                    pi.setValue(gson.create().toJson(selectedTempD));
                    pi.setType(String.class);
                    piList.add(pi);
                    String result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    selectedTempD = null;
                    GsonBuilder gson = new GsonBuilder();
                    ServiceResultModel<BaseIdModel> tmpModel = new ServiceResultModel<BaseIdModel>();

                    tmpModel = (ServiceResultModel<BaseIdModel>) gson.create().fromJson(result, tmpModel.getClass());
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        String valueJson = gson.create().toJson(tmpModel.Result);
                        TempDocumentDModel modelVal = gson.create().fromJson(valueJson, TempDocumentDModel.class);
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
            protected void onPostExecute(ServiceResultModel<TempDocumentDModel> result) {
                try {
                    if (result.Success) {
                        /*for (TempDocumentDModel item : detailItemList) {
                            if (item.DOCUMENT_D_ID == selectedTempD.DOCUMENT_D_ID) {
                                item.QTY_READ = qtyUpdate.toString();
                            }
                        }

                        myAdapter = new TempDocumentDProcessAdaUpdateTempDetailpter(TempDocumentDProcess.this, detailItemList);
                        listViewProcess.setAdapter(myAdapter);*/
                        dialog.cancel();
                        mainHelper.hideKeyboard(TempDocumentDProcess.this);
                        getDList();

                    } else {
                        selectedTempD = tempSelected;
                        mainHelper.CallAlertMessage(TempDocumentDProcess.this, result.ErrorMessage);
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

    public void insertOrUpdateTempD(final ArrayList<TempDocumentDModel> tempDList, final ArrayList<ItemBarcodeModel> searchItemList) {
        progress.show();
        AsyncTask<Void, Void, ServiceResultModel<ArrayList<TempDocumentDModel>>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<ArrayList<TempDocumentDModel>>>() {
            @Override
            protected ServiceResultModel<ArrayList<TempDocumentDModel>> doInBackground(Void... params) {
                ServiceResultModel<ArrayList<TempDocumentDModel>> serviceResult = new ServiceResultModel<ArrayList<TempDocumentDModel>>();

                try {
                    mainHelper.METHOD_NAME = "InsertUpdateTempDocumentDListWithTempD";
                    List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                    PropertyInfo pi = new PropertyInfo();
                    pi.setName("tokenJson");
                    pi.setValue(gson.create().toJson(token));
                    pi.setType(String.class);
                    piList.add(pi);
                    ListFilterModel filter = new ListFilterModel("");
                    if (MoreThanOrderQty) {
                        filter.more_than_order_qty = 1;
                    } else {
                        filter.more_than_order_qty = 0;
                    }
                    pi = new PropertyInfo();
                    pi.setName("filterJson");
                    pi.setValue(gson.create().toJson(filter));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempDocumentDListJson");
                    pi.setValue(gson.create().toJson(tempDList));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("searchItemListJson");
                    pi.setValue(gson.create().toJson(searchItemList));
                    pi.setType(String.class);
                    piList.add(pi);
                    int isDeleteCount = 0;
                    if (checkIsDelete.isChecked()) isDeleteCount = 1;
                    pi = new PropertyInfo();
                    pi.setName("isDelete");
                    pi.setValue(isDeleteCount);
                    pi.setType(String.class);
                    piList.add(pi);
                    int isAdd = 0;
                    if (isAddNewDetail) isAdd = 1;
                    pi = new PropertyInfo();
                    pi.setName("isAddDetail");
                    pi.setValue(isAdd);
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempDocumentMJson");
                    pi.setValue(gson.create().toJson(tempDocumentM));
                    pi.setType(String.class);
                    piList.add(pi);
                    pi = new PropertyInfo();
                    pi.setName("tempDocumentMId");
                    pi.setValue(gson.create().toJson(documentMId));
                    pi.setType(int.class);
                    piList.add(pi);
                    String result = "";

                    result = mainHelper.CallHttp(mainHelper.METHOD_NAME, piList);
                    GsonBuilder gson = new GsonBuilder();
                    gson.registerTypeAdapter(Date.class, new DateDeserializer());
                    ServiceResultModel<ArrayList<TempDocumentDModel>> tmpModel = new ServiceResultModel<ArrayList<TempDocumentDModel>>();
                    tmpModel = gson.create().fromJson(result, tmpModel.getClass());
                    serviceResult.Result = new ArrayList<TempDocumentDModel>();
                    if (tmpModel.Success == true) {
                        serviceResult.Success = true;
                        for (int i = 0; i < tmpModel.Result.size();
                             i++) {
                            String json = gson.create().toJson(tmpModel.Result.get(i));

                            TempDocumentDModel modelItem = gson.create().fromJson(json, TempDocumentDModel.class);
                            serviceResult.Result.add(modelItem);
                        }
                    } else {
                        serviceResult.Success = false;
                        serviceResult.ErrorMessage = tmpModel.ErrorMessage;
                    }

                    selectedTempD = null;

                } catch (Exception ex) {
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<ArrayList<TempDocumentDModel>> result) {
                try {
                    ArrayList<TempDocumentDModel> adapterItemList = new ArrayList<TempDocumentDModel>();
                    if (progress != null) progress.dismiss();
                    if (result.Success) {
                        detailItemList = result.Result;
                        myAdapter = new TempDocumentDProcessAdapter(TempDocumentDProcess.this, detailItemList);
                        listViewProcess.setAdapter(myAdapter);
                        mainHelper.hideKeyboard(TempDocumentDProcess.this);

                    } else {
                        mainHelper.CallAlertMessage(TempDocumentDProcess.this, result.ErrorMessage);
                    }
                } catch (Exception ex) {
                    mainHelper.CallAlertMessage(TempDocumentDProcess.this, ex.getMessage());
                    Log.e("so", ex.getMessage());
                    if (progress != null) progress.dismiss();
                }
            }
        };
        asyncTask.execute();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == 99) {//last screen finish
            if (data != null && data.getBooleanExtra("isFinish", false) == true) {
                mainHelper.CallAlertMessage(TempDocumentDProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
                Intent intent = new Intent();
                intent.putExtra("isFinish", true);
                setResult(99, intent);
                finish();
            }
        }
        if (requestCode == 3 && resultCode == 3) {
            if (data != null && !(data.getStringExtra("selectedBwhItem").toString().equals(""))) {
                BwhItemModel model = (BwhItemModel) gson.create().fromJson(data.getStringExtra("selectedBwhItem").toString(), BwhItemModel.class);
                if (model.ItemId > 0) {
//                    selectedItem = new ItemBarcodeModel(model.BhwItemId, model.ItemId, token.getWhouseId(), model.ItemCode,
//                            model.ItemName, model.UnitId, model.UnitName, model.ItemName, model.WhouseCode,
//                            0, model.Qty.toString(), model.Qty.toString(), model.ItemCode, 0,
//                            model.getAttribute1Id(), model.getAttribute1Code(), model.getAttribute2Id(), model.getAttribute2Code(), model.getAttribute3Id(), model.getAttribute3Code(),
//                            model.getQualityId(), model.getQualityCode(), model.getLotId(), model.getLotCode());

//                    ArrayList<ItemBarcodeModel> searchItemList = new ArrayList<>();
//                    searchItemList.add(selectedItem);
//                    insertOrUpdateTempD(detailItemList, searchItemList);
                    editTextSearchItem.setText(model.getItemCode());
                    searchItemMethod();
                    editTextSearchItem.requestFocus();
                }
            }
        }
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editTextSearchItem.setText(barkod);
                    searchItemMethod();
                }
            }
        }
        if (requestCode == 1002) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editTextSearchItem.setText(barkod);
                    searchLocation();
                }
            }
        }
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedLocation").toString().equals(""))) {
                locationModel = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedLocation").toString(), BranchWhouseModel.class);
                if (locationModel.WhouseId > 0) {
                    editLocationCode.setText(locationModel.WhouseCode);
                }
            }
        }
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
                    filter.id = documentMId;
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

                        Intent intent = new Intent();
                        intent.putExtra("isFinish", true);
                        setResult(99, intent);
                        finish();

                    } else {
                        mainHelper.CallAlertMessage(TempDocumentDProcess.this, result.ErrorMessage);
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

    public void addItemsOnProperties() {

        ListFilterModel filter = new ListFilterModel("");
        if (selectedTempD != null) {
            filter.item_id = selectedTempD.getITEM_ID();
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<ItemAttModel> queryHelper = new QueryHelper<ItemAttModel>(new OnCustomQueryEventListener<ItemAttModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ItemAttModel>> result) {
                ArrayList<ItemAttModel> resultItemAttList = null;
                if (result != null) {
                    if (result.Success) {
                        resultItemAttList = result.Result;
                    } else {
                        ScreenHelper.showAlert(TempDocumentDProcess.this, "Sunucu hatası:" + result.ErrorMessage, "Upps!");
                        return;
                    }
                } else {
                    return;
                }

                int att1Index = -1, att2Index = -1, att3Index = -1;
                ArrayList<ItemAttModel> itemAttList1 = new ArrayList<>();
                ArrayList<ItemAttModel> itemAttList2 = new ArrayList<>();
                ArrayList<ItemAttModel> itemAttList3 = new ArrayList<>();
                itemAttList1.add(new ItemAttModel(0, "", "", 0));
                itemAttList2.add(new ItemAttModel(0, "", "", 0));
                itemAttList3.add(new ItemAttModel(0, "", "", 0));

                for (int i = 0; i < resultItemAttList.size(); i++) {
                    ItemAttModel attModel = resultItemAttList.get(i);
                    if (attModel.getATTRIBUTE_GRP() == 1) {
                        itemAttList1.add(attModel);
                        if (attModel.getITEM_ATTRIBUTE_ID() == selectedTempD.getATTRIBUTE1_ID()) {
                            att1Index = itemAttList1.size() - 1;
                        }
                    } else if (attModel.getATTRIBUTE_GRP() == 2) {
                        itemAttList2.add(attModel);
                        if (attModel.getITEM_ATTRIBUTE_ID() == selectedTempD.getATTRIBUTE2_ID()) {
                            att2Index = itemAttList2.size() - 1;
                        }
                    } else if (attModel.getATTRIBUTE_GRP() == 3) {
                        itemAttList3.add(attModel);
                        if (attModel.getITEM_ATTRIBUTE_ID() == selectedTempD.getATTRIBUTE3_ID()) {
                            att3Index = itemAttList3.size() - 1;
                        }
                    }
                }
                itemProperty1.setAdapter(new ItemAttributeAdapter(TempDocumentDProcess.this, itemAttList1));
                itemProperty1.setSelection(att1Index);
                itemProperty2.setAdapter(new ItemAttributeAdapter(TempDocumentDProcess.this, itemAttList2));
                itemProperty2.setSelection(att2Index);
                itemProperty3.setAdapter(new ItemAttributeAdapter(TempDocumentDProcess.this, itemAttList3));
                itemProperty3.setSelection(att3Index);

            }
        }, mainHelper);

        queryHelper.getList("GetItemsATT", piList, ItemAttModel.class);
    }

    public void addItemsOnQuality() {

        ListFilterModel filter = new ListFilterModel("");
        if (selectedTempD != null) {
            filter.item_id = selectedTempD.getITEM_ID();
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<ItemQualityModel> queryHelper = new QueryHelper<ItemQualityModel>(new OnCustomQueryEventListener<ItemQualityModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ItemQualityModel>> result) {

                int qualityIndex = -1;
                ArrayList<ItemQualityModel> itemQualityList = new ArrayList<ItemQualityModel>();
                itemQualityList.add(new ItemQualityModel(0, "", "", ""));
                if (result != null) {
                    if (result.Success && result.Result != null) {
                        for (int i = 0; i < result.Result.size(); i++) {
                            ItemQualityModel quality = result.Result.get(i);
                            itemQualityList.add(quality);
                            if (selectedTempD.getQUALITY_ID() == quality.getQUALITY_ID() || (selectedItem != null && selectedItem.getQUALITY_ID() == quality.getQUALITY_ID())) {
                                qualityIndex = itemQualityList.size() - 1;
                            }
                        }
                    } else {
                        ScreenHelper.showAlert(TempDocumentDProcess.this, "Sunucu hatası:" + result.ErrorMessage, "Upps!");
                        return;
                    }
                } else {
                    return;
                }

                ItemQualityAdapter spinnerArrayAdapter1 = new ItemQualityAdapter(TempDocumentDProcess.this, itemQualityList);
                itemQuality.setAdapter(spinnerArrayAdapter1);
                itemQuality.setSelection(qualityIndex);
            }
        }, mainHelper);


        queryHelper.getList("GetItemsQuality", piList, ItemQualityModel.class);

    }

    public void addItemsOnLot() {

        ItemLotFilterModel filter = new ItemLotFilterModel();
        if (selectedTempD != null) {
            filter.ITEM_ID = selectedTempD.getITEM_ID();
        }

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<ItemLotModel> queryHelper = new QueryHelper<ItemLotModel>(new OnCustomQueryEventListener<ItemLotModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ItemLotModel>> result) {
                int lotIndex = -1;
                ArrayList<ItemLotModel> itemLotList = new ArrayList<>();
                itemLotList.add(new ItemLotModel());
                if (result != null) {
                    if (result.Success) {
                        for (int i = 0; i < result.Result.size(); i++) {
                            ItemLotModel lot = result.Result.get(i);
                            itemLotList.add(lot);
                            if (selectedTempD.getLOT_ID() == lot.getLOT_ID() || (selectedItem != null && selectedItem.LOT_ID == lot.getLOT_ID())) {
                                lotIndex = itemLotList.size() - 1;
                            }
                        }
                    } else {
                        ScreenHelper.showAlert(TempDocumentDProcess.this, "Sunucu hatası:" + result.ErrorMessage, "Upps!");
                        return;
                    }
                } else {
                    return;
                }

                //toro parti acilacak
                /*ItemLotAdapter spinnerArrayAdapter = new ItemLotAdapter(TempDocumentDProcess.this, itemLotList);
                itemLot.setAdapter(spinnerArrayAdapter);
                itemLot.setSelection(lotIndex);*/

            }
        }, mainHelper);


        queryHelper.getList("GetItemsLot", piList, ItemLotModel.class);

    }

    private void searchLocation() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editLocationCode.getText().toString());
        pi = new PropertyInfo();
        filter.filterId = 1;
        filter.branch_id = token.getBranchId();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<BranchWhouseModel> queryHelper = new QueryHelper<BranchWhouseModel>(new OnCustomQueryEventListener<BranchWhouseModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<BranchWhouseModel>> result) {
                SelectBranchWhouseAdapter myAdapter;
                if (result != null) {
                    if (result.Success && result.Result != null && result.Result.size() > 0) {
                        locationModel = result.Result.get(0);
                        editLocationCode.setText(locationModel.WhouseCode);
                    }
                } else {
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                if (progress != null) progress.dismiss();
                editLocationCode.requestFocus();
                mainHelper.hideKeyboard(TempDocumentDProcess.this);
            }
        }, mainHelper);
        progress.show();
        queryHelper.getList("GetBranchWhouseList", piList, BranchWhouseModel.class);
    }
}
