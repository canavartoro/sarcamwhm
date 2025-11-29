package com.uyumsoft.sarcamwhm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;

import androidx.annotation.NonNull;

import com.google.gson.Gson;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectCoEntity;
import com.uyumsoft.sarcamwhm.activities.packageconsignment.PackageConsignmentActivity;
import com.uyumsoft.sarcamwhm.adapters.SevkSecimAdapter;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.interfaces.OnRequestEventListener;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.OrderM;
import com.uyumsoft.sarcamwhm.models.ReferralOrder;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.jetbrains.annotations.NotNull;
import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class DialogSevkSecim extends Dialog implements
        android.view.View.OnClickListener, OnRequestEventListener<CoEntityModel> {

    private String selectedKey = null;
    CoEntityModel selectedCoEntity;
    ArrayList<ReferralOrder> selectedOrders;
    ArrayList<String> selectedOrderIds;
    ArrayList<String> selectedorderCodes;

    ListView listView;

    public DialogSevkSecim(@NonNull @NotNull Context context) {
        super(context);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_sevk_secim);

        getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        listView = findViewById(R.id.list_dialog_sevk_secim);
        ArrayList<ReferralOrder> records = new ArrayList<>();
        SevkSecimAdapter adapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), records);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
//                SevkSecimAdapter adapter = (SevkSecimAdapter) listView.getAdapter();
//                ReferralOrder selectedRecord = adapter.getItem(position);
            }
        });

        findViewById(R.id.Btn_Cancel_dialog_sevk_secim).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedKey = null;
                dismiss();
            }
        });

        findViewById(R.id.btnRefresh_dialog_sevk_secim).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getOrders();
            }
        });

        findViewById(R.id.btnCari_dialog_sevk_secim).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PackageConsignmentActivity.getInstance().getApplicationContext(), SelectCoEntity.class);
                PackageConsignmentActivity.getInstance().startActivityForResult(intent, 1);
            }
        });

        findViewById(R.id.Btn_Ok_dialog_sevk_secim).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    selectedOrders = new ArrayList<>();
                    selectedOrderIds = new ArrayList<>();
                    selectedorderCodes = new ArrayList<>();
                    SevkSecimAdapter orderMAdapter = ((SevkSecimAdapter) listView.getAdapter());
                    if (orderMAdapter != null && orderMAdapter.getCount() > 0) {

                        Integer lastEntityId = 0;
                        Boolean lEntityCheck = PackageConsignmentActivity.getInstance().getPreferences().getString("Frm_PaletSevk-MUSTERI_KONTROL", "").equals("True");

                        for (int i = 0; i < orderMAdapter.getCount(); i++) {
                            ReferralOrder referralOrder = orderMAdapter.getItem(i);
                            if (referralOrder.getSelect()) {
                                if (lEntityCheck) {
                                    if (lastEntityId != 0 && lastEntityId != referralOrder.getEntityId()) {
                                        PackageConsignmentActivity.getInstance().getMainHelper().CallAlertMessage(PackageConsignmentActivity.getInstance(), "Seçtiğiniz siparişler birden fazla müşteriye ait olamaz. ");
                                        selectedOrders.clear();
                                        selectedOrderIds.clear();
                                        selectedorderCodes.clear();
                                        return;
                                    } else {
                                        lastEntityId = referralOrder.getEntityId();
                                    }
                                }
                                selectedOrderIds.add(String.valueOf(referralOrder.getOrderMId()));
                                selectedorderCodes.add(referralOrder.getDocNo());
                                selectedOrders.add(referralOrder);
                            }
                        }
                        dismiss();
                    }
                } catch (Exception exception) {
                    exception.printStackTrace();
                    PackageConsignmentActivity.getInstance().getMainHelper().CallAlertMessage(PackageConsignmentActivity.getInstance(), exception.getMessage());
                }
            }
        });
    }

    private void getOrders() {

        PackageConsignmentActivity.getInstance().getProgress(true).show();

        Gson gson = PackageConsignmentActivity.getInstance().getGson().create();
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.toJson(PackageConsignmentActivity.getInstance().getToken()));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");

        if (selectedCoEntity != null) {
//            filter.entity_id = selectedCoEntity.getEntityId();
            filter.searchText = "*" + selectedCoEntity.getEntityName();
        }

        if (PackageConsignmentActivity.getInstance().getWhouseModel() != null)
            filter.filterId = PackageConsignmentActivity.getInstance().getWhouseModel().WhouseId;
        else
            filter.filterId = PackageConsignmentActivity.getInstance().getToken().getWhouseId();

        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<ReferralOrder> t = new QueryHelper<ReferralOrder>(new OnCustomQueryEventListener<ReferralOrder>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ReferralOrder>> result) {
                SevkSecimAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        myAdapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), result.Result);

                    } else {
                        myAdapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), new ArrayList<ReferralOrder>());
                        ScreenHelper.showAlert(PackageConsignmentActivity.getInstance(), result.ErrorMessage, "Hata");
                    }
                } else {
                    myAdapter = new SevkSecimAdapter(PackageConsignmentActivity.getInstance(), new ArrayList<ReferralOrder>());
                    ScreenHelper.showAlert(PackageConsignmentActivity.getInstance(), "Sonuca ulaşılamadı tekrar deneyiniz.", "Hata");
                }
                listView.setAdapter(myAdapter);
                if (PackageConsignmentActivity.getInstance().getProgress(false) != null)
                    PackageConsignmentActivity.getInstance().getProgress(false).dismiss();
            }
        }, PackageConsignmentActivity.getInstance().getMainHelper());
//        progress.show();
        t.getList("GetReferralOrders", piList, ReferralOrder.class);
    }

    public ArrayList<ReferralOrder> getSelectedOrders() {
        return selectedOrders;
    }

    public ArrayList<String> getSelectedOrderIds() {
        return selectedOrderIds;
    }

    public ArrayList<String> getSelectedorderCodes() {
        return selectedorderCodes;
    }

    public void setCoEntity(CoEntityModel entity) {
        selectedCoEntity = entity;
        if (selectedCoEntity != null) {
            ((EditText) findViewById(R.id.Tx_Entity_dialog_sevk_secim)).setText(selectedCoEntity.EntityCode + " " + selectedCoEntity.EntityName);
            getOrders();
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

    @Override
    public void onResult(ServiceResultModel<CoEntityModel> serviceResult) {
        if (serviceResult != null) {
            selectedCoEntity = serviceResult.Result;
        }
    }
}
