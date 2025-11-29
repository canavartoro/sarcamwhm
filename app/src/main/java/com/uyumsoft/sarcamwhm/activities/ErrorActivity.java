package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;
import com.uyumsoft.sarcamwhm.helper.QueryHelper;
import com.uyumsoft.sarcamwhm.interfaces.OnCustomQueryEventListener;
import com.uyumsoft.sarcamwhm.models.ServiceResultModel;

import org.ksoap2.serialization.PropertyInfo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ErrorActivity extends AppCompatActivity {

    TextView textError;
    String error = null;
    ProgressDialog progress;
    MainHelper mainHelper = new MainHelper();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_error);

        Bundle beforeBundle = getIntent().getExtras();
        if (beforeBundle != null) {
            error = beforeBundle.getString("errorString");
        }

        textError = findViewById(R.id.textError);
        if (error != null) {
            textError.setText(error);
        }

        findViewById(R.id.btnkapat).setOnClickListener(view -> {
            try {
                File cDir = getBaseContext().getCacheDir();
                final File tempFile = new File(cDir.getPath() + "/applog.log");
                if (tempFile.exists()) tempFile.delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
            finish();
        });

        findViewById(R.id.btngonder).setOnClickListener(view -> {

            try {
                progress = new ProgressDialog(this);
                progress.setTitle("Yükleniyor.");
                progress.setMessage("Lütfen Bekleyiniz.");
                progress.setCancelable(false);

                List<PropertyInfo> piList = new ArrayList<PropertyInfo>();
                PropertyInfo pi = new PropertyInfo();
                pi.setName("applog");
                pi.setValue(error);
                pi.setType(String.class);
                piList.add(pi);
                QueryHelper<String> t = new QueryHelper<String>((OnCustomQueryEventListener<String>) serviceResultModel -> {
                    if (progress != null) progress.dismiss();
                }, mainHelper);
                progress.show();
                t.getList("AppLogSave", piList, String.class);

            } catch (Exception exception) {
                exception.printStackTrace();
                mainHelper.CallAlertMessage(ErrorActivity.this,exception.getMessage());
            }


//            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.fromParts(
//                    "mailto", "huseyin.celik@uyumsoft.com", null));
//            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Uygulama hatasi");
//            emailIntent.putExtra(Intent.EXTRA_TEXT, error);
//            startActivity(Intent.createChooser(emailIntent, "Mail gönder"));


        });
    }
}
