package com.uyumsoft.sarcamwhm.activities.sevkiyat;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectRafActivity;
import com.uyumsoft.sarcamwhm.activities.SelectSevkiyatActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.adapters.DetailsAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.interfaces.onPositiveListener;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetail;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetailInfo;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.PackageMInfo;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.SevkiyatInfo;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.List;

public class SevkiyatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_sevkiyat);
        BottomNavigationView navView = findViewById(R.id.nav_view);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        mainPreferences = getSharedPreferences("mainPrefs", MODE_PRIVATE);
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

        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_urun,
                R.id.navigation_adres,
                R.id.navigation_rafstok,
                R.id.navigation_okutulan,
                R.id.navigation_onerilen)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_sevkiyat);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController((BottomNavigationView) findViewById(R.id.nav_view), navController);

        Bundle bundle = getIntent().getExtras();
        if (bundle.getString("selectedSevk") != null) {
            selectedOrder = new Gson().fromJson(bundle.getString("selectedSevk"), SevkiyatInfo.class);
        } else {
            selectedOrder = SevkiyatActivity.getInstance().getSelectedOrder();
        }

        if (SevkiyatActivity.instance == null)
            SevkiyatActivity.instance = this;

        if (selectedOrder != null) {
            if (!selectedOrder.getActive()) { //IsActive
                ScreenHelper.showAlert(SevkiyatActivity.this, "Bu Cariye Sevkiyat Yapılamaz. İşlem iptal edilsin mi ?", "Uyarı", new onPositiveListener() {
                    @Override
                    public void onPositiveButton(int index, String item) {
                        finish();
                    }
                });
            }

            GetItemPickingDetails();
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 7) {
            if (data != null && !(data.getStringExtra("selectedRaf").toString().equals(""))) {
                BranchWhouseModel model = (BranchWhouseModel) gson.create().fromJson(data.getStringExtra("selectedRaf").toString(), BranchWhouseModel.class);
                if (model != null) {
                    txtRaf.setText(model.getWhouseCode());
                    setSelectedRaf(model);
                }
            }
        }
    }

    private void GetItemPickingDetails() {

        getProgress().show();

        SelectParam param = new SelectParam();
        param.setToken(token);
        param.setAction("GetItemPickingDetailsMethod");
        param.setDepotId(token.getWhouseId());
        param.setInfoId(selectedOrder.getId());

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<ItemPickingDetailInfo> result = (JsonResult<ItemPickingDetailInfo>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null) progress.dismiss();
                        if (result != null && result.getStatus() && result.getValues() != null) {
                            _Details = result.getValues().getDetails();
                            _Packages = result.getValues().getPackages();

                            DetailsAdapter adapter = new DetailsAdapter(SevkiyatActivity.this, _Details);
                            if (lvwItems != null) lvwItems.setAdapter(adapter);

                            if (_Packages != null) {
                                ArrayList<BranchWhouseModel> selectList = PackageMInfo.toWhouseList(_Packages);
                                SelectBranchWhouseAdapter adapter1 = new SelectBranchWhouseAdapter(SevkiyatActivity.this, selectList);
                                lvwPackages.setAdapter(adapter1);
                            }
                        } else {
                            getMainHelper().CallToastMessage(getApplicationContext(), result.getMessage());
                        }
                    }
                });
            }
        }, ItemPickingDetailInfo.class);
    }

    ProgressDialog progress;

    public ProgressDialog getProgress() {
        if (progress == null) {
            progress = new ProgressDialog(this);
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    public MobileToken getToken() {
        return token;
    }

    public MainHelper getMainHelper() {
        if (mainHelper == null) mainHelper = new MainHelper();
        return mainHelper;
    }

    public void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                getMainHelper().CallToastMessage(getApplicationContext(), message);
            }
        });
    }

    private SharedPreferences mainPreferences;
    private SharedPreferences.Editor mainPrefsEditor;
    Dialog dialog;
    GsonBuilder gson = new GsonBuilder();
    MainHelper mainHelper = new MainHelper();

    UserModel currentUser;
    MobileToken token;

    private EditText txtRaf;
    private ListView lvwItems;
    private ItemPickingDetail selectedPickingDetail;
    private PackageMInfo pinfo;
    private BranchWhouseModel _SelectedRaf;

    public ItemPickingDetail getSelectedPickingDetail() {
        return selectedPickingDetail;
    }

    public PackageMInfo getPackageInfo() {
        return pinfo;
    }

    public void setLvwItems(ListView listView) {
        lvwItems = listView;
        if (lvwItems != null) {
            lvwItems.setOnItemClickListener((adapterView, view, position, l) -> {
                if (_Details != null && _Details.size() > 0) {
                    selectedPickingDetail = _Details.get(position);
                    ((DetailsAdapter) lvwItems.getAdapter()).setSelectedIndex(position);
                }
            });
        }
    }

    private ListView lvwPackages;

    public void setLvwPackages(ListView listView) {
        lvwPackages = listView;
        if (lvwPackages != null) {
            lvwPackages.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                    if (_Packages != null && _Packages.size() > 0) {
                        pinfo = _Packages.get(position);
                        ((SelectBranchWhouseAdapter) lvwPackages.getAdapter()).setSelectedIndex(position);
                        _PackageDetail = new ArrayList<>();
                        if (_Details != null && _Details.size() > 0) {
                            for (int loop = 0; loop < _Details.size(); loop++) {
                                if (_Details.get(loop).getPackageTraMId() == pinfo.getPackageMId()) {
                                    _PackageDetail.add(_Details.get(loop));
                                }
                            }
                        }
                        DetailsAdapter adapter = new DetailsAdapter(SevkiyatActivity.this, _PackageDetail);
                        if (lvwPackageDetail != null) lvwPackageDetail.setAdapter(adapter);
                    }
                }
            });
        }

    }

    private ListView lvwPackageDetail;

    public void setLvwPackageDetail(ListView listView) {
        lvwPackageDetail = listView;
        if (lvwPackageDetail != null) {
            lvwPackageDetail.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                    if (_Packages != null && _Packages.size() > 0) {
                        pinfo = _Packages.get(position);
                        ((SelectBranchWhouseAdapter) lvwPackages.getAdapter()).setSelectedIndex(position);
                    }
                }
            });
        }
    }

    private static SevkiyatActivity instance = null;

    public static SevkiyatActivity getInstance() {
        return instance;
    }

    private SevkiyatInfo selectedOrder;

    public SevkiyatInfo getSelectedOrder() {
        return selectedOrder;
    }

    private List<ItemPickingDetail> _Details = null;
    private List<PackageMInfo> _Packages = null;
    private List<ItemPickingDetail> _PackageDetail = null;

    public List<ItemPickingDetail> getPackageDetail() {
        return _PackageDetail;
    }

    public void setPackageDetail(List<ItemPickingDetail> packageDetail) {
        _PackageDetail = packageDetail;
    }

    public List<ItemPickingDetail> getDetails() {
        return _Details;
    }


    public List<PackageMInfo> getPackages() {
        return _Packages;
    }

    public BranchWhouseModel getSelectedRaf() {
        return _SelectedRaf;
    }

    public void setSelectedRaf(BranchWhouseModel raf) {
        _SelectedRaf = raf;
    }

    public EditText getTxtRaf() {
        return txtRaf;
    }

    public void setTxtRaf(EditText txt) {
        txtRaf = txt;
        if (txtRaf != null) {
            txtRaf.setOnKeyListener(new View.OnKeyListener() {
                @Override
                public boolean onKey(View view, int keyCode, KeyEvent event) {
                    if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                        OnRafBarkod();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    private void OnRafBarkod() {
        String raf = txtRaf.getText().toString();
        if (raf == null || raf.length() == 0) return;

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("SelectRafMethod");
        prm.setToken(token);
        prm.setDepotId(token.getWhouseId());
        prm.setFilter(raf);

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                JsonResult<ArrayList<BranchWhouseModel>> result = (JsonResult<ArrayList<BranchWhouseModel>>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null)
                            progress.dismiss();
                        if (result.getStatus() && result.getValues() != null && result.getValues().size() > 0) {
                            _SelectedRaf = result.getValues().get(0);
                            txtRaf.setText(_SelectedRaf.getWhouseCode());
                        } else {
                            _SelectedRaf = null;
                            showMessage(result.getMessage());
                        }
                    }
                });
            }
        }, new TypeToken<JsonResult<List<BranchWhouseModel>>>() {
        }.getType());
    }

}