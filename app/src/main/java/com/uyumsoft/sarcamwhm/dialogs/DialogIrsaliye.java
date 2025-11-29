package com.uyumsoft.sarcamwhm.dialogs;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;

import androidx.annotation.NonNull;

import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectBranchWhouse;
import com.uyumsoft.sarcamwhm.activities.SelectDoctra;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.activities.palletshipment.PalletShipmentActivity;
import com.uyumsoft.sarcamwhm.activities.selectVehicleActivity;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.DialogIrsaliyeListener;
import com.uyumsoft.sarcamwhm.interfaces.OnRequestEventListener;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.DoctraModel;
import com.uyumsoft.sarcamwhm.models.OutPacKageD;
import com.uyumsoft.sarcamwhm.models.ReferralDetailInfo;
import com.uyumsoft.sarcamwhm.models.SelectModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.VehicleModel;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.NameIdItem;
import com.uyumsoft.sarcamwhm.rest.ReferralInfo;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.TransportTypesInf;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.jetbrains.annotations.NotNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DialogIrsaliye extends Dialog implements
        android.view.View.OnClickListener, DialogIrsaliyeListener {

    LinearLayout vehicle_layout;
    DoctraModel selected;
    VehicleModel vehicle;
    ReferralInfo referralInfo;
    private List<NameIdItem> nakliye = null;
    private List<NameIdItem> nakliyekod = null;

    Boolean _Multi = false;
    int _Type = 0;
    int _dialogResult = 0;
    int _TypeFilter = 0;
    int pDefaultDocTraId = 0;
    String pDefaultDocTraCode = "";
    Boolean pDefaultDocTraTransfer = false;

    Boolean pIsUseDocNoWaybill = false;

    String _xNakliyeSekli = "";
    int _xNakliyeSekliId = 0;
    String _xNakliyeKodu = "";
    int _xNakliyeKoduId = 0;
    String _xIrsaliyeKodu = "";
    Date _xIrsaliyeTarihi = null;
    String _xIrsaliyeNo = "";
    String _xIrsaliyeSeri = "";
    String _xIrsaliyeSira = "";
    String _xIrsaliyeKoduId = "";
    Boolean _xPrint = false;
    Boolean _xIsTransfer = false;    //İrsaliye transfer mi
    int _xAgainstWhouseId = 0; //İrsaliye transfer ise hedef depo
    String _xAgainstWhouse = "";

    String _xNote1 = ""; //İrsaliye Note1
    String _xNote2 = ""; //İrsaliye Note2
    String _xNote3 = ""; //İrsaliye Note3

    private int _VehicleId = 0;
    private String _LicencePlate = "";
    private String _DriverName = "";
    private String _DriverFamilyName = "";
    private String _DriverIdentifyNo = "";
    private String _DriverGsmNo = "";
    private String _TransportEquipment = "";
    private String _ShippingDesc1 = "";

    EditText Tx_VehicleCode, Tx_LicencePlate;
    EditText Tx_IrsaliyeNo, Tx_IrsaliyeKodu, Dt_IrsaliyeTarihi, Tx_IrsaliyeSeri, Tx_IrsaliyeSira, Tx_Note1, Tx_Note2, Tx_Note3;
    CheckBox cbPrint;
    Spinner Cbo_Nakliye, Cbo_NakliyeKod;
    private PalletShipmentActivity activity;

    public DialogIrsaliye(@NonNull @NotNull Context context) {
        super(context);
        if (context instanceof PalletShipmentActivity) {
            activity = (PalletShipmentActivity) context;
        }
    }

    public DialogIrsaliye(@NonNull @NotNull Context context, Boolean _MultiSelect, int _pType, int _pTypeFilter, int _DefaultDocTraId, String _DefaultDocTraCode, Boolean _DefaultDocTraTransfer) {
        super(context);

        _Multi = _MultiSelect;
        _Type = _pType;
        _TypeFilter = _pTypeFilter;
        pDefaultDocTraId = _DefaultDocTraId;
        pDefaultDocTraCode = _DefaultDocTraCode;
        pDefaultDocTraTransfer = _DefaultDocTraTransfer;

        ShowAgainstWhouseCode(pDefaultDocTraTransfer);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_irsaliye);

        getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        Tx_IrsaliyeNo = findViewById(R.id.Tx_IrsaliyeNo);
        cbPrint = findViewById(R.id.cbPrint);
        Cbo_Nakliye = findViewById(R.id.Cbo_Nakliye);
        Cbo_NakliyeKod = findViewById(R.id.Cbo_NakliyeKod);
        Tx_IrsaliyeKodu = findViewById(R.id.Tx_IrsaliyeKodu);
        Dt_IrsaliyeTarihi = findViewById(R.id.Dt_IrsaliyeTarihi);
        Tx_Note1 = findViewById(R.id.Tx_Note1);
        Tx_Note2 = findViewById(R.id.Tx_Note2);
        Tx_Note3 = findViewById(R.id.Tx_Note3);

        Tx_VehicleCode = findViewById(R.id.Tx_VehicleCode);
        Tx_LicencePlate = findViewById(R.id.Tx_LicencePlate);

        vehicle_layout = findViewById(R.id.vehicle_layout);
//        vehicle_layout.setVisibility(View.GONE);

        Dt_IrsaliyeTarihi.setText(new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date()));
        _xIrsaliyeTarihi = new Date();

        Tx_IrsaliyeNo.setText(android.os.Process.myPid() + new SimpleDateFormat("ddMMyy", Locale.getDefault()).format(new Date()));


        findViewById(R.id.btn_IrsaliyeTarihi).setOnClickListener(v -> {

            // Şimdiki zaman bilgilerini alıyoruz. güncel yıl, güncel ay, güncel gün.
            final Calendar calendar = Calendar.getInstance();
            int yil = calendar.get(Calendar.YEAR);
            int ay = calendar.get(Calendar.MONTH);
            int gun = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(getContext(),
                    (view, year, month, dayOfMonth) -> {
                        // ay değeri 0 dan başladığı için (Ocak=0, Şubat=1,..,Aralık=11)
                        // değeri 1 artırarak gösteriyoruz.
                        month += 1;
                        Dt_IrsaliyeTarihi.setText(dayOfMonth + "." + month + "." + year);
                        String tempdate = dayOfMonth + "/" + month + "/" + year;
                        try {
                            _xIrsaliyeTarihi = new SimpleDateFormat("dd/MM/yyyy").parse(tempdate);
                        } catch (ParseException e) {              // Insert this block.
                            e.printStackTrace();
                        }

                    }, yil, ay, gun);

            dpd.setButton(DatePickerDialog.BUTTON_POSITIVE, "Seç", dpd);
            dpd.setButton(DatePickerDialog.BUTTON_NEGATIVE, "İptal", dpd);
            dpd.show();

        });

        findViewById(R.id.button_VehicleCode).setOnClickListener(view -> {
            Intent intent = new Intent(getContext(), selectVehicleActivity.class);
            activity.startActivityForResult(intent, 18);
        });

        findViewById(R.id.Btn_MakeWayBill_dialog_irsaliye).setOnClickListener(view -> {

            if (pIsUseDocNoWaybill == false && Tx_IrsaliyeNo.getText().toString().length() == 0) {
                ScreenHelper.showAlert(getContext(), "Belge Numarası Parametrelerinde [İrsaliye] İçin Kullanım işaretli olmadığından İrsaliye Numarası Girişi Zorunludur", "Upps!");
                return;
            }
            if (Dt_IrsaliyeTarihi.getText().toString().length() == 0) {
                return;
            }
            /*  foreach (Control obj in this.Controls)
        {
            if (obj.Tag == null) continue;

            if (obj.Tag.ToString() == "Lbl_WaybillNumber") continue;
            if (_Type == 1 && obj.Tag.ToString() == "Lbl_ShippingType") continue;

            if (obj.Tag.ToString() != "" && obj.Text.ToString() == "")
            {
                string _MessageStr = Classes.SysDefinitions.ResMan.GetString("Msg_InfoIncorrect");
                MessageBox.Show(Classes.SysDefinitions.ResMan.GetString(obj.Tag.ToString()) + _MessageStr);
                return;
            }

        }*/
//            _xNakliyeSekli = Cbo_Nakliye.getSelectedItem() != null ? Cbo_Nakliye.getSelectedItem().toString() : "";
//            _xNakliyeKodu = Cbo_NakliyeKod.getSelectedItem() != null ? Cbo_NakliyeKod.getSelectedItem().toString() : "";
//                _xIrsaliyeTarihi = DateTime.ParseExact(Dt_IrsaliyeTarihi.Text, "dd.MM.yyyy", null);
            _xIrsaliyeSira = Tx_IrsaliyeSira != null ? Tx_IrsaliyeSira.getText().toString() : "";
            _xIrsaliyeSeri = Tx_IrsaliyeSeri != null ? Tx_IrsaliyeSeri.getText().toString() : "";
            _xIrsaliyeNo = Tx_IrsaliyeNo != null ? Tx_IrsaliyeNo.getText().toString() : "";
//                _xIrsaliyeKodu = Tx_IrsaliyeKodu != null ? Tx_IrsaliyeKodu.getText().toString() : "";
//                _xIrsaliyeKoduId = Tx_IrsaliyeKodu != null ? Tx_IrsaliyeKodu.getText().toString() : "";
            if (Cbo_Nakliye.getSelectedItem() != null && nakliye != null) {
                NameIdItem nak = nakliye.get(Cbo_Nakliye.getSelectedItemPosition());
                _xNakliyeSekliId = nak.getId();
                _xNakliyeSekli = nak.getName();
            }
//                _xNakliyeSekliId = String.valueOf(Cbo_Nakliye.getSelectedItemId());
            if (Cbo_NakliyeKod.getSelectedItem() != null && nakliyekod != null) {
                NameIdItem kod = nakliyekod.get(Cbo_NakliyeKod.getSelectedItemPosition());
                _xNakliyeKoduId = kod.getId();
                _xNakliyeKodu = kod.getName();
            }

            if (vehicle != null) {
                _VehicleId = vehicle.getVehicleId();
                _LicencePlate = vehicle.getLicensePlate();
            }

            _DriverName = ((EditText) findViewById(R.id.Tx_DriverName)).getText().toString();
            _DriverIdentifyNo = ((EditText) findViewById(R.id.Tx_DriverIdentifyNo)).getText().toString();
            _DriverFamilyName = ((EditText) findViewById(R.id.Tx_DriverFamilyName)).getText().toString();
            _DriverGsmNo = ((EditText) findViewById(R.id.Tx_DriverGsmNo)).getText().toString();
            _TransportEquipment = ((EditText) findViewById(R.id.Tx_TransportEquipment)).getText().toString();

            _xNote1 = Tx_Note1.getText().toString();
            _xNote2 = Tx_Note2.getText().toString();
            _xNote3 = Tx_Note3.getText().toString();

            _xPrint = cbPrint.isChecked();

//                if (_xNakliyeSekli == null) _xNakliyeSekli = "";
//                if (_xNakliyeKodu == null) _xNakliyeKodu = "";
//                if (_xIrsaliyeSira == null) _xIrsaliyeSira = "";
//                if (_xNakliyeSekliId == null) _xNakliyeSekli = "";
//                if (_xNakliyeKoduId == null) _xNakliyeSekli = "";
//                if (_xIrsaliyeNo == null) _xIrsaliyeNo = "";
//                if (_xIrsaliyeKodu == null) _xIrsaliyeKodu = "";

            if (_xNote1 == null) _xNote1 = "";
            if (_xNote2 == null) _xNote2 = "";
            if (_xNote3 == null) _xNote3 = "";

            _dialogResult = 1;

            dismiss();
        });

        findViewById(R.id.Btn_Cancel_dialog_irsaliye).setOnClickListener(view -> {
            _xNakliyeKoduId = 0;
            _xIrsaliyeKodu = "";
            _xIrsaliyeNo = "";
            _xIrsaliyeSeri = "";
            _xIrsaliyeTarihi = null;
            _xIrsaliyeSira = "";
            _xNakliyeKodu = "";
            _xNakliyeSekli = "";
            _xIrsaliyeKoduId = "";
            _xNote1 = "";
            _xNote2 = "";
            _xNote3 = "";
            _xAgainstWhouseId = 0;
            _dialogResult = 0;
            dismiss();
        });

        findViewById(R.id.button_Vehicle_Show).setOnClickListener(view -> {
            if (vehicle_layout.getTag() != null) {
                vehicle_layout.setVisibility(View.GONE);
                vehicle_layout.setTag(null);
            } else {
                vehicle_layout.setVisibility(View.VISIBLE);
                vehicle_layout.setTag(1);
            }
        });

        findViewById(R.id.btnSearchDoctra).setOnClickListener(view -> {

            if (activity != null) {
                Intent intent = new Intent(getContext(), SelectDoctra.class);
                intent.putExtra("doctraType", 2);
                activity.startActivityForResult(intent, 2);
            } else {
                Intent intent = new Intent(getContext(), SelectDoctra.class);
                intent.putExtra("doctraType", 2);
                PackageConsignmentActivity.getInstance().startActivityForResult(intent, 2);
            }
        });

        findViewById(R.id.btnSearchWhouse).setOnClickListener(view -> {
            if (activity != null) {
                Intent intent = new Intent(getContext(), SelectBranchWhouse.class);
                activity.startActivityForResult(intent, 6);
            } else {
                Intent intent = new Intent(getContext(), SelectBranchWhouse.class);
                PackageConsignmentActivity.getInstance().startActivityForResult(intent, 6);
            }
        });

        GetTransportTypes();

        if (referralInfo != null) {
            Tx_VehicleCode.setText(referralInfo.getVehicle_desc());
            Tx_LicencePlate.setText(referralInfo.getLicense_plate());
            ((EditText) findViewById(R.id.Tx_DriverName)).setText(referralInfo.getDriver_name());
            ((EditText) findViewById(R.id.Tx_DriverIdentifyNo)).setText(referralInfo.getDriver_identify_no());
            ((EditText) findViewById(R.id.Tx_DriverFamilyName)).setText(referralInfo.getDriver_family_name());
            ((EditText) findViewById(R.id.Tx_DriverGsmNo)).setText(referralInfo.getDriver_gsm_no());
            ((EditText) findViewById(R.id.Tx_TransportEquipment)).setText(referralInfo.getTransport_equipment());
            ((EditText) findViewById(R.id.Tx_ShippingDesc1)).setText(referralInfo.getShipping_desc1());
        }

    }

    private void ShowAgainstWhouseCode(Boolean xshow) {
        if (xshow) {
            findViewById(R.id.TxAgainstWhouseCode_dialog_irsaliye).setVisibility(View.VISIBLE);
        } else {
            _xIsTransfer = false;
            _xAgainstWhouseId = 0;
            findViewById(R.id.TxAgainstWhouseCode_dialog_irsaliye).setVisibility(View.GONE);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            default:
                dismiss();
                break;
        }
        dismiss();
    }

    public Boolean get_Multi() {
        return _Multi;
    }

    public int get_Type() {
        return _Type;
    }

    public int get_TypeFilter() {
        return _TypeFilter;
    }

    public int getpDefaultDocTraId() {
        return pDefaultDocTraId;
    }

    public String getpDefaultDocTraCode() {
        return pDefaultDocTraCode;
    }

    public Boolean getpDefaultDocTraTransfer() {
        return pDefaultDocTraTransfer;
    }

    public Boolean getpIsUseDocNoWaybill() {
        return pIsUseDocNoWaybill;
    }

    public String get_xNakliyeSekli() {
        return _xNakliyeSekli;
    }

    public int get_xNakliyeSekliId() {
        return _xNakliyeSekliId;
    }

    public String get_xNakliyeKodu() {
        return _xNakliyeKodu;
    }

    public int get_xNakliyeKoduId() {
        return _xNakliyeKoduId;
    }

    public String get_xIrsaliyeKodu() {
        return _xIrsaliyeKodu;
    }

    public Date get_xIrsaliyeTarihi() {
        return _xIrsaliyeTarihi;
    }

    public String get_xIrsaliyeNo() {
        return _xIrsaliyeNo;
    }

    public String get_xIrsaliyeSeri() {
        return _xIrsaliyeSeri;
    }

    public String get_xIrsaliyeSira() {
        return _xIrsaliyeSira;
    }

    public String get_xIrsaliyeKoduId() {
        return _xIrsaliyeKoduId;
    }

    public Boolean get_xPrint() {
        return _xPrint;
    }

    public Boolean get_xIsTransfer() {
        return _xIsTransfer;
    }

    public int get_xAgainstWhouseId() {
        return _xAgainstWhouseId;
    }

    public String get_xNote1() {
        return _xNote1;
    }

    public String get_xNote2() {
        return _xNote2;
    }

    public String get_xNote3() {
        return _xNote3;
    }

    public int get_VehicleId() {
        return _VehicleId;
    }

    public String get_LicencePlate() {
        return _LicencePlate;
    }

    public String get_DriverName() {
        return _DriverName;
    }

    public String get_DriverFamilyName() {
        return _DriverFamilyName;
    }

    public String get_DriverIdentifyNo() {
        return _DriverIdentifyNo;
    }

    public String get_DriverGsmNo() {
        return _DriverGsmNo;
    }

    public String get_TransportEquipment() {
        return _TransportEquipment;
    }

    public String get_ShippingDesc1() {
        return _ShippingDesc1;
    }

    private void GetTransportTypes() {
        try {

            activity.getProgress(true).show();

            SelectParam param = new SelectParam();
            param.setToken(activity.getToken());
            param.setAction("GetTransportTypesMethod");

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    activity.getProgress(false).dismiss();
                    new Handler(Looper.getMainLooper()).post(() -> activity.getMainHelper().CallAlertMessage(activity, e.getMessage()));
                }

                @Override
                public void onResponse(Object jsonresult) {
                    activity.getProgress(false).dismiss();
                    if (jsonresult != null) {
                        final JsonResult<TransportTypesInf> result = (JsonResult<TransportTypesInf>) jsonresult;
                        activity.runOnUiThread(() -> {
                            if (result.getStatus() && result.getValues() != null) {
                                int index1 = -1;
                                int index2 = -1;
                                TransportTypesInf resp = result.getValues();
                                nakliye = resp.getTransportTypes();
                                if (nakliye != null && nakliye.size() > 0) {
                                    List<String> items1 = new ArrayList<>();
                                    for (int loop = 0; loop < nakliye.size(); loop++) {
                                        items1.add(nakliye.get(loop).getName());
                                        if (referralInfo != null && nakliye.get(loop).getId() == referralInfo.getTransport_type_id())
                                            index1 = loop;
                                    }
                                    ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(activity, android.R.layout.simple_list_item_1, items1);
                                    Cbo_Nakliye.setAdapter(adapter1);
                                    Cbo_Nakliye.setFocusable(true);
                                    Cbo_Nakliye.setFocusableInTouchMode(true);
                                    Cbo_Nakliye.setSelection(index1);
                                }
                                nakliyekod = resp.getTransporters();
                                if (nakliyekod != null && nakliyekod.size() > 0) {
                                    List<String> items2 = new ArrayList<>();
                                    for (int loop = 0; loop < nakliyekod.size(); loop++) {
                                        items2.add(nakliyekod.get(loop).getName());
                                        if (referralInfo != null && nakliyekod.get(loop).getId() == referralInfo.getTransporter_id())
                                            index2 = loop;
                                    }
                                    ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(activity, android.R.layout.simple_list_item_1, items2);
                                    Cbo_NakliyeKod.setAdapter(adapter2);
                                    Cbo_NakliyeKod.setFocusable(true);
                                    Cbo_NakliyeKod.setFocusableInTouchMode(true);
                                    Cbo_NakliyeKod.setSelection(index2);
                                }
                            }
                        });
                    }
                }
            }, TransportTypesInf.class); /*new TypeToken<JsonResult<List<NameIdItem>>>() {
            }.getType());*/

        } catch (Exception exception) {
            exception.printStackTrace();
            activity.getMainHelper().CallAlertMessage(activity, exception.getMessage());
        }
    }

    public ReferralInfo getReferralInfo() {
        return referralInfo;
    }

    public void setReferralInfo(ReferralInfo referralInfo) {
        this.referralInfo = referralInfo;
    }

    public int get_dialogResult() {
        return _dialogResult;
    }

    public void set_dialogResult(int _dialogResult) {
        this._dialogResult = _dialogResult;
    }

    //    @Override
//    public void onResult(ServiceResultModel<SelectModel> serviceResult) {
//        if (serviceResult != null) {
//            selected = serviceResult.Result;
//            if (serviceResult.Result.master_id == 0) {
//                _xIrsaliyeKodu = selected != null ? selected.code : "";
//                _xIrsaliyeKoduId = String.valueOf(selected != null ? selected.id : 0);
//                ((EditText) findViewById(R.id.Tx_IrsaliyeKodu)).setText(selected.getCode());
//            } else {
//                _xAgainstWhouse = selected != null ? selected.code : "";
//                _xAgainstWhouseId = selected != null ? selected.id : 0;
//                ((EditText) findViewById(R.id.Tx_AgainstWhouse)).setText(selected.getCode());
//            }
//        }
//    }

    @Override
    public void onDocTraResult(DoctraModel doctraModel) {
        selected = doctraModel;
        _xIrsaliyeKodu = selected != null ? selected.DOC_TRA_CODE : "";
        _xIrsaliyeKoduId = String.valueOf(selected != null ? selected.DOC_TRA_ID : 0);
        ((EditText) findViewById(R.id.Tx_IrsaliyeKodu)).setText(selected.DOC_TRA_CODE);
        if (selected.getIS_TRANSFER() == 1) {
            findViewById(R.id.TxAgainstWhouseCode_dialog_irsaliye).setVisibility(View.VISIBLE);
        }
//        if (selected.)
//        if (doctraModel.master_id == 0) {
//            _xIrsaliyeKodu = selected != null ? selected.code : "";
//            _xIrsaliyeKoduId = String.valueOf(selected != null ? selected.id : 0);
//            ((EditText) findViewById(R.id.Tx_IrsaliyeKodu)).setText(selected.getCode());
//        } else {
//            _xAgainstWhouse = selected != null ? selected.code : "";
//            _xAgainstWhouseId = selected != null ? selected.id : 0;
//            ((EditText) findViewById(R.id.Tx_AgainstWhouse)).setText(selected.getCode());
//        }
    }

    @Override
    public void onVehicleResult(VehicleModel vehicleModel) {
        vehicle = vehicleModel;
        Tx_VehicleCode.setText(vehicle.getDescription());
        Tx_LicencePlate.setText(vehicle.getLicensePlate());
        ((EditText) findViewById(R.id.Tx_DriverName)).setText(vehicle.getDriverName());
        ((EditText) findViewById(R.id.Tx_DriverIdentifyNo)).setText(vehicle.getDriverIdentifyNo());
        ((EditText) findViewById(R.id.Tx_DriverFamilyName)).setText(vehicle.getDriverFamilyName());
        ((EditText) findViewById(R.id.Tx_DriverGsmNo)).setText(vehicle.getDriverGsmNo());
    }
}
