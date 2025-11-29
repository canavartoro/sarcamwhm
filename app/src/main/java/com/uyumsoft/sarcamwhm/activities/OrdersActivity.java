package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.OrdersAdapter;
import com.uyumsoft.sarcamwhm.dialogs.DialogOrders;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.CoEntityModel;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.OrderM;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OrdersActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    ListView listView = null;
    ProgressDialog progress;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    UserModel currentUser;
    MobileToken token;
    private CoEntityModel selectedCoEntity;
    private Boolean IsConsignment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
        mainPrefsEditor = mainPreferences.edit();
        if (mainPreferences.getString("user", "") != null) {
            currentUser = new Gson().fromJson(mainPreferences.getString("user", ""), UserModel.class);
        }
        if (!mainPreferences.getString("token", "").equals("")) {
            token = new Gson().fromJson(mainPreferences.getString("token", ""), MobileToken.class);
        }

        Bundle bundle = getIntent().getExtras();
        IsConsignment = bundle.getBoolean("IsConsignment");
        selectedCoEntity = (CoEntityModel) bundle.getSerializable("selectedCoEntity");

        ((Button) findViewById(R.id.btncloseorders)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setResult(0);
                finish();
            }
        });
        ((Button) findViewById(R.id.btnokorders)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OrdersAdapter ordersAdapter = (OrdersAdapter) listView.getAdapter();
                if (ordersAdapter.getCount() > 0) {
                    List<OrderM> recordList = ordersAdapter.getItems();
                    List<Integer> records = new ArrayList<>();
                    for (int i = 0; i < recordList.size(); i++) {
                        if (recordList.get(i).getSelect()) {
                            records.add(recordList.get(i).getOrderMId());
                        }
                    }

                    Intent data = new Intent();
                    data.putExtra("records", records.toArray(new Integer[]{}));
//                    data.putExtra("records",new Gson().toJson(model));
                    setResult(202, data);
                    finish();

//                    List<OrderM> records = recordList.stream().filter(order->order.getSelect()).collect(Collectors.<OrderM>toList());
                }
            }
        });

        listView = findViewById(R.id.listVieworders);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {


            }
        });

        progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);

        GetOrders();
    }

    public void GetOrders() {
        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel("");
        filter.entity_id = selectedCoEntity.EntityId;
        filter.branch_id = token.getBranchId();
        if (IsConsignment) {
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
                if (result != null) {
                    if (result.Success) {
                        myAdapter = new OrdersAdapter(OrdersActivity.this, result.Result);

                    } else {
                        myAdapter = new OrdersAdapter(OrdersActivity.this, new ArrayList<OrderM>());
                        ScreenHelper.showAlert(OrdersActivity.this, result.ErrorMessage, "Hata");
                    }
                } else {
                    myAdapter = new OrdersAdapter(OrdersActivity.this, new ArrayList<OrderM>());
                    ScreenHelper.showAlert(OrdersActivity.this, "Sonuca ulaşılamadı tekrar deneyiniz.", "Hata");
                }
                listView.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
            }
        }, mainHelper);
//        progress.show();
        t.getList("GetOrderList", piList, OrderM.class);
    }
}
