package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;

import com.google.android.material.textfield.TextInputEditText;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ListFilterModel;
import com.uyumsoft.sarcamwhm.models.ReferralOrderDetail;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.util.ArrayList;
import java.util.List;

public class FreeInputActivity extends AppCompatActivity {

    TextInputEditText editText;
    ProgressDialog progress;
    MainHelper mainHelper = new MainHelper();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_free_input);

        editText = findViewById(R.id.txtfreeinput);

        findViewById(R.id.btnclose_freeinput).setOnClickListener(view -> finish());

        findViewById(R.id.btnsend_freeinput).setOnClickListener(view -> {

            if (editText.getText() == null || editText.getText().toString().length() == 0) return;

            try {
                progress = new ProgressDialog(this);
                progress.setTitle("Yükleniyor.");
                progress.setMessage("Lütfen Bekleyiniz.");
                progress.setCancelable(false);

                List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                PropertyInfo pi = new PropertyInfo();
                pi.setName("applog");
                pi.setValue(editText.getText().toString());
                pi.setType(String.class);
                piList.add(pi);
                QueryHelper<String> t = new QueryHelper<String>(new OnCustomQueryEventListener<String>() {
                    @Override
                    public void generateListResult(ServiceResultModel<ArrayList<String>> serviceResultModel) {
                        if (progress != null) progress.dismiss();
                    }
                }, mainHelper);
                progress.show();
                t.getList("AppLogSave", piList, String.class);
            } catch (Exception exception) {
                exception.printStackTrace();
                mainHelper.CallAlertMessage(FreeInputActivity.this, exception.getMessage());
            }
        });
    }
}