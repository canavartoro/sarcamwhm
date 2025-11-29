package com.uyumsoft.sarcamwhm.activities.sevkiyat.ui.urun;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.transition.Slide;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;

import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ToggleButton;

import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.activities.SelectRafActivity;
import com.uyumsoft.sarcamwhm.activities.SelectSevkiyatActivity;
import com.uyumsoft.sarcamwhm.activities.StokHareketiActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.SevkiyatActivity;
import com.uyumsoft.sarcamwhm.activities.sevkiyat.adapters.DetailsAdapter;
import com.uyumsoft.sarcamwhm.adapters.RafHareketDetayAdapter;
import com.uyumsoft.sarcamwhm.adapters.SelectBranchWhouseAdapter;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.BranchWhouseModel;
import com.uyumsoft.sarcamwhm.models.KmkTransferDInfo;
import com.uyumsoft.sarcamwhm.models.RafHareketD;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetail;
import com.uyumsoft.sarcamwhm.rest.ItemPickingDetailResult;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.PackageMInfo;
import com.uyumsoft.sarcamwhm.rest.RafHareketParam;
import com.uyumsoft.sarcamwhm.rest.RafSayimDetay;
import com.uyumsoft.sarcamwhm.rest.SaveItemPickingDetailParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.SevkiyatInfo;
import com.uyumsoft.sarcamwhm.rest.restClient;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SevkiyatUrunFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SevkiyatUrunFragment extends Fragment implements View.OnClickListener {

    private ToggleButton tglbtnDurum, tglbtnPaket, tglbtnPaketic;
    private FrameLayout frameDurum, framePaket, framePaketic;

    private ListView lvwPackages, lvwItems, lvwPackageDetail;

    public SevkiyatUrunFragment() {
    }

    public static SevkiyatUrunFragment newInstance(String param1, String param2) {
        SevkiyatUrunFragment fragment = new SevkiyatUrunFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    int height;
    private EditText txtItemCode, txtMiktar, txtRaf;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_sevkiyat_urun, container, false);

        ((TextView) root.findViewById(R.id.lblSevkEmri_sevkiyat_urun)).setText(SevkiyatActivity.getInstance().getSelectedOrder().getSevkEmriNo());
        ((TextView) root.findViewById(R.id.lblMusteri_sevkiyat_urun)).setText(SevkiyatActivity.getInstance().getSelectedOrder().getClient());
        tglbtnDurum = root.findViewById(R.id.tglbtn_durum);
        tglbtnDurum.setOnClickListener(this);
        tglbtnPaket = root.findViewById(R.id.tglbtn_paket);
        tglbtnPaket.setOnClickListener(this);
        tglbtnPaketic = root.findViewById(R.id.tglbtn_paketic);
        tglbtnPaketic.setOnClickListener(this);

        frameDurum = root.findViewById(R.id.frame_durum);
        framePaket = root.findViewById(R.id.frame_paket);
        framePaketic = root.findViewById(R.id.frame_paketicerik);


        frameDurum.setVisibility(View.VISIBLE);
        tglbtnPaket.setChecked(false);
        framePaket.setVisibility(View.GONE);
        tglbtnPaketic.setChecked(false);
        framePaketic.setVisibility(View.GONE);

        height = frameDurum.getHeight();

        lvwPackages = root.findViewById(R.id.lvwPackages);
        lvwItems = root.findViewById(R.id.lvwItems);
        lvwPackageDetail = root.findViewById(R.id.lvwPackageDetail);

        SevkiyatActivity.getInstance().setLvwItems(lvwItems);
        SevkiyatActivity.getInstance().setLvwPackages(lvwPackages);
        SevkiyatActivity.getInstance().setLvwPackageDetail(lvwPackageDetail);
        root.findViewById(R.id.btnkapat).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().finish();
            }
        });
        root.findViewById(R.id.btnkapatic).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().finish();
            }
        });

        root.findViewById(R.id.btnYeniPaket).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createNewPackage();
            }
        });

        if (SevkiyatActivity.getInstance().getDetails() != null) {
            DetailsAdapter adapter = new DetailsAdapter(getActivity(), SevkiyatActivity.getInstance().getDetails());
            ((ListView) root.findViewById(R.id.lvwItems)).setAdapter(adapter);
        }

        root.findViewById(R.id.btnRaf_sevkiyat_urun).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), SelectRafActivity.class);
                startActivityForResult(intent, 7);
            }
        });

        txtMiktar = root.findViewById(R.id.txtMiktar);
        txtItemCode = root.findViewById(R.id.txtStok_raf_hareket_activity);
        txtItemCode.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    OnItemBarkod();
                    return true;
                }
                return false;
            }
        });
        txtRaf = root.findViewById(R.id.txtRaf_sevkiyat_urun);
        SevkiyatActivity.getInstance().setTxtRaf(txtRaf);

        txtMiktar.setText("1");

        ScreenHelper.hideKeyboard(getActivity());

        return root;
    }

    private void OnItemBarkod() {

        getProgress().show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetItemInfo");
        prm.setToken(SevkiyatActivity.getInstance().getToken());
        prm.setDepotId(SevkiyatActivity.getInstance().getToken().getWhouseId());
        prm.setFilter(txtItemCode.getText().toString());

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<KmkTransferDInfo> result = (JsonResult<KmkTransferDInfo>) jsonresult;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null)
                            progress.dismiss();

                        _SelectedItem = result.getValues();

                        btnEkle_Click();
                    }
                });
            }
        }, KmkTransferDInfo.class);

        txtItemCode.setText("");
        txtItemCode.requestFocus();

    }

    private KmkTransferDInfo _SelectedItem;


    private void btnEkle_Click() {

        if (_SelectedItem == null) {
            showMessage("Stok kodu seçin");
            return;
        }

        if (SevkiyatActivity.getInstance().getSelectedRaf() == null) {
            showMessage("Raf seçiniz.");
            return;
        }

        double miktar = 0;
        try {
            miktar = Double.parseDouble(txtMiktar.getText().toString());
        } catch (Exception efrm) {
            efrm.printStackTrace();
        }

        if (miktar == 0) {
            return;
        }

        int index = -1;
        if (SevkiyatActivity.getInstance().getDetails() != null && SevkiyatActivity.getInstance().getDetails().size() > 0) {
            for (int loop = 0; loop < SevkiyatActivity.getInstance().getDetails().size(); loop++) {
                if (SevkiyatActivity.getInstance().getDetails().get(loop).getStokId() == _SelectedItem.getItemId()) {
                    index = loop;
                }
            }
        }

        if (index == -1) {
            showMessage("Bu mal hazirlamada bu stok yok");
            return;
        }

        Double realmiktar = miktar * _SelectedItem.getQty();//StokMultiplier

        if (miktar <= 0 || realmiktar <= 0) {
            showMessage("Miktar 0 yada negatif olamaz");
            return;
        }

        if (SevkiyatActivity.getInstance().getDetails().get(index).getQtyShipping() < SevkiyatActivity.getInstance().getDetails().get(index).getQtyRead() + realmiktar) {
            showMessage("Sevk adedini asamazsiniz");
            return;
        }

        if (SevkiyatActivity.getInstance().getPackageInfo() == null) {
            showMessage("Herhangi bir paket yok");
            return;
        }


        try {

            getProgress().show();

            SaveItemPickingDetailParam param = new SaveItemPickingDetailParam();
            param.setToken(SevkiyatActivity.getInstance().getToken());
            param.setDepotId(SevkiyatActivity.getInstance().getToken().getWhouseId());
            param.setMasterId(SevkiyatActivity.getInstance().getSelectedOrder().getId());
            final ItemPickingDetail detail = new ItemPickingDetail();
            detail.setReal(true);
            detail.setFantom(false);
            detail.setLocationId(SevkiyatActivity.getInstance().getSelectedRaf().getWhouseId());
            detail.setLocationCode(SevkiyatActivity.getInstance().getSelectedRaf().getWhouseCode());
            detail.setStokId(_SelectedItem.getItemId());
            detail.setStokKod(_SelectedItem.getItemCode());
            detail.setQty(miktar);
            detail.setQtyRead(miktar);
            detail.setQtyFreePrm(realmiktar);
            detail.setUnitId(_SelectedItem.getUnitId());
            detail.setUnitCode(_SelectedItem.getUnitCode());
            detail.setReadUnitCode(_SelectedItem.getLotCode());//ReadUnitCode
            detail.setStokAd(_SelectedItem.getItemName());
            if (SevkiyatActivity.getInstance().getPackageInfo() != null) {
                detail.setFreePrmMId(SevkiyatActivity.getInstance().getPackageInfo().getPackageMId());
                detail.setPackageTraMId(SevkiyatActivity.getInstance().getPackageInfo().getPackageTraMId());
            }

            param.setDetail(detail);

            restClient.getInstance().execute(param, new RestCallback() {
                @Override
                public void onFailure(Exception e) {
                    showMessage(e.getMessage());
                }

                @Override
                public void onResponse(Object jsonresult) {
                    final JsonResult<ItemPickingDetailResult> result = (JsonResult<ItemPickingDetailResult>) jsonresult;
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (progress != null)
                                progress.dismiss();

                            if (result.getStatus() == false) {
                                showMessage(result.getMessage());
                            } else {
                                _SelectedItem = null;
                                detail.setId(result.getValues().getPickingDetailId());
                                detail.setPackageTraDId(result.getValues().getPackageDId());
                                if (SevkiyatActivity.getInstance().getPackageDetail() == null) {
                                    SevkiyatActivity.getInstance().setPackageDetail(new ArrayList<>());
                                }
                                SevkiyatActivity.getInstance().getPackageDetail().add(detail);
                            }
                        }
                    });
                }
            }, ItemPickingDetailResult.class);

        } catch (Exception exception) {
            exception.printStackTrace();
            showMessage(exception.getMessage());
        }


    }

    private void createNewPackage() {

        getProgress().show();

        SelectParam param = new SelectParam();
        param.setToken(SevkiyatActivity.getInstance().getToken());
        param.setAction("CreateNewPackageMethod");
        param.setDepotId(SevkiyatActivity.getInstance().getToken().getWhouseId());
        param.setInfoId(SevkiyatActivity.getInstance().getSelectedOrder().getId());

        restClient.getInstance().execute(param, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null)
                    progress.dismiss();
                showMessage(e.getMessage());
            }

            @Override
            public void onResponse(Object jsonresult) {
                final JsonResult<PackageMInfo> result = (JsonResult<PackageMInfo>) jsonresult;

                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (progress != null)
                            progress.dismiss();
                        if (result != null && result.getStatus()) {
                            SevkiyatActivity.getInstance().getPackages().add(result.getValues());
                            ArrayList<BranchWhouseModel> selectList = PackageMInfo.toWhouseList(SevkiyatActivity.getInstance().getPackages());
                            SelectBranchWhouseAdapter adapter = new SelectBranchWhouseAdapter(getActivity(), selectList);
                            lvwPackages.setAdapter(adapter);
                        } else {
                            SevkiyatActivity.getInstance().showMessage(result.getMessage());
                        }
                    }
                });
            }
        }, PackageMInfo.class);

    }

    ProgressDialog progress;

    public ProgressDialog getProgress() {
        if (progress == null) {
            progress = new ProgressDialog(getActivity());
            progress.setTitle("Yükleniyor.");
            progress.setMessage("Lütfen Bekleyiniz.");
            progress.setCancelable(false);
        }
        return progress;
    }

    public void showMessage(final String message) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (progress != null) progress.dismiss();
                new MainHelper().CallToastMessage(getActivity(), message);
            }
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tglbtn_durum:

                if (tglbtnPaket.isChecked()) slideDown(framePaket);
                if (tglbtnPaketic.isChecked()) slideDown(framePaketic);

                if (frameDurum.getVisibility() != View.VISIBLE)
                    slideUp(frameDurum);

                tglbtnPaket.setChecked(false);
                tglbtnPaketic.setChecked(false);
                if (!tglbtnDurum.isChecked()) tglbtnDurum.setChecked(true);

                break;
            case R.id.tglbtn_paket:

                if (tglbtnDurum.isChecked()) slideDown(frameDurum);
                if (tglbtnPaketic.isChecked()) slideDown(framePaketic);

                if (framePaket.getVisibility() != View.VISIBLE)
                    slideUp(framePaket);

                tglbtnDurum.setChecked(false);
                tglbtnPaketic.setChecked(false);
                if (!tglbtnPaket.isChecked()) tglbtnPaket.setChecked(true);

                break;
            case R.id.tglbtn_paketic:

                if (tglbtnDurum.isChecked()) slideDown(frameDurum);
                if (tglbtnPaket.isChecked()) slideDown(framePaket);

                if (framePaketic.getVisibility() != View.VISIBLE)
                    slideUp(framePaketic);

                tglbtnDurum.setChecked(false);
                tglbtnPaket.setChecked(false);
                if (!tglbtnPaketic.isChecked()) tglbtnPaketic.setChecked(true);

                break;
        }
    }

    public static void slideDown(final View view) {
        view.animate()
                .translationY(view.getHeight())
                .alpha(0.f)
//                .setDuration(2000)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        // superfluous restoration
                        view.setVisibility(View.GONE);
                        view.setAlpha(1.f);
                        view.setTranslationY(0.f);
                    }
                });
    }

    public static void slideUp(final View view) {
        view.setVisibility(View.VISIBLE);
        view.setAlpha(0.f);

        if (view.getHeight() > 0) {
            slideUpNow(view);
        } else {
            // wait till height is measured
            view.post(new Runnable() {
                @Override
                public void run() {
                    slideUpNow(view);
                }
            });
        }
    }

    private static void slideUpNow(final View view) {
        view.setTranslationY(view.getHeight());
        view.animate()
                .translationY(0)
                .alpha(1.f)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        view.setVisibility(View.VISIBLE);
                        view.setAlpha(1.f);
                    }
                });
    }
}