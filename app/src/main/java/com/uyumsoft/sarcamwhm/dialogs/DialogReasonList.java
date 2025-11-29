package com.uyumsoft.sarcamwhm.dialogs;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

import com.google.gson.reflect.TypeToken;
import com.uyumsoft.sarcamwhm.R;

import com.uyumsoft.sarcamwhm.activities.QualityControlActivity;
import com.uyumsoft.sarcamwhm.helper.ScreenHelper;
import com.uyumsoft.sarcamwhm.interfaces.RestCallback;
import com.uyumsoft.sarcamwhm.models.MobileToken;
import com.uyumsoft.sarcamwhm.models.RejectionDefiniton;
import com.uyumsoft.sarcamwhm.models.UserModel;
import com.uyumsoft.sarcamwhm.rest.AppdUser;
import com.uyumsoft.sarcamwhm.rest.JsonResult;
import com.uyumsoft.sarcamwhm.rest.ReferralInfo;
import com.uyumsoft.sarcamwhm.rest.SaveLqcMasterParam;
import com.uyumsoft.sarcamwhm.rest.SelectParam;
import com.uyumsoft.sarcamwhm.rest.restClient;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;


public class DialogReasonList extends Dialog implements
        CompoundButton.OnCheckedChangeListener {

    public DialogReasonList(@NonNull @NotNull Activity context, Integer rejection, MobileToken token) {
        super(context);
        rejectionType = rejection;
        userToken = token;
        activity = context;
    }

    Activity activity;
    Integer rejectionType = 3;
    MobileToken userToken;
    ProgressDialog progress;
    LinearLayout layoutDefinitions;
    List<RadioButton> radioButtons;
    List<String> texts;

    //    RadioButton r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11;
    private int reasonId = 0;
    private String reasonDesc = "";
//    private String[] reasons = new String[]{"H01 - Ölçü Hatası", "H02 - İletken Yüzey Hatası", "H03 - İzolasyon Hatası", "H04 - Makara Sarım Hatası", "H05 - Etiket Hatası",
//            "H06 - Kırık Makara", "H07 - Paketleme Hatası", "H08 - Tavlama Hatası", "H09 - Ek Var", "H10 - Makara Ölçüme Uygun Değil", "H11 - Diğer"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_reason_list);

        getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);


        layoutDefinitions = findViewById(R.id.layout_definitions);

//        r1.setOnCheckedChangeListener(this::onCheckedChanged);
//        r2.setOnCheckedChangeListener(this::onCheckedChanged);
//        r3.setOnCheckedChangeListener(this::onCheckedChanged);
//        r4.setOnCheckedChangeListener(this::onCheckedChanged);
//        r5.setOnCheckedChangeListener(this::onCheckedChanged);
//        r6.setOnCheckedChangeListener(this::onCheckedChanged);
//        r7.setOnCheckedChangeListener(this::onCheckedChanged);
//        r8.setOnCheckedChangeListener(this::onCheckedChanged);
//        r9.setOnCheckedChangeListener(this::onCheckedChanged);
//        r10.setOnCheckedChangeListener(this::onCheckedChanged);
//        r11.setOnCheckedChangeListener(this::onCheckedChanged);

        findViewById(R.id.btnkaydet).setOnClickListener(view -> {

            boolean isCheck = false;
            StringBuffer str = new StringBuffer();
            if (radioButtons != null && radioButtons.size() > 0) {
                for (int r = 0; r < radioButtons.size(); r++) {
                    if (radioButtons.get(r).isChecked()) {
                        reasonId = Integer.parseInt(radioButtons.get(r).getTag().toString());
                        str.append(texts.get(r));
                        isCheck = true;
                        break;
                    }
                }
            }
            if (!isCheck) {
                ScreenHelper.showAlert(activity, "Listeden bir kalite nedeni seçin!", "Upps!");
                return;
            }

//            if (!(r1.isChecked() || r2.isChecked() || r3.isChecked() || r4.isChecked() || r5.isChecked() || r6.isChecked() || r6.isChecked() || r7.isChecked() || r8.isChecked() || r9.isChecked() || r10.isChecked() || r11.isChecked())) {
//                ScreenHelper.showAlert(getContext(), "Listeden bir kalite nedeni seçin!", "Upps!");
//                return;
//            }

//            StringBuffer str = new StringBuffer();
//            if (r1.isChecked()) {
//                reasonId = 1;
//                str.append(reasons[0]);
//            } else if (r2.isChecked()) {
//                reasonId = 2;
//                str.append(reasons[1]);
//            } else if (r3.isChecked()) {
//                reasonId = 3;
//                str.append(reasons[2]);
//            } else if (r4.isChecked()) {
//                reasonId = 4;
//                str.append(reasons[3]);
//            } else if (r5.isChecked()) {
//                reasonId = 5;
//                str.append(reasons[4]);
//            } else if (r6.isChecked()) {
//                reasonId = 6;
//                str.append(reasons[5]);
//            } else if (r7.isChecked()) {
//                reasonId = 7;
//                str.append(reasons[6]);
//            } else if (r8.isChecked()) {
//                reasonId = 8;
//                str.append(reasons[7]);
//            } else if (r9.isChecked()) {
//                reasonId = 9;
//                str.append(reasons[8]);
//            } else if (r10.isChecked()) {
//                reasonId = 10;
//                str.append(reasons[9]);
//            } else if (r11.isChecked()) {
//                reasonId = 11;
//                str.append(reasons[10]);
//            }

            EditText editText = findViewById(R.id.txtnot);
            if (editText.getText() != null && editText.getText().toString().length() > 0) {
                str.append(" ");
                str.append(editText.getText().toString());
            }

            reasonDesc = str.toString();

            dismiss();

        });

        getRejectionDefinitons();
    }

    @Override
    public void onCheckedChanged(CompoundButton v, boolean b) {
        try {
            if (b) {
                for (int loop = 0; loop < radioButtons.size(); loop++) {
                    if (radioButtons.get(loop).getId() != v.getId())
                        radioButtons.get(loop).setChecked(false);
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
//        if (b) {
//            if (v.getId() != r1.getId()) r1.setChecked(false);
//            if (v.getId() != r2.getId()) r2.setChecked(false);
//            if (v.getId() != r3.getId()) r3.setChecked(false);
//            if (v.getId() != r4.getId()) r4.setChecked(false);
//            if (v.getId() != r5.getId()) r5.setChecked(false);
//            if (v.getId() != r6.getId()) r6.setChecked(false);
//            if (v.getId() != r7.getId()) r7.setChecked(false);
//            if (v.getId() != r8.getId()) r8.setChecked(false);
//            if (v.getId() != r9.getId()) r9.setChecked(false);
//            if (v.getId() != r10.getId()) r10.setChecked(false);
//            if (v.getId() != r11.getId()) r11.setChecked(false);
//        }
    }

    public int getReasonId() {
        return reasonId;
    }

    public String getReasonDesc() {
        return reasonDesc;
    }

    private void getRejectionDefinitons() {

        progress = new ProgressDialog(activity);
        progress.setTitle("Yükleniyor.");
        progress.setMessage("Lütfen Bekleyiniz.");
        progress.setCancelable(false);
        progress.show();

        SelectParam prm = new SelectParam();
        prm.setAction("GetRejectionDefinitonsMethod");
        prm.setToken(userToken);
        prm.setInfoId(rejectionType);

        restClient.getInstance().execute(prm, new RestCallback() {
            @Override
            public void onFailure(Exception e) {
                if (progress != null) progress.dismiss();
                activity.runOnUiThread(() -> ScreenHelper.showAlert(activity, e.getMessage(), "Sunucu hatası!"));
            }

            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
            @Override
            public void onResponse(final Object jsonresult) {
                if (progress != null) progress.dismiss();
                JsonResult<List<RejectionDefiniton>> result = (JsonResult<List<RejectionDefiniton>>) jsonresult;
                activity.runOnUiThread(() -> loadDefinitions(result.getValues()));
            }
        }, new TypeToken<JsonResult<List<RejectionDefiniton>>>() {
        }.getType());
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    private void loadDefinitions(List<RejectionDefiniton> definitons) {
        if (definitons != null && definitons.size() > 0) {
            radioButtons = new ArrayList<>();
            texts = new ArrayList<>();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            for (int loop = 0; loop < definitons.size(); loop++) {
                LinearLayout l = new LinearLayout(activity);
                l.setLayoutParams(layoutParams);
                l.setOrientation(LinearLayout.HORIZONTAL);

                RadioButton radio = new RadioButton(activity);
                radio.setId(View.generateViewId());
                radio.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                radio.setTag(definitons.get(loop).getId());
                radio.setOnCheckedChangeListener(this::onCheckedChanged);
                l.addView(radio);
                radioButtons.add(radio);

                TextView text = new TextView(activity);
                text.setEms(10);
                text.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
                text.setTypeface(Typeface.DEFAULT_BOLD);
                text.setText(definitons.get(loop).getCode() + " - " + definitons.get(loop).getDesc());
                text.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

                l.addView(text);
                texts.add(definitons.get(loop).getCode() + " - " + definitons.get(loop).getDesc());

                layoutDefinitions.addView(l);

            }
        }
    }

}
