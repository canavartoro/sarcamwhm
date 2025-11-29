package com.uyumsoft.sarcamwhm.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;

import com.uyumsoft.sarcamwhm.R;

public class QualityMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quality_menu);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        findViewById(R.id.btnKkontrol).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), QualityControlActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btnnumune).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), QualityNumuneActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btnRKomtrol).setOnClickListener(view -> {
            Intent intent = new Intent(getApplicationContext(), QualityReControlActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnkapat).setOnClickListener(view -> finish());
    }
}