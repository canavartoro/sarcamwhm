package com.uyumsoft.sarcamwhm.dialogs;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.PurchaseOrderDetailProcess;
import com.uyumsoft.sarcamwhm.adapters.OrdersAdapter;
import com.uyumsoft.sarcamwhm.adapters.PurchaseOrderDProcessAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.OrderM;
import com.uyumsoft.sarcamwhm.models.PurchaseOrderDModel;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;


public class DialogOrders extends Dialog implements View.OnClickListener {

    ListView listView = null;
    ProgressDialog progress;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    UserModel currentUser;
    MobileToken token;
    private CoEntityModel selectedCoEntity;
    private Boolean isConsignment;

    public DialogOrders(Context context) {
        super(context);
        setCancelable(false);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.dialog_orders);

        ((Button) findViewById(R.id.btncloseorders)).setOnClickListener(this);
        ((Button) findViewById(R.id.btnokorders)).setOnClickListener(this);

        listView = findViewById(R.id.listVieworders);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {


            }
        });

        setOnShowListener(new OnShowListener() {
            @Override
            public void onShow(DialogInterface dialog) {
                Rect fgPadding = new Rect();
                DialogOrders.this.getWindow().getDecorView().getBackground().getPadding(fgPadding);
                DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
                int height = metrics.heightPixels - fgPadding.top - fgPadding.bottom;
                int width = metrics.widthPixels - fgPadding.top - fgPadding.bottom;

                // Set dialog's dimensions
                DialogOrders.this.getWindow().setLayout(width, height);

            }
        });

        /*progress = new ProgressDialog(getContext());
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);*/

        GetOrders();


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btncloseorders:
                dismiss();
                break;
            case R.id.btnokorders:
                break;
        }
    }

    public void GetOrders() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(getToken()));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.entity_id = getSelectedCoEntity().EntityId;
        filter.branch_id = getToken().getBranchId();
        if (isConsignment) {
            filter.purchaseSales = 2;
        } else {
            filter.purchaseSales = 1;
        }
        pi = new PropertyInfo();
        pi.setName("filterJson");
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);

        QueryHelper<OrderM> t = new QueryHelper<OrderM>(new OnCustomQueryEventListener<OrderM>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<OrderM>> result) {
                OrdersAdapter myAdapter;
               /*if (result != null) {
                    if (result.Success) {
                        myAdapter = new OrdersAdapter(getOwnerActivity(), result.Result);

                    } else {
                        myAdapter = new OrdersAdapter(getOwnerActivity(), new ArrayList<OrderM>());
                        ScreenHelper.showAlert(getContext(),result.ErrorMessage,"Hata");
                    }
                } else {
                    myAdapter = new OrdersAdapter(getOwnerActivity(), new ArrayList<OrderM>());
                    ScreenHelper.showAlert(getContext(),"Sonuca ulaşılamadı tekrar deneyiniz.","Hata");
                }*/
//                listView.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
//        progress.show();
        t.getList("GetOrderList", piList, OrderM.class);
    }

    public UserModel getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(UserModel currentUser) {
        this.currentUser = currentUser;
    }

    public MobileToken getToken() {
        return token;
    }

    public void setToken(MobileToken token) {
        this.token = token;
    }

    public CoEntityModel getSelectedCoEntity() {
        return selectedCoEntity;
    }

    public void setSelectedCoEntity(CoEntityModel selectedCoEntity) {
        this.selectedCoEntity = selectedCoEntity;
    }

    public Boolean getConsignment() {
        return isConsignment;
    }

    public void setConsignment(Boolean consignment) {
        isConsignment = consignment;
    }
}
