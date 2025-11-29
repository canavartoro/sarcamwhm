package com.uyumsoft.sarcamwhm.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;

import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.helper.MainHelper;

public class AssetCardMenu extends AppCompatActivity {
    MainHelper mainHelper = new MainHelper();

    Button btnLocationInfo ,btnAssetCardInfo,btnAssetCardCounting;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_card_menu);

        btnLocationInfo = findViewById(R.id.btnLocationInfo);
        btnLocationInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),LocationInfo.class);
                startActivity(intent);
            }
        });
        btnAssetCardInfo = findViewById(R.id.btnAssetCardInfo);
        btnAssetCardInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),AssetCardInfo.class);
                startActivity(intent);
            }
        });
        btnAssetCardCounting = findViewById(R.id.btnAssetCardCounting);
        btnAssetCardCounting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),TempDocumentMProcess.class);
                intent.putExtra("IsShowWhose2",false);
                intent.putExtra("IsShowEntity",false);
                intent.putExtra("IsShowDoctra",false);
                intent.putExtra("IsShowDocDate",true);
                intent.putExtra("IsShowDocNo",true);
                intent.putExtra("IsShowDescription",false);
                intent.putExtra("DocumentType",70);
                intent.putExtra("IsShowLocation",true);
                intent.putExtra("IsAssetCard",true);
                intent.putExtra("header","Sabit Kıymet Sayım Kayıt");
                startActivityForResult(intent,30);
            }
        });

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == 1 && resultCode == 99) {
            mainHelper.CallAlertMessage(AssetCardMenu.this,"İşleminiz başarıyla gerçekleştirilmiştir.");
        }
    }

}
