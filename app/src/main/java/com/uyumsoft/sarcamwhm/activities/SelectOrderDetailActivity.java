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
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.adapters.SelectOrderDAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.PackageDetailModel;
import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;
import com.uyumsoft.sarcamwhm.models.UserModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class SelectOrderDetailActivity extends AppCompatActivity {

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();
    ProgressDialog progress;
    UserModel currentUser;
    MobileToken token;
    Bundle beforeBundle;

    List<ReferralOrderDetail> selectList;
    ListView listViewOrderD;
    EditText editOrderDSearch;
    Button btnOrderDSearch;
    String methodName;
    String packageD;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_order_detail);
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
        beforeBundle = getIntent().getExtras();
        packageD = beforeBundle.getString("packageD");

        methodName = "GetOrderDList";

        listViewOrderD = findViewById(R.id.listViewReferralOrder);
        editOrderDSearch = findViewById(R.id.editReferralOrderSearch);
        editOrderDSearch.setOnKeyListener(new View.OnKeyListener() {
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
        btnOrderDSearch = findViewById(R.id.btnReferralOrderSearch);
        btnOrderDSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getList();
            }
        });
        listViewOrderD.setClickable(true);
        listViewOrderD.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                ReferralOrderDetail model = selectList.get(position);
                android.content.Intent data = new Intent();
                data.putExtra("selectedOrderD", new Gson().toJson(model));
                data.putExtra("packageD", packageD);
                setResult(2, data);
                finish();
            }
        });
        getList();

    }

    public void getList() {
        PackageDetailModel Pack = gson.create().fromJson(packageD, PackageDetailModel.class);

        List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
        PropertyInfo pi = new PropertyInfo();
        pi.setName("tokenJson");
        pi.setValue(gson.create().toJson(token));
        pi.setType(String.class);
        piList.add(pi);
        ListFilterModel filter = new ListFilterModel(editOrderDSearch.getText().toString());
        pi = new PropertyInfo();
        pi.setName("filterJson");
        filter.co_id = token.getCoId();
        filter.item_id = Pack.ItemId;
        pi.setValue(gson.create().toJson(filter));
        pi.setType(String.class);
        piList.add(pi);
        QueryHelper<ReferralOrderDetail> t = new QueryHelper<ReferralOrderDetail>(new OnCustomQueryEventListener<ReferralOrderDetail>() {
            @Override
            public void generateListResult(ServiceResultModel<ArrayList<ReferralOrderDetail>> result) {
                SelectOrderDAdapter myAdapter;
                if (result != null) {
                    if (result.Success) {
                        selectList = result.Result;
                        myAdapter = new SelectOrderDAdapter(SelectOrderDetailActivity.this, result.Result);
                    } else {
                        myAdapter = new SelectOrderDAdapter(SelectOrderDetailActivity.this, new ArrayList<ReferralOrderDetail>());
                        mainHelper.CallToastMessage(getApplicationContext(), result.ErrorMessage);
                    }
                } else {
                    myAdapter = new SelectOrderDAdapter(SelectOrderDetailActivity.this, new ArrayList<ReferralOrderDetail>());
                    mainHelper.CallToastMessage(getApplicationContext(), "Sonuca ulaşılamadı tekrar deneyiniz.");
                }
                listViewOrderD.setAdapter(myAdapter);
                if (progress != null) progress.dismiss();
                editOrderDSearch.requestFocus();
                mainHelper.hideKeyboard(SelectOrderDetailActivity.this);
            }
        }, mainHelper);
        progress.show();
        t.getList(methodName, piList, ReferralOrderDetail.class);
    }
}