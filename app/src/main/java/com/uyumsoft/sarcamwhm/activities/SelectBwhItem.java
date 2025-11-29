package com.uyumsoft.sarcamwhm.activities;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.ItemAttributeAdapter;
import com.uyumsoft.sarcamwhm.adapters.ItemLotAdapter;
import com.uyumsoft.sarcamwhm.adapters.ItemQualityAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBwhItemAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.StaticConfig;
import com.uyumsoft.sarcamwhm.models.ItemAttModel;
import com.uyumsoft.sarcamwhm.models.ItemLotFilterModel;
import com.uyumsoft.sarcamwhm.models.ItemLotModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.BwhItemModel;
import com.uyumsoft.sarcamwhm.models.ItemQualityModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectBwhItem extends AppCompatActivity {
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    Dialog dialogItemProcess;
    MobileToken token;
    private BwhItemModel selectedBwhItem = null;

    private EditText tempDProcessEditText,editLotCode;
    private Spinner itemProperty1, itemProperty2, itemProperty3, itemQuality, itemLot;

    List<BwhItemModel> selectList;

    List<ItemQualityModel> resultItemQualityList;

    List<ItemLotModel> resultItemLotList;

    ListView listViewBwhItem;
    EditText editBwhItemSearch;
    Button btnBwhItemSearch;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    editBwhItemSearch.setText(barkod);
                    getList();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_bwh_item);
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
        listViewBwhItem = findViewById(R.id.listViewBwhItem);
        editBwhItemSearch = findViewById(R.id.editBwhItemSearch);
        editBwhItemSearch.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on key press
                    getList();
                    return true;
                }
                return false;
            }
        });
        btnBwhItemSearch = findViewById(R.id.btnBwhItemSearch);
        btnBwhItemSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewBwhItem.setClickable(true);
        listViewBwhItem.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {

                //do not touch

                /*final BwhItemModel model = selectList.get(position);

                Intent data = new Intent();
                data.putExtra("selectedBwhItem",new Gson().toJson(model));
                setResult(3,data);*/

                //do not touch
                //Diğer ekranda secim oldugu icin burasi kaldirildi h.c
                selectedBwhItem = selectList.get(position);

                Intent data = new Intent();
                data.putExtra("selectedBwhItem", new Gson().toJson(selectedBwhItem));
                setResult(3, data);

                finish();

                /*dialogItemProcess = new Dialog(SelectBwhItem.this);
                dialogItemProcess.setTitle("Stok Bilgisi");
                dialogItemProcess.setContentView(R.layout.dialog_item_process);
                Button cancelBtn = dialogItemProcess.findViewById(R.id.btnTempDCancel);
                Button enterBtn = dialogItemProcess.findViewById(R.id.btnTempDEnter);

                tempDProcessEditText = (EditText) dialogItemProcess.findViewById(R.id.tempDProcessEditText);
                itemProperty1 = (Spinner) dialogItemProcess.findViewById(R.id.tempDProcessDialogSpinner2);
                itemProperty2 = (Spinner) dialogItemProcess.findViewById(R.id.tempDProcessDialogSpinner3);
                itemProperty3 = (Spinner) dialogItemProcess.findViewById(R.id.tempDProcessDialogSpinner4);
                itemQuality = (Spinner) dialogItemProcess.findViewById(R.id.tempDProcessDialogSpinner5);
                itemLot = (Spinner) dialogItemProcess.findViewById(R.id.tempDProcessDialogSpinner6);
                editLotCode = dialogItemProcess.findViewById(R.id.editLotCode_dialog_item_process);

                if (StaticConfig.getUseItemProperty()) {
                    addItemsOnProperties();
                } else {
                    ((LinearLayout) dialogItemProcess.findViewById(R.id.tempDProcessDialogLayout2)).setVisibility(View.GONE);
                    ((LinearLayout) dialogItemProcess.findViewById(R.id.tempDProcessDialogLayout3)).setVisibility(View.GONE);
                    ((LinearLayout) dialogItemProcess.findViewById(R.id.tempDProcessDialogLayout4)).setVisibility(View.GONE);
                }

                if (StaticConfig.getUseItemQuality()) {
                    addItemsOnQuality();
                } else {
                    ((LinearLayout) dialogItemProcess.findViewById(R.id.tempDProcessDialogLayout5)).setVisibility(View.GONE);
                }

                if (StaticConfig.getUseItemLot()) {
                    addItemsOnLot();
                } else {
                    ((LinearLayout) dialogItemProcess.findViewById(R.id.tempDProcessDialogLayout6)).setVisibility(View.GONE);
                }


                cancelBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialogItemProcess.dismiss();
                    }
                });

                enterBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {// incele stok secim
                        enterAttributes();
                    }
                });

                dialogItemProcess.show();*/

                //Window window = dialogItemProcess.getWindow();
                //window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

                // finish();


            }
        });

        ((Button)findViewById(R.id.btnBarcodeItem)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*ScannedListener.setScannedListener(new IScannedListener() {
                    @Override
                    public void onScanned(Barcode barcode) {
                        if (barcode != null) {
                            editBwhItemSearch.setText(barcode.rawValue);
                            getList();
                        }
                    }
                });*/
                Intent launchIntent = BarcodeReaderActivity.getLaunchIntent(SelectBwhItem.this, true, false);
                startActivityForResult(launchIntent, BarcodeReaderActivity.BARCODE_READER_ACTIVITY_REQUEST);
            }
        });
    }

    public void getList() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.searchText = editBwhItemSearch.getText().toString();
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        System.out.println("SSSS: " + filter.item_id);
        QueryHelper<BwhItemModel> t = new QueryHelper<BwhItemModel>(new OnCustomQueryEventListener<BwhItemModel>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<BwhItemModel>> result) {
                SelectBwhItemAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        selectList = result.Result;
                        myAdapter = new SelectBwhItemAdapter(SelectBwhItem.this, result.Result);
                    } else {
                        myAdapter = new SelectBwhItemAdapter(SelectBwhItem.this, new ArrayList<BwhItemModel>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new SelectBwhItemAdapter(SelectBwhItem.this, new ArrayList<BwhItemModel>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewBwhItem.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editBwhItemSearch.requestFocus();
                mainHelper.hideKeyboard(SelectBwhItem.this);
            }
        }, mainHelper);
        progress.show();
        t.getList("GetBwhItemList", piList, BwhItemModel.class);
    }

    public void addItemsOnProperties() {

        ListFilterModel filter = new ListFilterModel("");
        filter.searchText = editBwhItemSearch.getText().toString();
        if (selectedBwhItem != null) {
            filter.item_id = selectedBwhItem.getItemId();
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
                        ScreenHelper.showAlert(SelectBwhItem.this, "Sunucu hatası:" + result.ErrorMessage, "Upps!");
                        return;
                    }
                } else {
                    return;
                }

                ArrayList<ItemAttModel> itemAttList1 = new ArrayList<>();
                itemAttList1.add(new ItemAttModel(0, "", "", 0));
                ArrayList<ItemAttModel> itemAttList2 = new ArrayList<>();
                itemAttList2.add(new ItemAttModel(0, "", "", 0));
                ArrayList<ItemAttModel> itemAttList3 = new ArrayList<>();
                itemAttList3.add(new ItemAttModel(0, "", "", 0));

                for (int i = 0; i < resultItemAttList.size(); i++) {
                    if (resultItemAttList.get(i).getATTRIBUTE_GRP() == 1) {
                        itemAttList1.add(resultItemAttList.get(i));
                    } else if (resultItemAttList.get(i).getATTRIBUTE_GRP() == 2) {
                        itemAttList2.add(resultItemAttList.get(i));
                    } else if (resultItemAttList.get(i).getATTRIBUTE_GRP() == 3) {
                        itemAttList3.add(resultItemAttList.get(i));
                    }
                }
                itemProperty1.setAdapter(new ItemAttributeAdapter(SelectBwhItem.this, itemAttList1));
                itemProperty2.setAdapter(new ItemAttributeAdapter(SelectBwhItem.this, itemAttList2));
                itemProperty3.setAdapter(new ItemAttributeAdapter(SelectBwhItem.this, itemAttList3));

            }
        }, mainHelper);

        queryHelper.getList("GetItemsATT", piList, ItemAttModel.class);
    }

    public void addItemsOnQuality() {

        ListFilterModel filter = new ListFilterModel("");
        filter.searchText = editBwhItemSearch.getText().toString();
        if (selectedBwhItem != null) {
            filter.item_id = selectedBwhItem.getItemId();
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

                ArrayList<ItemQualityModel> itemQualityList = new ArrayList<ItemQualityModel>();
                itemQualityList.add(new ItemQualityModel(0, "", "", ""));
                if (result != null) {
                    if (result.Success && result.Result != null) {
                        itemQualityList.addAll(result.Result);
                    } else {
                        ScreenHelper.showAlert(SelectBwhItem.this, "Sunucu hatası:" + result.ErrorMessage, "Upps!");
                        return;
                    }
                } else {
                    return;
                }

                ItemQualityAdapter spinnerArrayAdapter1 = new ItemQualityAdapter(SelectBwhItem.this, itemQualityList);
                itemQuality.setAdapter(spinnerArrayAdapter1);
            }
        }, mainHelper);


        queryHelper.getList("GetItemsQuality", piList, ItemQualityModel.class);

    }

    public void addItemsOnLot() {

        ItemLotFilterModel filter = new ItemLotFilterModel();
        if (selectedBwhItem != null) {
            filter.ITEM_ID = selectedBwhItem.getItemId();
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
                ArrayList<ItemLotModel> itemLotList = new ArrayList<>();
                itemLotList.add(new ItemLotModel());
                if (result != null) {
                    if (result.Success && result.Result != null) {
                        itemLotList.addAll(result.Result);
                    } else {
                        ScreenHelper.showAlert(SelectBwhItem.this, "Sunucu hatası:" + result.ErrorMessage, "Upps!");
                        return;
                    }
                } else {
                    return;
                }

                ItemLotAdapter spinnerArrayAdapter = new ItemLotAdapter(SelectBwhItem.this, itemLotList);
                itemLot.setAdapter(spinnerArrayAdapter);

            }
        }, mainHelper);


        queryHelper.getList("GetItemsLot", piList, ItemLotModel.class);

    }

    void enterAttributes() {

        if (this.selectedBwhItem == null) {
            ScreenHelper.showAlert(SelectBwhItem.this, "Seçilen stok bilgisinde hata var!", "Upps!");
            return;
        }

        if (tempDProcessEditText.getText() == null || tempDProcessEditText.getText().toString().equalsIgnoreCase("")) {
            ScreenHelper.showAlert(SelectBwhItem.this, "Miktar girilmedi!", "Upps!");
            return;
        }

        if (itemProperty1.getSelectedItem() != null && itemProperty1.getSelectedItemPosition() > 0) {
            ItemAttModel ozellik = (ItemAttModel) itemProperty1.getSelectedItem();
            this.selectedBwhItem.setAttribute1Id(ozellik.getITEM_ATTRIBUTE_ID());
            this.selectedBwhItem.setAttribute1Code(ozellik.getITEM_ATTRIBUTE_CODE());
        }
        if (itemProperty2.getSelectedItem() != null && itemProperty2.getSelectedItemPosition() > 0) {
            ItemAttModel ozellik = (ItemAttModel) itemProperty2.getSelectedItem();
            this.selectedBwhItem.setAttribute2Id(ozellik.getITEM_ATTRIBUTE_ID());
            this.selectedBwhItem.setAttribute2Code(ozellik.getITEM_ATTRIBUTE_CODE());
        }
        if (itemProperty3.getSelectedItem() != null && itemProperty3.getSelectedItemPosition() > 0) {
            ItemAttModel ozellik = (ItemAttModel) itemProperty3.getSelectedItem();
            this.selectedBwhItem.setAttribute3Id(ozellik.getITEM_ATTRIBUTE_ID());
            this.selectedBwhItem.setAttribute3Code(ozellik.getITEM_ATTRIBUTE_CODE());
        }
        if (itemQuality.getSelectedItem() != null && itemQuality.getSelectedItemPosition() > 0) {
            ItemQualityModel kaliteKod = (ItemQualityModel) itemQuality.getSelectedItem();
            this.selectedBwhItem.setQualityId(kaliteKod.getQUALITY_ID());
            this.selectedBwhItem.setQualityCode(kaliteKod.getQUALITY_CODE());
        }
        if (itemLot.getSelectedItem() != null && itemLot.getSelectedItemPosition() > 0) {
            ItemLotModel partiKod = (ItemLotModel) itemLot.getSelectedItem();
            this.selectedBwhItem.setLotId(partiKod.getLOT_ID());
            this.selectedBwhItem.setLotCode(partiKod.getLOT_CODE());
        }
        else {
            this.selectedBwhItem.setLotCode(editLotCode.getText().toString());
        }

        this.selectedBwhItem.setQty(Float.parseFloat(tempDProcessEditText.getText().toString()));

        Intent data = new Intent();
        data.putExtra("selectedBwhItem", new Gson().toJson(this.selectedBwhItem));
        setResult(3, data);

        finish();

    }

}

