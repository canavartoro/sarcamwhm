package com.uyumsoft.sarcamwhm.activities.packageconsignment;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.notbytes.barcode_reader.BarcodeReaderActivity;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.paketdetay.PackageViewAdapter;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.ui.sevk.OrderInfoAdapter;
import com.uyumsoft.sarcamwhm.adapters.PackageItemInfAdapter;
import com.uyumsoft.sarcamwhm.dialogs.DialogIrsaliye;
import com.uyumsoft.sarcamwhm.enums.SourceApplication;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.helper.StringHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnRequestEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.OrderInfo;
import com.uyumsoft.sarcamwhm.models.OutPacKageD;
import com.uyumsoft.sarcamwhm.models.OutPacKageDBomItem;
import com.uyumsoft.sarcamwhm.models.OutPacKageDInf;
import com.uyumsoft.sarcamwhm.models.PackageCreateOrderShippingOrderOut;
import com.uyumsoft.sarcamwhm.models.PackageCreateOrderShippingPackageDetailOut;
import com.uyumsoft.sarcamwhm.models.PackageCreateOrderShippingPackageOut;
import com.uyumsoft.sarcamwhm.models.PackageInfo;
import com.uyumsoft.sarcamwhm.models.PackageItemInf;
import com.uyumsoft.sarcamwhm.models.PackageTempAddItemInModel;
import com.uyumsoft.sarcamwhm.models.ReferralDetailInfo;
import com.uyumsoft.sarcamwhm.models.SelectModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.GetPackageMInfoParam;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.PackageCreateOrderShippingParam;
import com.uyumsoft.sarcamwhm.rest.PackageTempAddItemInParam;
import com.uyumsoft.sarcamwhm.rest.PackageTempAddItemParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PackageConsignmentActivity extends AppCompatActivity {

    GsonBuilder gson = null;
    MainHelper mainHelper = null;
    UserModel currentUser;
    BranchWhouseModel whouseModel;
    CoEntityModel selectedCoEntity;
    DoctraModel selectedDoctra;
    BranchWhouseModel selectedBranchWhouse;
    MobileToken token;
    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    ProgressDialog progress;
    private OutPacKageDInf outPacKageDInf;

    private EditText Tx_ReadLocationId, Tx_ReadLocationCode, Tx_Note1, TxOrderNo, Tx_Barcode, Tx_Miktar, tx_SerialNo;
    private TextView lbSelectOrderInfo, lbSelectPackageInfo;
    private ListView gridPackage, gridOrder, gridPackageItem;

    private CheckBox Chk_Delete;

    private ArrayList<PackageInfo> ReadPackages = null;
    private ArrayList<OrderInfo> DtOrder = null;
    private ArrayList<OrderInfo> DtOrderQtyControl = null;
    private ArrayList<PackageItemInf> DtPackageItems = null;
    private ArrayList<PackageItemInf> DtPackageItemShow = null;
    private ArrayList<PackageItemInf> DtPackageShow = null;

    private ArrayList<String> ReferralOrderDIds = null;
    private ArrayList<String> ReferralOrderCodes = null;

    boolean _KarmaPaketIzinVar, _SadeceSipariseAitPaketler, _MusteriKontrol, pReadLocationUsed, _SelectedWareHouseIsLocationTrack, _Print = false;
    String _BarcodeBitisKarakter;
    int pReadLocationId = 0;
    int pSourceApp = 143;
    int showLineNo = -1;
    int pTempCoDocTraIdWaybill = 0;
    String pTempCoDocTraCodeWaybill = "";


    int _OrderMId = 0; //sipariş Master Id
    int _OrderDId = 0; //Sipariş Detay  Id
    //int pSourceApp2 = 212; //SourceApplication.Ambalaj
    //bool _Print = false;
    //string _PrinterName = string.Empty;

    int _PersonId = 0;
    String _PersonCode = "";

    int _NakliyeSekliId = 0, _NakliyeKoduId = 0, _IrsaliyeKoduId = 0;
    Date _IrsaliyeTarihi = null;
    String _IrsaliyeNo = "", _IrsaliyeSeri = "", _IrsaliyeSiraNo = "",
            _Irsaliye_Note1 = "",
            _Irsaliye_Note2 = "",
            _Irsaliye_Note3 = "";

    int _VehicleId = 0; //ARaç Kodu
    String _LicencePlate = ""; //Plaka
    String _DriverName = ""; // Ad
    String _DriverFamilyName = ""; //Soyad
    String _DriverIdentifyNo = ""; //Tckn
    String _DriverGsmNo = ""; //gsm
    String _TransportEquipment = ""; //Dorse Plaka
    String _ShippingDesc1 = ""; //Açıklama

    Boolean _IsTransfer = false; //İrsaliye transfer mi
    int _AgainstWhouseId = 0; //İrsaliye transfer ise hedef depo

    private OnRequestEventListener requestListener = null;
    public OnRequestEventListener entityRequestListener = null;

    private static PackageConsignmentActivity activity = null;

    public static PackageConsignmentActivity getInstance() {
        return activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_consignment);
        BottomNavigationView navView = findViewById(R.id.nav_view);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();

        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }
        if (mainPreferences.getString("branchWhouse", "") != null) {
            whouseModel = new Gson().fromJson(mainPreferences.getString("branchWhouse", ""), BranchWhouseModel.class);
            if (whouseModel != null && whouseModel.getWhouseId() > 0) {
                token.setWhouseId(whouseModel.WhouseId);
            }
        }

        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_package_consignment_sevk,
                R.id.navigation_package_consignment_paketdetay,
                R.id.navigation_package_consignment_paketstok,
                R.id.navigation_package_consignment_paketcoz)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_package_consignment);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController((BottomNavigationView) findViewById(R.id.nav_view), navController);

        _KarmaPaketIzinVar = getBooleanParam("Frm_PaletSevk-KARMA_PALET");
        _MusteriKontrol = getBooleanParam("AllPage-MUSTERI_KONTROL");
        _BarcodeBitisKarakter = getStringParam("AllPage-BARKOD_BITIS_KARAKTERI");
        _SadeceSipariseAitPaketler = getBooleanParam("Frm_PaletSevk-SADECE_SIPARISE_AIT_PAKETLER");

        if (_SelectedWareHouseIsLocationTrack && !_KarmaPaketIzinVar && getBooleanParam("Frm_PaletSevk-OKUTMA_SIRASINDA_RAF_KULLAN"))
            pReadLocationUsed = true;

        activity = this;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        if (requestCode == 1 && resultCode == 1) {
            if (data != null && !(data.getStringExtra("selectedCoEntity").toString().equals(""))) {
                selectedCoEntity = (CoEntityModel) getGson().create().fromJson(data.getStringExtra("selectedCoEntity").toString(), CoEntityModel.class);
                if (entityRequestListener != null) {
                    ServiceResultModel serviceResult = new ServiceResultModel<CoEntityModel>();
                    serviceResult.Result = selectedCoEntity;
                    entityRequestListener.onResult(serviceResult);
                }
            }
        }
        if (requestCode == 2 && resultCode == 2) {
            if (data != null && !(data.getStringExtra("selectedDoctra").toString().equals(""))) {
                selectedDoctra = (DoctraModel) getGson().create().fromJson(data.getStringExtra("selectedDoctra").toString(), DoctraModel.class);
                if (requestListener != null) {
                    ServiceResultModel<SelectModel> serviceResult = new ServiceResultModel<SelectModel>();
                    SelectModel selectModel = new SelectModel(selectedDoctra.getDOC_TRA_ID(), selectedDoctra.getDOC_TRA_CODE(), selectedDoctra.getDOC_TRA_NAME(), 0);
                    serviceResult.Result = selectModel;
                    requestListener.onResult(serviceResult);
                }
            }
        }
        if (requestCode == 6 && resultCode == 6) {
            if (data != null && !(data.getStringExtra("selectedBranchWhouse").toString().equals(""))) {
                selectedBranchWhouse = (BranchWhouseModel) getGson().create().fromJson(data.getStringExtra("selectedBranchWhouse").toString(), BranchWhouseModel.class);
                if (requestListener != null) {
                    ServiceResultModel<SelectModel> serviceResult = new ServiceResultModel<SelectModel>();
                    SelectModel selectModel = new SelectModel(selectedBranchWhouse.getWhouseId(), selectedBranchWhouse.getWhouseCode(), selectedBranchWhouse.getWhouseName(), 1);
                    serviceResult.Result = selectModel;
                    requestListener.onResult(serviceResult);
                }
            }
        }
        if (requestCode == 1209) {
            if (data != null) {
                String barkod = data.getStringExtra(BarcodeReaderActivity.KEY_CAPTURED_RAW_BARCODE);
                if (barkod != null) {
                    getTx_Barcode().setText(barkod);
                    ProccesDataBarcode(barkod);
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    public GsonBuilder getGson() {
        if (gson == null) gson = new GsonBuilder();
        return gson;
    }

    public MainHelper getMainHelper() {
        if (mainHelper == null) mainHelper = new MainHelper();
        return mainHelper;
    }

    public UserModel getCurrentUser() {
        return currentUser;
    }

    public MobileToken getToken() {
        return token;
    }

    public BranchWhouseModel getWhouseModel() {
        return whouseModel;
    }

    public CoEntityModel getSelectedCoEntity() {
        return selectedCoEntity;
    }

    public ProgressDialog getProgress(Boolean isShows) {
        if (progress == null && isShows) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    public SharedPreferences getPreferences() {
        return mainPreferences;
    }

    public String getStringParam(String paramName) {
        return getPreferences().getString(paramName, "");
    }

    public Boolean getReadLocationUsed() {
        return pReadLocationUsed;
    }

    public Boolean getKarmaPaketIzinVar() {
        return _KarmaPaketIzinVar;
    }

    public void setOutPacKageDInf(OutPacKageDInf pacKageDInf) {
        outPacKageDInf = pacKageDInf;
        if (pacKageDInf != null) {
            if (DtOrder == null)
                DtOrder = new ArrayList<>();
            if (ReadPackages == null)
                ReadPackages = new ArrayList<>();
            if (DtOrderQtyControl == null)
                DtOrderQtyControl = new ArrayList<>();

            if (pacKageDInf.TempValues != null) {
                for (OutPacKageD item : pacKageDInf.TempValues) {
                    addPackageRow(item, true, "", "", 1d);
                }
            }

            if (pacKageDInf.TempValuesBarkod != null) {
                for (OutPacKageD item : pacKageDInf.TempValuesBarkod) {
                    addPackageRow(item, true, "", "", item.getMultiplierBarcodeQty());
                }
            }

            if (pacKageDInf.TempValuesSeri != null) {
                for (OutPacKageD item : pacKageDInf.TempValuesSeri) {
                    addPackageRow(item, true, item.getBarcode(), item.getSerialNo(), 1d);
                }
            }

            showLineNo = -1;
        }
    }

    private void reFreshSerialGrid() {
        this.DtPackageShow.clear();
        for (PackageInfo dr : ReadPackages) {

            int readLineNo = dr.getLINE_NO();
            if (showLineNo == -1) {
                showLineNo = readLineNo;
            }
            if (readLineNo == showLineNo || _KarmaPaketIzinVar) {
                DtPackageShow.add(dr.cloneToPackageItem());
            }
        }
        if (!_KarmaPaketIzinVar) {
            if (showLineNo < 0)
                lbSelectOrderInfo.setText("");

            else {
                lbSelectOrderInfo.setText(String.format("%1$s Satır Ambalajları", showLineNo));
            }
        } else {
            lbSelectOrderInfo.setText("Karma Palet Ambalaj Bilgileri");

        }

        PackageViewAdapter adapter = new PackageViewAdapter(PackageConsignmentActivity.this, DtPackageShow);
        gridPackage.setAdapter(adapter);
    }



    private void SetOrderDataGrid() {
        try {
            Update_ReadLocationId(0);

            _Print = false;
            Tx_Note1.setText("");
            DtOrder.clear();
            ReadPackages.clear();
            DtPackageItems.clear();

            if (this.ReferralOrderDIds.size() > 0) {
                final int LineNo = 10;
                int ixindexOrderM = 0;
                for (String orderMIdstring : ReferralOrderDIds) {

                    final int OrderMIdRead = Integer.parseInt(orderMIdstring);
                    final String ReferralOrderCode = ReferralOrderCodes.get(ixindexOrderM);
                    ixindexOrderM++;
                    //int indexOrderM=ReferralOrderDIds.Ind

                    getProgress(true).show();

                    SelectParam param = new SelectParam();
                    param.setAction("GetReferralOrdersDetailMethod");
                    param.setToken(token);
                    param.setDepotId(whouseModel.WhouseId);
                    param.setInfoId(OrderMIdRead);

                    restClient.getInstance().execute(param, new RestCallback() {

                        @Override
                        public void onFailure(final Exception e) {
                            if (progress != null) progress.dismiss();
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Sunucu hatasi! " + e.getMessage());
                                }
                            });
                        }

                        @Override
                        public void onResponse(Object jsonresult) {
                            final JsonResult<List<ReferralDetailInfo>> result = (JsonResult<List<ReferralDetailInfo>>) jsonresult;

                            runOnUiThread(new Runnable() {

                                @Override
                                public void run() {

                                    if (progress != null) progress.dismiss();

                                    if (result != null && result.getStatus()) {
                                        Double pFazlaYuzdeliKalanMiktar = 0.0;
                                        int line = 10;
                                        for (ReferralDetailInfo _DtList : result.getValues()) {
                                            OrderInfo Dr = new OrderInfo();
                                            Dr.setLINE_NO(line);
                                            Dr.setITEM_CODE(_DtList.getItemCode());
                                            Dr.setITEM_NAME(_DtList.getItemName());
                                            Dr.setITEM_ID(_DtList.getItemId());
                                            Dr.setWAREHOUSE_CODE(_DtList.getWhouseCode());
                                            Dr.setWAREHOUSE_ID(_DtList.getWhouseId());
                                            Dr.setQTY(_DtList.getQtyRemainder());
                                            Dr.setREAD_QTY(0.0);
                                            Dr.setSALES_TOLERANCE_MAX_SO(_DtList.getSalesToleranceMaxSo());//Fazla Sevk Yüzdesi.

                                            pFazlaYuzdeliKalanMiktar = (_DtList.getQtyShipping() + ((_DtList.getQtyShipping() * _DtList.getSalesToleranceMaxSo() / 100) * _DtList.getUnitFactor())) - _DtList.getQtyReferral();

                                            Dr.setQTY_MAX_SO(pFazlaYuzdeliKalanMiktar); //Miktar + Fazla Sevk Miktarı (Miktar 10 ise ve % 10 ise; 12 olur ; Gönderim 3 var ise 9)

                                            Dr.setNOTE1(_DtList.getNote1());

                                            Dr.setQUALITY_CODE(_DtList.getQualityCode());
                                            Dr.setQUALITY_ID(_DtList.getQualityId());

                                            Dr.setLOT_CODE(_DtList.getLotCode());
                                            Dr.setLOT_ID(_DtList.getLotId());

                                            Dr.setCOLOR_CODE(_DtList.getColorCode());
                                            Dr.setCOLOR_ID(_DtList.getColorId());

                                            Dr.setITEM_ATTRIBUTE1_CODE(_DtList.getItemAttribute1Code());
                                            Dr.setITEM_ATTRIBUTE1_ID(_DtList.getItemAttribute1Id());

                                            Dr.setITEM_ATTRIBUTE2_CODE(_DtList.getItemAttribute2Code());
                                            Dr.setITEM_ATTRIBUTE2_ID(_DtList.getItemAttribute2Id());

                                            Dr.setITEM_ATTRIBUTE3_CODE(_DtList.getItemAttribute3Code());
                                            Dr.setITEM_ATTRIBUTE3_ID(_DtList.getItemAttribute3Id());


                                            Dr.setQTY_FREE_PRM(0.0);
                                            Dr.setFREE_PRM_CODE("");
                                            Dr.setFREE_PRMM_ID(0);
                                            Dr.setREFERRAL_DTL_ID(_DtList.getReferralDetailId());
                                            Dr.setSOURCE_D_ID(_DtList.getSourceDId());
                                            Dr.setSOURCE_M_ID(OrderMIdRead);
                                            Dr.setREFEREL_ORDER_CODE(ReferralOrderCode);
                                            Dr.setLINE_TYPE(_DtList.getLinetype());
                                            Dr.setCREATE_WAYBILL(false);

                                            Dr.setINCOTERMS_NAME(_DtList.getIncotermsName()); //Teslim Şekli
                                            Dr.setPAYMENT_METHOD_DESC(_DtList.getPaymentMethodDesc()); //Ödeme Şekli
                                            Dr.setITEM_ADDSTRING01(_DtList.getItemAddString01()); //Ödeme Şekli
                                            Dr.setIS_SERIALTRACK(_DtList.getIsserialTrack()); //Seri Takibi

                                            line += 10;

                                            DtOrder.add(Dr);

                                            if (_DtList.getTempCoDocTraIdWaybill() > 0) {
                                                pTempCoDocTraIdWaybill = _DtList.getTempCoDocTraIdWaybill();
                                                pTempCoDocTraCodeWaybill = _DtList.getTempCoDocTraCodeWaybill();
                                            }
                                        }

                                        OrderInfoAdapter adapter1 = new OrderInfoAdapter(PackageConsignmentActivity.this, DtOrder);
                                        gridOrder.setAdapter(adapter1);

                                        ArrayList<PackageItemInf> recordList = new ArrayList<>();

                                        if (gridPackage != null) {
                                            PackageItemInfAdapter adapter2 = new PackageItemInfAdapter(PackageConsignmentActivity.this, recordList);
                                            gridPackage.setAdapter(adapter2);
                                        }

                                        if (gridPackageItem != null) {
                                            PackageItemInfAdapter adapter3 = new PackageItemInfAdapter(PackageConsignmentActivity.this, recordList);
                                            gridPackageItem.setAdapter(adapter3);
                                        }

//                                        getOrders();
                                    }

                                    if (gridOrder.getAdapter() != null)
                                        ((OrderInfoAdapter) gridOrder.getAdapter()).notifyDataSetChanged();
                                }
                            });
                        }
                    }, new TypeToken<JsonResult<List<ReferralDetailInfo>>>() {
                    }.getType());


                }
            }
//            gridOrder.DataSource = DtOrder;
//            gridOrder.Refresh();
//
//            gridPackage.DataSource = null;
//            gridPackage.Refresh();
//
//            gridPackageItem.DataSource = null;
//            gridPackageItem.Refresh();

        } catch (Exception ex) {
            ex.printStackTrace();
            //MessageBox.Show("Hata-003 :" + ex.Message);
        }
    }

    public void getOrders() {

        Gson gson = PackageConsignmentActivity.getInstance().getGson().create();
        final List<PropertyInfo> pList = new ArrayList<PropertyInfo>();
        PropertyInfo p1 = new PropertyInfo();
        p1.setName("tokenJson");
        p1.setValue(gson.toJson(PackageConsignmentActivity.getInstance().getToken()));
        p1.setType(String.class);
        pList.add(p1);
        ListFilterModel filter = new ListFilterModel("");
        if (PackageConsignmentActivity.getInstance().getWhouseModel() != null)
            filter.filterId = PackageConsignmentActivity.getInstance().getWhouseModel().WhouseId;
        else
            filter.filterId = PackageConsignmentActivity.getInstance().getToken().getWhouseId();
        PropertyInfo p2 = new PropertyInfo();
        p2.setName("filterJson");
        p2.setValue(gson.toJson(filter));
        p2.setType(String.class);
        pList.add(p2);

        PackageTempAddItemInModel prm = new PackageTempAddItemInModel();

        if (getReferralOrderDIds() != null) {
            prm.Ids = getReferralOrderDIds();
        }

        if (getWhouseModel() != null)
            prm.WhouseId = getWhouseModel().WhouseId;
        else
            prm.WhouseId = getToken().getWhouseId();
        prm.BomPacKageTraMGetItems = getKarmaPaketIzinVar();

        PropertyInfo p3 = new PropertyInfo();
        p3.setName("paramJson");
        p3.setValue(gson.toJson(prm));
        p3.setType(String.class);
        pList.add(p3);

        QueryHelper<OutPacKageDInf> t = new QueryHelper<OutPacKageDInf>(new OnRequestEventListener<OutPacKageDInf>() {
            @Override
            public void onResult(ServiceResultModel<OutPacKageDInf> serviceResult) {
                if (getProgress(false) != null)
                    getProgress(false).dismiss();
                setOutPacKageDInf(serviceResult.Result);
            }
        }, PackageConsignmentActivity.getInstance().getMainHelper());
//        progress.show();
        t.executeRequest("GetPackageOrderInfoFromTemp", pList, new TypeToken<ServiceResultModel<OutPacKageDInf>>() {
        }.getType());

        /*AsyncTask<Void, Void, ServiceResultModel<OutPacKageDInf>> asyncTask = new AsyncTask<Void, Void, ServiceResultModel<OutPacKageDInf>>() {
            @Override
            protected ServiceResultModel<OutPacKageDInf> doInBackground(Void... params) {
                ServiceResultModel<OutPacKageDInf> serviceResult = new ServiceResultModel<OutPacKageDInf>();
                try {

                    MainHelper.METHOD_NAME = "GetPackageOrderInfoFromTemp";
                    String result = PackageConsignmentActivity.getInstance().getMainHelper().CallHttp("GetPackageOrderInfoFromTemp", pList);
                    GsonBuilder gson = new GsonBuilder();

                    Type type = new TypeToken<ServiceResultModel<OutPacKageDInf>>() {
                    }.getType();

                    serviceResult = (ServiceResultModel<OutPacKageDInf>) gson.create().fromJson(result, type);

                    return serviceResult;

                } catch (Exception ex) {
                    serviceResult.Success = false;
                    serviceResult.ErrorMessage = ex.getMessage();
                    Log.e("so", ex.getMessage());
                }
                return serviceResult;
            }

            @Override
            protected void onPostExecute(ServiceResultModel<OutPacKageDInf> result) {
                try {
                    if (result.Success) {
                        SevkSecimAdapter myAdapter;
                        if (result != null) {
                            if (result.Success) {

                                PackageConsignmentActivity.getInstance().setOutPacKageDInf(result.Result);

                                myAdapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), new ArrayList<ReferralOrder>());

                            } else {
                                myAdapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), new ArrayList<ReferralOrder>());
                                ScreenHelper.showAlert(PackageConsignmentActivity.getInstance(), result.ErrorMessage, "Hata");
                            }
                        } else {
                            myAdapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), new ArrayList<ReferralOrder>());
                            ScreenHelper.showAlert(PackageConsignmentActivity.getInstance(), "Sonuca ulaşılamadı tekrar deneyiniz.", "Hata");
                        }
                        gridOrder.setAdapter(myAdapter);
                        //mainHelper.CallAlertMessage(TempDocumentMProcess.this, "İşleminiz başarıyla gerçekleştirilmiştir.");
                    } else {
                    }

                    if (PackageConsignmentActivity.getInstance().getProgress(false) != null)
                        PackageConsignmentActivity.getInstance().getProgress(false).dismiss();
                } catch (Exception ex) {
                    PackageConsignmentActivity.getInstance().getMainHelper().CallToastMessage(PackageConsignmentActivity.getInstance().getApplicationContext(), ex.getMessage());
                    Log.e("so", ex.getMessage());
                    if (PackageConsignmentActivity.getInstance().getProgress(false) != null)
                        PackageConsignmentActivity.getInstance().getProgress(false).dismiss();
                }
            }
        };
        asyncTask.execute();*/
    }

    private void Update_ReadLocationId(int xReadLocationId) {
        pReadLocationId = xReadLocationId;
        Tx_ReadLocationId.setText(String.valueOf(xReadLocationId));

        if (xReadLocationId == 0) {
            Tx_ReadLocationCode.setText("");
            Tx_ReadLocationId.setText("");
        }
    }

    private void addPackageRow(OutPacKageD _PacKageD, Boolean AddFromTempTable, String xBarkod, String xSerialNo, Double xMultiplierBarcodeQty) {
        if (!_KarmaPaketIzinVar) {
            createPackageRow(_PacKageD, AddFromTempTable, xBarkod, xSerialNo, xMultiplierBarcodeQty);
        } else {

            for (PackageInfo drPack : ReadPackages) {
                if (drPack.getSOURCE_APP2() == SourceApplication.STOK.getIntValue())
                    continue;

                Integer readPackageMid = drPack.getPACKAGE_M_ID();
                if (readPackageMid == _PacKageD.getPackageMId()) {
                    getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Bu Ambalaj Daha Önce Okunmuştur [2]");
                    return;
                }
            }
            if (QtyErrorControl_DtOrder(_PacKageD)) //Ambalaj Eklenince Hata oluyor mu ?
                return;

            OrderInfo drOrder = DtOrder.get(0); //Hangi sipariş olduğu bilgisi ; Birden fazla satıra denk gelebilir ondan dolayı sadece ilk kayıt önemli.

            PackageInfo drPackage = new PackageInfo();
            drPackage.setLINE_NO((ReadPackages.size() + 1) * 10);
            drPackage.setPACKAGE_NO(_PacKageD.getPackageNo());
            drPackage.setPACKAGE_M_ID(_PacKageD.getPackageMId());
            drPackage.setITEM_CODE("");
            drPackage.setITEM_NAME("");
            drPackage.setQTY(0.0);
            drPackage.setFREE_PRM_CODE("");
            drPackage.setQTY_FREE_PRM(0.0);
            drPackage.setREFERRAL_DTL_ID(0);
            drPackage.setUNIT_ID(0);
            drPackage.setQUALITY_ID(0);
            drPackage.setLOT_ID(0);
            drPackage.setCOLOR_ID(0);
            drPackage.setITEM_ATTRIBUTE1_ID(0);
            drPackage.setITEM_ATTRIBUTE2_ID(0);
            drPackage.setITEM_ATTRIBUTE3_ID(0);
            drPackage.setQUALITY_CODE("");
            drPackage.setCOLOR_CODE("");
            drPackage.setLOT_CODE("");
            drPackage.setITEM_ATTRIBUTE1_CODE("");
            drPackage.setITEM_ATTRIBUTE2_CODE("");
            drPackage.setITEM_ATTRIBUTE3_CODE("");
            drPackage.setENTITY_ID(_PacKageD.getEntityId());
            drPackage.setENTITY_NAME(_PacKageD.getEntityName());
            drPackage.setSOURCE_D_ID(0);
            drPackage.setSOURCE_M_ID(drOrder.getSOURCE_M_ID());
            drPackage.setSOURCE_APP2(_PacKageD.getSourceApp2());
            drPackage.setBARCODE("");
            drPackage.setSERIAL_NO("");
            drPackage.setREAD_LOCATION_ID(0);
            _PacKageD.setSourceMId(drOrder.getSOURCE_M_ID());  //Başka Çare yok siparişe bağlamalı.

            List<PackageItemInf> bomItemDataRows = new ArrayList<>();
            Boolean hasError = false;

            for (OutPacKageDBomItem bomItem : _PacKageD.getBomItems()) {
                hasError = hasError || !AddItemRowData(bomItem, _PacKageD.getPackageMId(), bomItemDataRows);
                if (hasError) break;
            }

            if (!hasError) {
                this.ReadPackages.add(drPackage);

                for (PackageItemInf dr : bomItemDataRows) {
                    //bomItemDataRows.Add(dr);
                    DtPackageItems.add(dr);
                }

                if (!AddFromTempTable) {
                    AddSerialInfoToWebTempTable(_PacKageD.getPackageMId(), _PacKageD.getSourceDId(), _PacKageD.getSourceMId(), _PacKageD.getSourceApp2(), xBarkod, xSerialNo, xMultiplierBarcodeQty);
                }

                //if (!AddFromTempTable) this.reFreshSerialGrid();
            }


        }
    }

    private Boolean AddItemRowData(OutPacKageDBomItem bomItem, int MasterPackageId, List<PackageItemInf> bomItemDataRows) {

        OrderInfo findOrderRow = null;

        int masterLineNo = 0;
        Double masterQty = 0.0;
        Double masterReadQty = 0.0;
        Double masterFreeQty = 0.0;
        Double ToleranceRatio = 0.0;
        Double maxCouldReadValue = 0.0;

        //Fazla Sevk : Toleranssız Satırlara Bak
        for (OrderInfo drOrder : DtOrder) {
            int rowItemId = drOrder.getITEM_ID();
            int rowLotId = drOrder.getLOT_ID();
            int rowQualityId = drOrder.getQUALITY_ID();
            int rowSourceDId = drOrder.getSOURCE_D_ID();

            int rowItemAttribute1Id = drOrder.getITEM_ATTRIBUTE1_ID();
            int rowItemAttribute2Id = drOrder.getITEM_ATTRIBUTE2_ID();
            int rowItemAttribute3Id = drOrder.getITEM_ATTRIBUTE3_ID();

            Boolean SadeceSipariseAitKontrolEt = !_SadeceSipariseAitPaketler || (_SadeceSipariseAitPaketler && rowSourceDId == bomItem.SourceDId);

            masterQty = drOrder.getQTY();
            masterReadQty = drOrder.getREAD_QTY();
            masterFreeQty = drOrder.getQTY_FREE_PRM();

            ToleranceRatio = 0.0; //bomItem.SalesToleranceMax; -dede
            maxCouldReadValue = masterQty * (100.0 + ToleranceRatio) / 100.0;

            Double pLastQty = (masterReadQty + bomItem.Qty);

            if (rowItemId == bomItem.ItemId
                    && (rowLotId == 0 || rowLotId == bomItem.LotId)
                    && rowQualityId == bomItem.QualityId
                    && rowItemAttribute1Id == bomItem.ItemAttribute1Id
                    && rowItemAttribute2Id == bomItem.ItemAttribute2Id
                    && rowItemAttribute3Id == bomItem.ItemAttribute3Id
                    && SadeceSipariseAitKontrolEt
                    && maxCouldReadValue >= pLastQty) {
                findOrderRow = drOrder;
                break;
            }
        }
        //Fazla Sevk : Toleranslı Satırlara Bak
        if (findOrderRow == null) {
            for (OrderInfo drOrder : DtOrder) {

                int rowItemId = drOrder.getITEM_ID();
                int rowLotId = drOrder.getLOT_ID();
                int rowQualityId = drOrder.getQUALITY_ID();
                int rowSourceDId = drOrder.getSOURCE_D_ID();

                int rowItemAttribute1Id = drOrder.getITEM_ATTRIBUTE1_ID();
                int rowItemAttribute2Id = drOrder.getITEM_ATTRIBUTE2_ID();
                int rowItemAttribute3Id = drOrder.getITEM_ATTRIBUTE3_ID();

                Boolean SadeceSipariseAitKontrolEt = !_SadeceSipariseAitPaketler || (_SadeceSipariseAitPaketler && rowSourceDId == bomItem.SourceDId);

                masterQty = drOrder.getQTY();
                masterReadQty = drOrder.getREAD_QTY();
                masterFreeQty = drOrder.getQTY_FREE_PRM();

                ToleranceRatio = bomItem.SalesToleranceMax; //-dede
                maxCouldReadValue = masterQty * (100.0 + ToleranceRatio) / 100.0;

                Double pLastQty = (masterReadQty + bomItem.Qty);

                if (rowItemId == bomItem.ItemId
                        && (rowLotId == 0 || rowLotId == bomItem.LotId)
                        && rowQualityId == bomItem.QualityId
                        && rowItemAttribute1Id == bomItem.ItemAttribute1Id
                        && rowItemAttribute2Id == bomItem.ItemAttribute2Id
                        && rowItemAttribute3Id == bomItem.ItemAttribute3Id
                        && SadeceSipariseAitKontrolEt
                        && maxCouldReadValue >= pLastQty) {
                    findOrderRow = drOrder;
                    break;
                }
            }
        }

        if (findOrderRow == null) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Okunan Ambalajda  Uygun Sevk Satırı Bulunamadı: Stok Kodu:%1$s Parti:%2$s Kalite:%3$s ", bomItem.ItemCode, bomItem.LotCode, bomItem.QualityCode));
            return false;
        }

        masterLineNo = findOrderRow.getLINE_NO();
        masterQty = findOrderRow.getQTY();
        masterReadQty = findOrderRow.getREAD_QTY();
        masterFreeQty = findOrderRow.getQTY_FREE_PRM();

        ToleranceRatio = bomItem.SalesToleranceMax;
        maxCouldReadValue = masterQty * (100.0 + ToleranceRatio) / 100.0;

        if (maxCouldReadValue < (masterReadQty + bomItem.Qty)) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Miktarı aşıyorsunuz [1] İzin Verilen:%1$s Girilen:%2$s ", maxCouldReadValue, masterReadQty + bomItem.Qty));
            return false;
        }

        findOrderRow.setREAD_QTY(masterReadQty + bomItem.Qty);
        findOrderRow.setQTY_FREE_PRM(masterFreeQty + bomItem.QtyFreePrm);
        findOrderRow.setFREE_PRMM_ID(bomItem.FreePrmMId);
        findOrderRow.setFREE_PRM_CODE(bomItem.FreePrmMCode);

        PackageItemInf dr = new PackageItemInf();

        //DtPackageItems.Rows.Add(dr);
        dr.setITEM_CODE(bomItem.ItemCode);
        dr.setITEM_NAME(bomItem.ItemName);
        dr.setITEM_ID(bomItem.ItemId);
        dr.setPACKAGE_NO(bomItem.PackageMNo);


        dr.setPACKAGE_M_ID(bomItem.PackageMId);
        dr.setQTY(bomItem.Qty);
        dr.setUNIT_CODE(bomItem.UnitCode);
        dr.setQTY_FREE_PRM(bomItem.QtyFreePrm);
        dr.setFREE_PRM_CODE(bomItem.FreePrmMCode);

        dr.setQUALITY_ID(bomItem.QualityId);
        dr.setQUALITY_CODE(bomItem.QualityCode);

        dr.setLOT_CODE(bomItem.LotCode);
        dr.setLOT_ID(bomItem.LotId);

        dr.setCOLOR_CODE(bomItem.ColorCode);
        dr.setCOLOR_ID(bomItem.ColorId);

        dr.setITEM_ATTRIBUTE1_ID(bomItem.ItemAttribute1Id);
        dr.setITEM_ATTRIBUTE2_ID(bomItem.ItemAttribute2Id);
        dr.setITEM_ATTRIBUTE3_ID(bomItem.ItemAttribute3Id);

        dr.setITEM_ATTRIBUTE1_CODE(bomItem.ItemAttribute1Code);
        dr.setITEM_ATTRIBUTE2_CODE(bomItem.ItemAttribute2Code);
        dr.setITEM_ATTRIBUTE3_CODE(bomItem.ItemAttribute3Code);

        dr.setUNIT_ID(bomItem.UnitId);
        dr.setFREE_PRMM_ID(bomItem.FreePrmMId);
        dr.setTOLERANCE_MAX_SO(bomItem.SalesToleranceMax);
        dr.setTOLERANCE_MIN_SO(bomItem.SalesToleranceMin);
        dr.setMASTER_PACKAGE_M_ID(MasterPackageId);
        dr.setSOURCE_D_ID(bomItem.SourceDId);

        dr.setREFERRAL_DTL_ID(findOrderRow.getREFERRAL_DTL_ID());

        bomItemDataRows.add(dr);
        return true;

    }

    private Boolean QtyErrorControl_DtOrder(OutPacKageD _PacKageD) {

        Boolean hasErrorPackage = false;
        DtOrderQtyControl.clear();
        for (OrderInfo Dr : DtOrder) {
            DtOrderQtyControl.add(Dr.clone());
        }

        ArrayList<OrderInfo> bomItemDataRows = new ArrayList<>();
        try {
            for (OutPacKageDBomItem bomItem : _PacKageD.getBomItems()) {

                hasErrorPackage = hasErrorPackage || !QtyControl_AddItemRowData(bomItem, _PacKageD.getPackageMId(), bomItemDataRows);
                if (hasErrorPackage) break;
            }
        } catch (Exception ex) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Ambalaj Okuma Hatası : " + ex.getMessage());
            hasErrorPackage = true;
        }
        return hasErrorPackage;
    }

    private Boolean QtyControl_AddItemRowData(OutPacKageDBomItem bomItem, int MasterPackageId, List<OrderInfo> bomItemDataRows) {
        OrderInfo findOrderRow = null;
        Boolean pToleranseUsed = false;
        int masterLineNo = 0;
        Double masterQty = 0.0;
        Double masterReadQty = 0.0;
        Double masterFreeQty = 0.0;
        Double ToleranceRatio = 0.0;
        Double maxCouldReadValue = 0.0;

        //Fazla Sevk : Toleranssız Satırlara Bak
        for (OrderInfo drOrder : DtOrderQtyControl) {

            int rowItemId = drOrder.getITEM_ID();
            int rowLotId = drOrder.getLOT_ID();
            int rowQualityId = drOrder.getQUALITY_ID();
            int rowSourceDId = drOrder.getSOURCE_D_ID();

            int rowItemAttribute1Id = drOrder.getITEM_ATTRIBUTE1_ID();
            int rowItemAttribute2Id = drOrder.getITEM_ATTRIBUTE2_ID();
            int rowItemAttribute3Id = drOrder.getITEM_ATTRIBUTE3_ID();

            Boolean SadeceSipariseAitKontrolEt = !_SadeceSipariseAitPaketler || (_SadeceSipariseAitPaketler && rowSourceDId == bomItem.SourceDId);

            masterQty = drOrder.getQTY();
            masterReadQty = drOrder.getREAD_QTY();
            ToleranceRatio = 0.0; //bomItem.SalesToleranceMax;
            maxCouldReadValue = masterQty * (100.0 + ToleranceRatio) / 100.0;

            Double pLastQty = (masterReadQty + bomItem.Qty);

            if (rowItemId == bomItem.ItemId
                    && (rowLotId == 0 || rowLotId == bomItem.LotId)
                    && rowQualityId == bomItem.QualityId
                    && rowItemAttribute1Id == bomItem.ItemAttribute1Id
                    && rowItemAttribute2Id == bomItem.ItemAttribute2Id
                    && rowItemAttribute3Id == bomItem.ItemAttribute3Id
                    && SadeceSipariseAitKontrolEt
                    && maxCouldReadValue >= pLastQty) {
                findOrderRow = drOrder;
                break;
            }
        }
        //Fazla Sevk : Toleranslı Satırlara Bak
        if (findOrderRow == null) {
            for (OrderInfo drOrder : DtOrderQtyControl) {

                int rowItemId = drOrder.getITEM_ID();
                int rowLotId = drOrder.getLOT_ID();
                int rowQualityId = drOrder.getQUALITY_ID();
                int rowSourceDId = drOrder.getSOURCE_D_ID();

                int rowItemAttribute1Id = drOrder.getITEM_ATTRIBUTE1_ID();
                int rowItemAttribute2Id = drOrder.getITEM_ATTRIBUTE2_ID();
                int rowItemAttribute3Id = drOrder.getITEM_ATTRIBUTE3_ID();

                Boolean SadeceSipariseAitKontrolEt = !_SadeceSipariseAitPaketler || (_SadeceSipariseAitPaketler && rowSourceDId == bomItem.SourceDId);

                masterQty = drOrder.getQTY();
                masterReadQty = drOrder.getREAD_QTY();
                ToleranceRatio = bomItem.SalesToleranceMax;
                maxCouldReadValue = masterQty * (100.0 + ToleranceRatio) / 100.0;

                Double pLastQty = (masterReadQty + bomItem.Qty);

                if (rowItemId == bomItem.ItemId
                        && (rowLotId == 0 || rowLotId == bomItem.LotId)
                        && rowQualityId == bomItem.QualityId
                        && rowItemAttribute1Id == bomItem.ItemAttribute1Id
                        && rowItemAttribute2Id == bomItem.ItemAttribute2Id
                        && rowItemAttribute3Id == bomItem.ItemAttribute3Id
                        && SadeceSipariseAitKontrolEt
                        && maxCouldReadValue >= pLastQty) {
                    findOrderRow = drOrder;
                    pToleranseUsed = true;
                    break;
                }
            }
        }

        if (findOrderRow == null) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Okunan Ambalajda  Uygun Sevk Satırı Bulunamadı[QtyControl_AddItemRowData]: Stok Kodu:%1$s Parti:%2$s Kalite:%3$s ", bomItem.ItemCode, bomItem.LotCode, bomItem.QualityCode));
            return false;
        }

        masterLineNo = findOrderRow.getLINE_NO();
        masterQty = findOrderRow.getQTY();
        masterReadQty = findOrderRow.getREAD_QTY();
        masterFreeQty = findOrderRow.getQTY_FREE_PRM();

        if (pToleranseUsed)
            ToleranceRatio = bomItem.SalesToleranceMax;

        maxCouldReadValue = masterQty * (100.0 + ToleranceRatio) / 100.0;

        if (maxCouldReadValue < (masterReadQty + bomItem.Qty)) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Miktarı aşıyorsunuz [2] [QtyControl_AddItemRowData] Satır No:%1$s İzin Verilen:%2$s Girilen:%3$s ", masterLineNo, maxCouldReadValue, masterReadQty + bomItem.Qty));
            return false;
        }

        findOrderRow.setREAD_QTY(masterReadQty + bomItem.Qty);
        findOrderRow.setQTY_FREE_PRM(masterFreeQty + bomItem.QtyFreePrm);
        return true;
    }

    private void createPackageRow(OutPacKageD inOutPacKageD, Boolean AddFromTempFile, String xBarkod, String xSerialNo, Double xMultiplierBarcodeQty) {
        OrderInfo findOrderRow = null;
        int filterSourceDId = -1;
        if (_SadeceSipariseAitPaketler) {
            filterSourceDId = inOutPacKageD.getSourceDId();
        }
        int masterLineNo = 0;
        Double masterQty = 0d;
        Double masterReadQty = 0d;
        Double masterFreeQty = 0d;
        Double maxCouldReadValue = 0d;
        Double ToleranceRatio = 0d; //inOutPacKageD.SalesToleranceMax;

        for (OrderInfo drOrder : DtOrder) {
            //#region Değerler
            int rowItemId = drOrder.getITEM_ID();
            int rowSourceId = drOrder.getSOURCE_D_ID();

            int rowLotId = drOrder.getLOT_ID();
            int rowQualityId = drOrder.getQUALITY_ID();
            int rowColorId = drOrder.getCOLOR_ID();
            int rowItemAttribute1Id = drOrder.getITEM_ATTRIBUTE1_ID();
            int rowItemAttribute2Id = drOrder.getITEM_ATTRIBUTE2_ID();
            int rowItemAttribute3Id = drOrder.getITEM_ATTRIBUTE3_ID();
            Boolean isRowHasFilterBySourceDId = filterSourceDId <= 0 || rowSourceId == filterSourceDId;
            masterLineNo = drOrder.getLINE_NO();
            masterQty = drOrder.getQTY();
            masterReadQty = drOrder.getREAD_QTY();
            masterFreeQty = drOrder.getQTY_FREE_PRM();
            maxCouldReadValue = masterQty * (100d + ToleranceRatio) / 100d;
            Double pLastQty = masterReadQty;
            if (inOutPacKageD.getSourceApp2() == SourceApplication.STOK.getIntValue())//(int)uTerminal.Classes.SourceApplication.Stok)
                pLastQty += xMultiplierBarcodeQty * inOutPacKageD.getQty();
            else
                pLastQty += inOutPacKageD.getQty();
//                #endregion Değerler
            if (rowItemId == inOutPacKageD.getItemId()
                    && (rowLotId == 0 || rowLotId == inOutPacKageD.getLotId())
                    && rowQualityId == inOutPacKageD.getQualityId()
                    && rowColorId == inOutPacKageD.getColorId()
                    && rowItemAttribute1Id == inOutPacKageD.getItemAttribute1Id()
                    && rowItemAttribute2Id == inOutPacKageD.getItemAttribute2Id()
                    && rowItemAttribute3Id == inOutPacKageD.getItemAttribute3Id()
                    && isRowHasFilterBySourceDId
                    && maxCouldReadValue >= pLastQty) {
                findOrderRow = drOrder;
                break;
            }
        }
        if (findOrderRow == null) {
            ToleranceRatio = inOutPacKageD.getSalesToleranceMax();
            for (OrderInfo drOrder : DtOrder) {
                //#region Değerler
                int rowItemId = drOrder.getITEM_ID();
                int rowSourceId = drOrder.getSOURCE_D_ID();

                int rowLotId = drOrder.getLOT_ID();
                int rowQualityId = drOrder.getQUALITY_ID();
                int rowColorId = drOrder.getCOLOR_ID();
                int rowItemAttribute1Id = drOrder.getITEM_ATTRIBUTE1_ID();
                int rowItemAttribute2Id = drOrder.getITEM_ATTRIBUTE2_ID();
                int rowItemAttribute3Id = drOrder.getITEM_ATTRIBUTE3_ID();

                Boolean isRowHasFilterBySourceDId = filterSourceDId <= 0 || rowSourceId == filterSourceDId;

                masterLineNo = drOrder.getLINE_NO();
                masterQty = drOrder.getQTY();
                masterReadQty = drOrder.getREAD_QTY();
                masterFreeQty = drOrder.getQTY_FREE_PRM();
                maxCouldReadValue = masterQty * (100d + ToleranceRatio) / 100d;
                Double pLastQty = masterReadQty;
                if (inOutPacKageD.getSourceApp2() == SourceApplication.STOK.getIntValue())//(int)uTerminal.Classes.SourceApplication.Stok)
                    pLastQty += xMultiplierBarcodeQty * inOutPacKageD.getQty();
                else
                    pLastQty += inOutPacKageD.getQty();
//                #endregion Değerler
                if (rowItemId == inOutPacKageD.getItemId()
                        && (rowLotId == 0 || rowLotId == inOutPacKageD.getLotId())
                        && rowQualityId == inOutPacKageD.getQualityId()
                        && rowColorId == inOutPacKageD.getColorId()
                        && rowItemAttribute1Id == inOutPacKageD.getItemAttribute1Id()
                        && rowItemAttribute2Id == inOutPacKageD.getItemAttribute2Id()
                        && rowItemAttribute3Id == inOutPacKageD.getItemAttribute3Id()
                        && isRowHasFilterBySourceDId
                        && maxCouldReadValue >= pLastQty) {
                    findOrderRow = drOrder;
                    break;
                }
            }
        }
        if (findOrderRow == null) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Okunan Ambalaja Uygun Sevk Satırı Bulunamadı-CreatePackageRow");
            return;
        }

        for (PackageInfo drPack : ReadPackages) {
            if (drPack.getSOURCE_APP2() == SourceApplication.STOK.getIntValue()) // (int)uTerminal.Classes.SourceApplication.Stok)
                continue;

            if (drPack.getSOURCE_APP2() == SourceApplication.BAGIMSIZ_SERI.getIntValue()) {
                if (getBooleanParam("Frm_PaletSevk-GIRISI_OLMAYAN_SERI_CIKISI")) {
                    if (drPack.getSERIAL_NO() == inOutPacKageD.getSerialNo()) {
                        getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Bu Seri Daha Önce Okunmuştur \n Seri :%1$s", inOutPacKageD.getSerialNo()));
                        return;
                    } else if (drPack.getSERIAL_NO() == xSerialNo) {
                        getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Bu Seri Daha Önce Okunmuştur \n Seri :%1$s", xSerialNo));
                        return;
                    } else {
                        continue;
                    }
                }
            }

            if (drPack.getPACKAGE_M_ID() == inOutPacKageD.getPackageMId()) {
                getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Bu Ambalaj Daha Önce Okunmuştur[1]");
                return;
            }
        }
        if (_SadeceSipariseAitPaketler) {

            if (findOrderRow.getSOURCE_D_ID() != inOutPacKageD.getSourceDId()) {
                getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Bu Ambalaj, Bu Sevk Emrine Ait değildir.");
                return;
            }
        }

        if (maxCouldReadValue < (masterReadQty + inOutPacKageD.getQty())) {
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, String.format("Miktarı aşıyorsunuz[3] İzin Verilen:%1$f Girilen:%2$f ", maxCouldReadValue, masterReadQty + inOutPacKageD.getQty()));
            return;
        }

        findOrderRow.setREAD_QTY(masterReadQty + (inOutPacKageD.getQty() * xMultiplierBarcodeQty));
        findOrderRow.setQTY_FREE_PRM(masterFreeQty + inOutPacKageD.getQtyFreePrm());
        findOrderRow.setFREE_PRMM_ID(inOutPacKageD.getFreePrmMId());
        findOrderRow.setFREE_PRM_CODE(inOutPacKageD.getFreePrmMCode());

        PackageInfo drPackage = new PackageInfo();

        drPackage.setLINE_NO(masterLineNo);
        drPackage.setITEM_CODE(inOutPacKageD.getItemCode());
        drPackage.setITEM_NAME(inOutPacKageD.getItemName());
        drPackage.setITEM_ID(inOutPacKageD.getItemId());
        drPackage.setUNIT_ID(inOutPacKageD.getUnitId());
        drPackage.setPACKAGE_NO(inOutPacKageD.getPackageNo());
        drPackage.setPACKAGE_M_ID(inOutPacKageD.getPackageMId());
        drPackage.setQTY((inOutPacKageD.getQty() * xMultiplierBarcodeQty));

        drPackage.setQUALITY_CODE(inOutPacKageD.getQualityCode());
        drPackage.setQUALITY_ID(inOutPacKageD.getQualityId());
        drPackage.setLOT_CODE(inOutPacKageD.getLotCode());
        drPackage.setLOT_ID(inOutPacKageD.getLotId());
        drPackage.setCOLOR_CODE(inOutPacKageD.getColorCode());
        drPackage.setCOLOR_ID(inOutPacKageD.getColorId());

        drPackage.setITEM_ATTRIBUTE1_CODE(inOutPacKageD.getItemAttribute1Code());
        drPackage.setITEM_ATTRIBUTE1_ID(inOutPacKageD.getItemAttribute1Id());
        drPackage.setITEM_ATTRIBUTE2_CODE(inOutPacKageD.getItemAttribute2Code());
        drPackage.setITEM_ATTRIBUTE2_ID(inOutPacKageD.getItemAttribute2Id());
        drPackage.setITEM_ATTRIBUTE3_CODE(inOutPacKageD.getItemAttribute3Code());
        drPackage.setITEM_ATTRIBUTE3_ID(inOutPacKageD.getItemAttribute3Id());

        drPackage.setQTY_FREE_PRM(inOutPacKageD.getQtyFreePrm());
        drPackage.setFREE_PRM_CODE(inOutPacKageD.getFreePrmMCode());
        drPackage.setFREE_PRMM_ID(inOutPacKageD.getFreePrmMId());
        drPackage.setTOLERANCE_MAX_SO(inOutPacKageD.getSalesToleranceMax());
        drPackage.setTOLERANCE_MIN_SO(inOutPacKageD.getSalesToleranceMin());
        drPackage.setREFERRAL_DTL_ID(findOrderRow.getREFERRAL_DTL_ID());
        drPackage.setSOURCE_D_ID(inOutPacKageD.getSourceDId());
        drPackage.setSOURCE_M_ID(findOrderRow.getSOURCE_M_ID());

        drPackage.setENTITY_ID(inOutPacKageD.getEntityId());
        drPackage.setENTITY_NAME(inOutPacKageD.getEntityName());

        drPackage.setSOURCE_APP2(inOutPacKageD.getSourceApp2());
        drPackage.setBARCODE(inOutPacKageD.getBarcode());
        drPackage.setSERIAL_NO(inOutPacKageD.getSerialNo());

        if (AddFromTempFile)
            drPackage.setREAD_LOCATION_ID(inOutPacKageD.getReadLocationId());
        else
            drPackage.setREAD_LOCATION_ID(pReadLocationId);

        if (!StringHelper.isEmpty(inOutPacKageD.getSerialNo()) && !StringHelper.isEmpty(xSerialNo)) {
            drPackage.setBARCODE(xBarkod);
            drPackage.setSERIAL_NO(xSerialNo);
        }

        this.ReadPackages.add(drPackage);

        if (!AddFromTempFile) {
            inOutPacKageD.setSourceMId(findOrderRow.getSOURCE_M_ID());
            AddSerialInfoToWebTempTable(inOutPacKageD.getPackageMId(),
                    drPackage.getREFERRAL_DTL_ID(),
                    inOutPacKageD.getSourceMId(),
                    inOutPacKageD.getSourceApp2(),
                    xBarkod,
                    xSerialNo,
                    xMultiplierBarcodeQty);
//            this.reFreshSerialGrid();
        }


    }

    private void AddSerialInfoToWebTempTable(int xPackageMid, int _SourceDId, int OrderMId, int xSourceApp2, String xBarkod, String xSerialNo, Double xMultiplierBarcodeQty) {

        PackageTempAddItemParam prm = new PackageTempAddItemParam();
        prm.setAction("PackageTempAddItem");
        prm.setToken(token);
        prm.setSourceApp(pSourceApp);
        prm.setSourceApp2(xSourceApp2);
        prm.setSourceMId(OrderMId);
        prm.setSourceDId(_SourceDId);
        prm.setSourceM1Id(xPackageMid);
        prm.setBarcode(xBarkod);
        prm.setSerialNo(xSerialNo);
        prm.setMultiplierBarcodeQty(xMultiplierBarcodeQty);
        prm.setReadLocationId(pReadLocationId);

        restClient.getInstance().execute(prm, new RestCallback() {

            public void onFailure(final Exception e) {
                if (progress != null) progress.dismiss();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        e.printStackTrace();
                    }
                });
            }

            @Override
            public void onResponse(Object jsonresult) {

                if (jsonresult != null) {
                    final JsonResult result = (JsonResult) jsonresult;
                    if (!result.getStatus()) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (progress != null) progress.dismiss();
                                getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Seri Temp Tabloya Yazılamadı:" + result.getMessage());
                            }
                        });
                    }
                }
            }
        }, String.class);
    }

    private void ProccesDataBarcode(String _xCode) {
        try {
            getProgress(true).show();
            GetPackageMInfoParam prm = new GetPackageMInfoParam();
            prm.setToken(token);
            prm.setWhouseId(whouseModel.getWhouseId());
            prm.setPackageNo(_xCode);
            prm.setBomPacKageTraMGetItems(_KarmaPaketIzinVar);
            restClient.getInstance().execute(prm, new RestCallback() {

                public void onFailure(final Exception e) {
                    if (progress != null) progress.dismiss();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Sunucu hatası! " + e.getMessage());
                        }
                    });
                }

                @Override
                public void onResponse(Object jsonresult) {
                    final JsonResult<OutPacKageD> result = (JsonResult<OutPacKageD>) jsonresult;

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null) progress.dismiss();
                            if (result != null && result.getStatus()) {
                                if (_MusteriKontrol && result.getValues().getEntityId() > 0) {
                                    for (PackageInfo drPack : ReadPackages) {
                                        int iEntityId = drPack.getENTITY_ID();
                                        if (iEntityId > 0 && iEntityId != result.getValues().getEntityId()) {
                                            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Bu listeye an ancak " + drPack.getENTITY_NAME() + " firmasının malları alınabilir");
                                            return;
                                        }
                                    }
                                }
                                if (!getBooleanParam("Frm_PaletSevk-AMBALAJ_BARKOD_SERI_OKU")) {
                                    if (result.getValues().getRevort()) {
                                        getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Çözüldü İşaretli Kayıt Seçilemez");
                                        return;
                                    }
                                    if (!Chk_Delete.isChecked()) { //ITEM_M_TMP ve ITEM_D_TMP Ekleme
                                        addPackageRow(result.getValues(), false, "", "", 1.0);
                                    } else { //ITEM_D_TMP QtyPRM update > Satırda Okutulan Barkodu silmek içindir.
                                        RemovePackegeD(result.getValues(), "", "", 1.0);
                                    }
                                } else {
                                    if (result.getValues().getSourceApp2() == SourceApplication.AMBALAJ.getIntValue()) {
                                        if (result.getValues().getRevort()) {
                                            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Çözüldü İşaretli Kayıt Seçilemez");
                                            return;
                                        }
                                        if (!Chk_Delete.isChecked()) {//ITEM_M_TMP ve ITEM_D_TMP Ekleme
                                            addPackageRow(result.getValues(), false, "", "", 1.0);
                                        } else { //ITEM_D_TMP QtyPRM update > Satırda Okutulan Barkodu silmek içindir.
                                            RemovePackegeD(result.getValues(), "", "", 1.0);
                                        }
                                    } else if (result.getValues().getSourceApp2() == SourceApplication.BAGIMSIZ_SERI.getIntValue()) {
                                        if (tx_SerialNo.getText() == null) {
                                            tx_SerialNo.getBackground().setColorFilter(Color.YELLOW, PorterDuff.Mode.SRC_ATOP);
                                            tx_SerialNo.setEnabled(true);
                                            tx_SerialNo.requestFocus();
                                            return;
                                        }

                                        if (!Chk_Delete.isChecked()) {//ITEM_M_TMP ve ITEM_D_TMP Ekleme
                                            addPackageRow(result.getValues(), false, tx_SerialNo.getText().toString(), "", 1.0);
                                        } else { //ITEM_D_TMP QtyPRM update > Satırda Okutulan Barkodu silmek içindir.
                                            RemovePackegeD(result.getValues(), tx_SerialNo.getText().toString(), "", 1.0);
                                        }
                                        tx_SerialNo.setText("");
                                        tx_SerialNo.getBackground().setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_ATOP);
                                        tx_SerialNo.setEnabled(true);
                                    } else if (result.getValues().getSourceApp2() == SourceApplication.STOK.getIntValue()) {
                                        double pTx_Miktar = 0.0;
                                        Double.parseDouble(Tx_Miktar.getText().toString());
                                        if (pTx_Miktar == 0) {
                                            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Barkod Okutma'da Miktar Girişi Zorunludur İşaretli Olmak Zorundadır.");
                                            return;
                                        }

                                        if (!Chk_Delete.isChecked()) {//ITEM_M_TMP ve ITEM_D_TMP Ekleme
                                            addPackageRow(result.getValues(), false, "", "", pTx_Miktar);
                                        } else {//ITEM_D_TMP QtyPRM update > Satırda Okutulan Barkodu silmek içindir.
                                            RemovePackegeD(result.getValues(), "", "", pTx_Miktar);
                                        }
                                    }
                                }
                            } else {
                                String xht = " sunucu yanıt vermedi!";
                                if (result != null)
                                    xht = result.getMessage();
                                getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "System Hatası:" + xht);
                            }

                            if (gridOrder.getAdapter() != null)
                                ((OrderInfoAdapter) gridOrder.getAdapter()).notifyDataSetChanged();
                        }
                    });
                }
            }, OutPacKageD.class);

//            gridOrder.DataSource = DtOrder;
//            gridOrder.Refresh();

        } catch (Exception _ExMsg) {
            _ExMsg.printStackTrace();
//            MessageBox.Show("System Hatası:" + _ExMsg.Message.ToString());
            getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "System Hatası:" + _ExMsg.getMessage());
            return;
        }

        if (Tx_Miktar != null) Tx_Miktar.setText("1");

//        gridOrder.Refresh();
//        Tx_Miktar.Text = "1";
//        Tx_Barcode.Text = "";
//        Tx_Barcode.Focus();
    }

    public void btnIrsaliyeOlustur_Click() {
        StringBuilder pEksikOkunan = new StringBuilder();
        if (getBooleanParam("Frm_PaletSevk-EKSIK_OKUTULAN_STOK_KONTROL")) {
            for (OrderInfo Dr : DtOrder) {
                if (Dr.getLINE_TYPE() == "H") continue;
                double pDiffQty = Dr.getQTY() - Dr.getREAD_QTY();
                if (pDiffQty > 0) {
                    if (pEksikOkunan.length() == 0)
                        pEksikOkunan.append('\r');
                    pEksikOkunan.append(String.format("%1$s:%2$s:%3$s:%4$s:%5$s", Dr.getLINE_NO(),
                            Dr.getITEM_CODE(),
                            StringHelper.numberFormat(Dr.getQTY()),
                            StringHelper.numberFormat(Dr.getREAD_QTY()),
                            StringHelper.numberFormat(pDiffQty)));
                }
                if (pEksikOkunan.length() > 0) {
                    ScreenHelper.showAlert(PackageConsignmentActivity.this, pEksikOkunan.toString(), "Eksik okunan Stoklarınız var. Devam Etmek İstiyormusunuz", new onPositiveListener() {
                        @Override
                        public void onPositiveButton(int index, String item) {
                            irsaliyeYap();
                        }
                    });
                }
            }
        } else {
            irsaliyeYap();
        }

    }

    private void irsaliyeYap() {
        final DialogIrsaliye dialogIrsaliye = new DialogIrsaliye(PackageConsignmentActivity.this);
        dialogIrsaliye.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialogInterface) {
                if (dialogIrsaliye.get_xIrsaliyeTarihi() == null) return;

                _NakliyeSekliId = dialogIrsaliye.get_xNakliyeSekliId();
                _NakliyeKoduId = dialogIrsaliye.get_xNakliyeKoduId();

                if (!StringHelper.isEmpty(dialogIrsaliye.get_xIrsaliyeKoduId())) {
                    try {
                        _IrsaliyeKoduId = Integer.parseInt(dialogIrsaliye.get_xIrsaliyeKoduId());
                    } catch (final NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
                _IrsaliyeTarihi = dialogIrsaliye.get_xIrsaliyeTarihi();
                _IrsaliyeNo = dialogIrsaliye.get_xIrsaliyeNo();
                _IrsaliyeSeri = dialogIrsaliye.get_xIrsaliyeSeri();
                _IrsaliyeSiraNo = dialogIrsaliye.get_xIrsaliyeSira();
                _Irsaliye_Note1 = dialogIrsaliye.get_xNote1();
                _Irsaliye_Note2 = dialogIrsaliye.get_xNote2();
                _Irsaliye_Note3 = dialogIrsaliye.get_xNote3();

                _Print = dialogIrsaliye.get_xPrint();

                _VehicleId = dialogIrsaliye.get_VehicleId(); //ARaç Kodu
                _LicencePlate = dialogIrsaliye.get_LicencePlate(); //Plaka
                _DriverName = dialogIrsaliye.get_DriverName(); // Ad
                _DriverFamilyName = dialogIrsaliye.get_DriverFamilyName(); //Soyad
                _DriverIdentifyNo = dialogIrsaliye.get_DriverIdentifyNo(); //Tckn
                _DriverGsmNo = dialogIrsaliye.get_DriverGsmNo(); //gsm
                _TransportEquipment = dialogIrsaliye.get_TransportEquipment(); //Dorse Plaka
                _ShippingDesc1 = dialogIrsaliye.get_ShippingDesc1(); //Açıklama
                _IsTransfer = dialogIrsaliye.get_xIsTransfer(); //Hareket Kodu Transfer mi ?
                _AgainstWhouseId = dialogIrsaliye.get_xAgainstWhouseId(); //Hareket Kodu Transfer mi ?
                if (_IsTransfer && _AgainstWhouseId == 0) {
                    ScreenHelper.showAlert(PackageConsignmentActivity.this, "Seçilen Hareket Kodunda Depolar Arası Stok Transferi İşaretli ise Karşı Depo Zorunludur [FrmPaletSevk]", "Upps!");
                }
                CreateOrderShipping();

            }
        });
//        requestListener = dialogIrsaliye;
        dialogIrsaliye.show();
    }

    String _PrinterName = "";

    private void CreateOrderShipping() {
        _PrinterName = "";
        if (_Print) {
//            _PrinterName = Classes.SysDefinitions.GetXmlData("MainParam", "DefaultPrinter").ToString();

            if (StringHelper.isEmpty(_PrinterName)) {
                ScreenHelper.showAlert(PackageConsignmentActivity.this, " Lütfen Printer Adını Tanımlayınız. \n Sysdef.xml Dosyasında , DefaultPrinter Parametresi Boş Olamaz.", "Upps!");
                return;
            }
        }
        progress.show();
        PackageCreateOrderShippingParam prm = new PackageCreateOrderShippingParam();
        prm.setToken(token);

        List<PackageCreateOrderShippingOrderOut> orderItems = new ArrayList<>();
        List<PackageCreateOrderShippingPackageDetailOut> pPackageItems = new ArrayList<>();
//        List<IPackageInfo> lstRows = new ArrayList<>();
        for (OrderInfo Dr : DtOrder) {
            PackageCreateOrderShippingOrderOut ord = new PackageCreateOrderShippingOrderOut();
            ord.setItemId(Dr.getITEM_ID());
            ord.setLineNo(Dr.getLINE_NO());
            ord.setQtyOrder(Dr.getQTY());
            ord.setQtyReferral(Dr.getREAD_QTY());
            ord.setQualityId(Dr.getQUALITY_ID());
            ord.setLotId(Dr.getLOT_ID());
            ord.setColorId(Dr.getCOLOR_ID());
            ord.setItemAttribute1Id(Dr.getITEM_ATTRIBUTE1_ID());
            ord.setItemAttribute2Id(Dr.getITEM_ATTRIBUTE2_ID());
            ord.setItemAttribute3Id(Dr.getITEM_ATTRIBUTE3_ID());
            ord.setWhouseId(Dr.getWAREHOUSE_ID());
            ord.setReferralOrdersDId(Dr.getREFERRAL_DTL_ID());
            ord.setCreateWaybill(Dr.getCREATE_WAYBILL());
            ord.setOrderMId(Dr.getSOURCE_M_ID());
            orderItems.add(ord);
        }

        int pItemId = 0;
        List<PackageCreateOrderShippingPackageOut> pReadPackages = new ArrayList<>();

        if (_KarmaPaketIzinVar == true) {
            for (PackageItemInf itemD : DtPackageItems) {


                pItemId = itemD.getITEM_ID();

                PackageCreateOrderShippingPackageDetailOut ds = new PackageCreateOrderShippingPackageDetailOut();
                ds.setBomedPackageMid(itemD.getPACKAGE_M_ID());
                ds.setFreePrmMId(itemD.getFREE_PRMM_ID());
                ds.setItemId(itemD.getITEM_ID());
                ds.setMasterPackageMid(itemD.getMASTER_PACKAGE_M_ID());
                ds.setQty(itemD.getQTY());
                ds.setQtyFreePrm(itemD.getQTY_FREE_PRM());
                ds.setQualityId(itemD.getQUALITY_ID());
                ds.setLotId(itemD.getLOT_ID());
                ds.setColorId(itemD.getLOT_ID());
                ds.setItemAttribute1Id(itemD.getITEM_ATTRIBUTE1_ID());
                ds.setItemAttribute2Id(itemD.getITEM_ATTRIBUTE2_ID());
                ds.setItemAttribute3Id(itemD.getITEM_ATTRIBUTE3_ID());
                ds.setSourceDId(itemD.getSOURCE_D_ID());
                ds.setUnitId(itemD.getUNIT_ID());
                ds.setReferralDetailId(itemD.getREFERRAL_DTL_ID());
                pPackageItems.add(ds);
//                lstRows.add(itemD);
            }
        } else {
            for (PackageInfo itemD : ReadPackages) {

                PackageCreateOrderShippingPackageDetailOut ds = new PackageCreateOrderShippingPackageDetailOut();
                ds.setBomedPackageMid(itemD.getPACKAGE_M_ID());
                ds.setFreePrmMId(itemD.getFREE_PRMM_ID());
                ds.setItemId(itemD.getITEM_ID());
                ds.setQty(itemD.getQTY());
                ds.setQtyFreePrm(itemD.getQTY_FREE_PRM());
                ds.setQualityId(itemD.getQUALITY_ID());
                ds.setLotId(itemD.getLOT_ID());
                ds.setColorId(itemD.getCOLOR_ID());
                ds.setItemAttribute1Id(itemD.getITEM_ATTRIBUTE1_ID());
                ds.setItemAttribute2Id(itemD.getITEM_ATTRIBUTE2_ID());
                ds.setItemAttribute3Id(itemD.getITEM_ATTRIBUTE3_ID());
                ds.setSourceDId(itemD.getSOURCE_D_ID());
                ds.setUnitId(itemD.getUNIT_ID());
                ds.setReferralDetailId(itemD.getREFERRAL_DTL_ID());
                pPackageItems.add(ds);
//                lstRows.add(itemD);
            }
        }

        for (PackageInfo drPackage : ReadPackages) {
            int lineNo = drPackage.getLINE_NO();
            int _OrderMId = drPackage.getSOURCE_M_ID();
            //  throw new Exception("Order M ID tanımsız1");
            //Convert.ToInt32(drPackage["SOURCE_M_ID"]);
            int readReferralOrdersDId = drPackage.getREFERRAL_DTL_ID(); //Bu dolu olmalı.
            int readLocationId = drPackage.getREAD_LOCATION_ID(); //Okuma Rafı

            if (_KarmaPaketIzinVar == true) //Karma ambalaj
            {
                PackageCreateOrderShippingPackageOut pi = new PackageCreateOrderShippingPackageOut();
                pi.setLineNo(drPackage.getLINE_NO());
                pi.setPackageMid(drPackage.getPACKAGE_M_ID());
                pi.setReferralOrdersDId(readReferralOrdersDId);
                pi.setReadLocationId(readLocationId);
                pReadPackages.add(pi);
            } else //Normal ambalaj
            {
                PackageCreateOrderShippingPackageOut pi = new PackageCreateOrderShippingPackageOut();
                pi.setFreePrmMId(drPackage.getFREE_PRMM_ID());
                pi.setItemId(drPackage.getITEM_ID());
                pi.setLineNo(lineNo);
                pi.setPackageMid(drPackage.getPACKAGE_M_ID());
                pi.setQty(drPackage.getQTY());
                pi.setQtyFreePrm(drPackage.getQTY_FREE_PRM());
                pi.setQualityId(drPackage.getQUALITY_ID());
                pi.setLotId(drPackage.getLOT_ID());
                pi.setColorId(drPackage.getCOLOR_ID());
                pi.setItemAttribute1Id(drPackage.getITEM_ATTRIBUTE1_ID());
                pi.setItemAttribute2Id(drPackage.getITEM_ATTRIBUTE2_ID());
                pi.setItemAttribute3Id(drPackage.getITEM_ATTRIBUTE3_ID());
                pi.setReferralOrdersDId(readReferralOrdersDId);
                pi.setSourceApp2(drPackage.getSOURCE_APP2());
                pi.setBarcode(drPackage.getBARCODE());
                pi.setSerialNo(drPackage.getSERIAL_NO());
                pi.setReadLocationId(drPackage.getREAD_LOCATION_ID());

                PackageCreateOrderShippingOrderOut MasterOrderItem = null;
                for (int loop = 0; loop < orderItems.size(); loop++) {
                    if (orderItems.get(loop).getReferralOrdersDId() == readReferralOrdersDId) {
                        MasterOrderItem = orderItems.get(loop);
                    }
                }

                if (MasterOrderItem != null) {
                    Double ToleranceMin = drPackage.getTOLERANCE_MIN_SO();
                    Double ToleranceRatio = drPackage.getTOLERANCE_MAX_SO();

                    Double minReadCouldValue = MasterOrderItem.getQtyOrder() * (100.0 - ToleranceMin) / 100.0;

                    Double maxCouldReadValue = MasterOrderItem.getQtyOrder() * (100.0 + ToleranceRatio) / 100.0;

                    if (ToleranceMin > 0 && minReadCouldValue > MasterOrderItem.getQtyReferral()) {
                        ScreenHelper.showAlert(PackageConsignmentActivity.this, String.format("%1$s. Satırda Okunan Miktar :%2$s dir. Fakat %3$s küçük olamaz.", lineNo, MasterOrderItem.getQtyReferral(), minReadCouldValue), "Upps!");
                        return;
                    }

                    /*ar torelanceDic = lstRows.Select(n = > new
                    {
                        Min = Convert.ToDecimal(n["TOLERANCE_MIN_SO"]),
                                Max = Convert.ToDecimal(n["TOLERANCE_MAX_SO"]),
                                ItemId = Convert.ToInt32(n["ITEM_ID"])
                    }).Distinct().ToDictionary(n = > n.ItemId);*/

                    if (maxCouldReadValue < (MasterOrderItem.getQtyReferral())) {
                        ScreenHelper.showAlert(PackageConsignmentActivity.this, String.format("%3$s. Satırda Miktarı aşıyorsunuz İzin Verilen:%1$s Girilen:%2$s ", maxCouldReadValue, MasterOrderItem.getQtyReferral(), lineNo), "Upps!");
                        return;
                    }
                }

                pReadPackages.add(pi);
            }
        }

        prm.setMixedPalet(_KarmaPaketIzinVar); //Karma Palet
        prm.setPackageDetails(pPackageItems); //Stok Bazında detay
        prm.setPackages(pReadPackages); //Ambalaj

        prm.setOrders(orderItems); //Sipariş

            /*
            throw new Exception("OrderMId Tanımlı Değil");
            prm.OrderMId = 0;// pOrderMId;
            */
        prm.setNakliyeSekliId(_NakliyeSekliId);
        prm.setNakliyeKoduId(_NakliyeKoduId);
        prm.setIrsaliyeKoduId(_IrsaliyeKoduId);
        prm.setIrsaliyeTarihi(_IrsaliyeTarihi);
        prm.setIrsaliyeNo(_IrsaliyeNo);
        prm.setIrsaliyeSeri(_IrsaliyeSeri);
        prm.setIrsaliyeSiraNo(_IrsaliyeSiraNo);
        prm.setSalesPersonId(_PersonId);

        prm.setVehicleId(_VehicleId);
        prm.setLicencePlate(_LicencePlate);
        prm.setDriverName(_DriverName);
        prm.setDriverFamilyName(_DriverFamilyName);
        prm.setDriverIdentifyNo(_DriverIdentifyNo);
        prm.setDriverGsmNo(_DriverGsmNo);
        prm.setTransportEquipment(_TransportEquipment);
        prm.setShippingDesc1(_ShippingDesc1);

        prm.setAgainstWhouseId(_AgainstWhouseId); //Eğer Transfer ise Hedef depo

        prm.setNote1(_Irsaliye_Note1);
        prm.setNote2(_Irsaliye_Note2);
        prm.setNote3(_Irsaliye_Note3);

        restClient.getInstance().

                execute(prm, new RestCallback() {
                    @Override
                    public void onFailure(Exception e) {
                        final String message = "Sunucu hatası! " + e.getMessage();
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
                        final JsonResult<Integer> result = (JsonResult<Integer>) jsonresult;
                        if (progress != null) progress.dismiss();
                        if (!result.getStatus()) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    ScreenHelper.showAlert(PackageConsignmentActivity.this, "Sunucu hatası! " + result.getMessage(), "Upps!");
                                }
                            });

                        }
                        else {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    ScreenHelper.showAlert(PackageConsignmentActivity.this, "İrsaliye oluştu. " , "Tamam!");
                                }
                            });
                        }
                    }
                }, Integer.class);

    }

    private void RemovePackegeD(final OutPacKageD _PacKageD, String xBarkod, String xSerialNo, final Double xMultiplierBarcodeQty) {
        for (final PackageInfo dtPc : ReadPackages) {

            if (dtPc == null)
                continue;
            int pSourceApp2 = dtPc.getSOURCE_APP2();


            if (pSourceApp2 == SourceApplication.STOK.getIntValue() &&
                    _PacKageD.getSourceApp2() == SourceApplication.STOK.getIntValue()) {
                if (xMultiplierBarcodeQty * _PacKageD.getQty() != dtPc.getQTY())
                    continue;
            }
            if (dtPc.getPACKAGE_M_ID() == _PacKageD.getPackageMId()) {
                int _OrderMId = dtPc.getSOURCE_M_ID();

                PackageTempAddItemInParam inParam = new PackageTempAddItemInParam();
                inParam.setToken(token);
                inParam.setSourceApp(pSourceApp); //Sevk Emri
                inParam.setSourceApp2(_PacKageD.getSourceApp2()); //Ambalaj
                inParam.setSourceM1Id(_OrderMId);
                inParam.setSourceDId(dtPc.getREFERRAL_DTL_ID());
                inParam.setSerialNo(xSerialNo);
                inParam.setMultiplierBarcodeQty(xMultiplierBarcodeQty);
                restClient.getInstance().execute(inParam, new RestCallback() {

                    public void onFailure(final Exception e) {
                        if (progress != null) progress.dismiss();
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                getMainHelper().CallAlertMessage(PackageConsignmentActivity.this, "Sunucu Hatasi! " + e.getMessage());

                            }
                        });
                    }

                    @Override
                    public void onResponse(Object jsonresult) {
                        JsonResult<Boolean> delResult = (JsonResult<Boolean>) jsonresult;
                        Boolean pDeleteRecord = true;
                        if (_PacKageD.getSourceApp2() == SourceApplication.STOK.getIntValue()) {
                            if (delResult != null) {
                                pDeleteRecord = delResult.getStatus();
                            }
                        }
                        if (!pDeleteRecord)
                            return;

                        if (!_KarmaPaketIzinVar) {
                            changeOrderCountToForDelete(dtPc.getREFERRAL_DTL_ID(), dtPc.getQTY(), dtPc.getQTY_FREE_PRM(), xMultiplierBarcodeQty);
                        } else {
                            for (int dtPackegeItemIndex = 0; dtPackegeItemIndex < DtPackageItems.size(); dtPackegeItemIndex++) {
                                PackageItemInf drPackItem = DtPackageItems.get(dtPackegeItemIndex);
                                if (drPackItem.getMASTER_PACKAGE_M_ID() == _PacKageD.getPackageMId()) {
                                    changeOrderCountToForDelete(drPackItem.getREFERRAL_DTL_ID(), drPackItem.getQTY(), drPackItem.getQTY_FREE_PRM(), 1.0);
                                    DtPackageItems.remove(drPackItem);
                                    dtPackegeItemIndex--;
                                }
                            }
                        }
                        ReadPackages.remove(dtPc);

                    }
                }, Boolean.class);

                //  DtPackage.Rows[i].Delete();

                reFreshSerialGrid();
//                reFreshPackageItemGrid();

                break;
            }
        }
    }

    private void changeOrderCountToForDelete(int ReferralOrdersDId, Double QTY, Double QTY_FREE_PRM, Double xMultiplierBarcodeQty) {

        OrderInfo findOrderRow = null;
        for (OrderInfo drOrder : DtOrder) {
            if (drOrder.getREFERRAL_DTL_ID() == ReferralOrdersDId) {
                findOrderRow = drOrder;
                break;
            }
        }
        //decimal xQty = Convert.ToDecimal(readQtyValueDataRow["QTY"]) * xMultiplierBarcodeQty;

        if (findOrderRow != null) {
            findOrderRow.setREAD_QTY(findOrderRow.getQTY() - QTY);
            findOrderRow.setQTY_FREE_PRM(findOrderRow.getQTY_FREE_PRM() - QTY_FREE_PRM);
        }
    }

    public Boolean getBooleanParam(String paramName) {
        String value = getPreferences().getString(paramName, "");
        if (value == null) return false;
        if (value == "") return false;
        if (value == "1") return true;
        if (value == "True") return true;
        if (value == "true") return true;
        return false;
    }

    public void setlbSelectOrderInfo(TextView txt) {
        this.lbSelectOrderInfo = txt;
    }

    public TextView getLbSelectOrderInfo() {
        return lbSelectOrderInfo;
    }

    public void setTx_ReadLocationId(EditText editText) {
        Tx_ReadLocationId = editText;
    }

    public void setTx_ReadLocationCode(EditText editText) {
        Tx_ReadLocationCode = editText;
    }

    public EditText getTx_ReadLocationCode() {
        return Tx_ReadLocationCode;
    }

    public EditText getTx_ReadLocationId() {
        return Tx_ReadLocationId;
    }

    public void setTx_Note1(EditText editText) {
        Tx_Note1 = editText;
    }

    public EditText getTx_Barcode() {
        return Tx_Barcode;
    }

    public void setChk_Delete(CheckBox checkBox) {
        Chk_Delete = checkBox;
    }

    public void setTx_Barcode(EditText editText) {
        Tx_Barcode = editText;
        if (Tx_Barcode != null) {
            Tx_Barcode.setOnKeyListener(new View.OnKeyListener() {

                public boolean onKey(View v, int keyCode, KeyEvent event) {

                    /* if (e.KeyCode == Keys.Enter)
            {
                Classes.SysDefinitions.CursorState("Wait");
                if (Tx_Barcode.Text.Length > 0 && _BarcodeBitisKarakter != string.Empty)
                {
                    if (_BarcodeBitisKarakter.ToLower() == "bosluk")
                    {
                        if (Tx_Barcode.Text.IndexOf(" ") > 0)
                        {
                            Tx_Barcode.Text = Tx_Barcode.Text.Substring(0, Tx_Barcode.Text.IndexOf(" "));
                        }
                    }
                    else if (Tx_Barcode.Text.IndexOf(_BarcodeBitisKarakter) > 0)
                    {
                        Tx_Barcode.Text = Tx_Barcode.Text.Substring(0, Tx_Barcode.Text.IndexOf(_BarcodeBitisKarakter) - 1);
                    }
                }
                ProcessData(Tx_Barcode.Text);
                Classes.SysDefinitions.CursorState("Default");
            }
                    * */

                    if ((event.getAction() == KeyEvent.ACTION_UP) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                        String str = Tx_Barcode.getText().toString().trim();
                        Tx_Barcode.setText("");
                        Tx_Barcode.requestFocus();
                        if (str != null && str.length() > 0) {
                            ProccesDataBarcode(str);
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    public EditText getTx_Miktar() {
        return Tx_Miktar;
    }

    public void setTx_Miktar(EditText editText) {
        Tx_Miktar = editText;
    }

    public void setTxOrderNo(EditText editText) {
        TxOrderNo = editText;
    }

    public EditText getTxOrderNo() {
        return TxOrderNo;
    }

    public EditText getTx_Note1() {
        return Tx_Note1;
    }

    public EditText getTx_SerialNo() {
        return tx_SerialNo;
    }

    public void setTx_SerialNo(EditText editText) {
        tx_SerialNo = editText;
    }

    public void setGridPackage(ListView listView) {
        this.gridPackage = listView;
    }

    public ListView getGridPackage() {
        return gridPackage;
    }

    public void setGridOrder(ListView listView) {
        gridOrder = listView;
        if (gridOrder != null) {
            gridOrder.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
/*  if (DtOrder.Rows.Count > 0)
            {
                var row = DtOrder.Rows[gridOrder.CurrentRowIndex];
                if (row != null)
                {
                    int pReferralDetailId = Convert.ToInt32(row["REFERRAL_DTL_ID"].ToString());
                    string pLineType = row["LINE_TYPE"].ToString();
                    if (pLineType == "H") //Hizmet İse
                    {
                        bool pReferralDetailSelect = Boolean.Parse((row["CREATE_WAYBILL"]).ToString()); //Seçilmiş mi?
                        pReferralDetailSelect = pReferralDetailSelect == false ? true : false;
                        foreach (DataRow drOrder in DtOrder.Rows)
                        {
                            int rowDetailId = Convert.ToInt32(drOrder["REFERRAL_DTL_ID"]);
                            if (rowDetailId != pReferralDetailId)
                                continue;
                            drOrder["CREATE_WAYBILL"] = pReferralDetailSelect;
                        }
                        gridOrder.DataSource = DtOrder;
                        gridOrder.Refresh();
                    }
                }
            }
*/
                }
            });
        }
    }

    public ListView getGridOrder() {
        return gridOrder;
    }

    public void setGridPackageItem(ListView listView) {
        gridPackageItem = listView;
    }

    public ListView getGridPackageItem() {
        return gridPackageItem;
    }

    public void setLbSelectPackageInfo(TextView textView) {
        lbSelectPackageInfo = textView;
    }

    public TextView getLbSelectPackageInfo() {
        return lbSelectPackageInfo;
    }

    public ArrayList<String> getReferralOrderDIds() {
        return ReferralOrderDIds;
    }

    public void setReferralOrders(ArrayList<String> ids, ArrayList<String> codes) {
        DtOrder = new ArrayList<>();
        DtPackageItems = new ArrayList<>();
        ReadPackages = new ArrayList<>();
        ReferralOrderDIds = ids;
        ReferralOrderCodes = codes;
        TxOrderNo.setText(TextUtils.join(",", ReferralOrderCodes));
        SetOrderDataGrid();
    }

    public ArrayList<String> getReferralOrderCodes() {
        return ReferralOrderCodes;
    }

}