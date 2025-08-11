package com.example.mtnapp;
import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private void sendUssdCode(String ussdCode){
        String encodedHash = Uri.encode("#");
        String ussd = ussdCode.replace("#", encodedHash);
        Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:"+ussd));
        startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.CALL_PHONE},1);
        Button btnBalance = findViewById(R.id.btnBalance);
        Button btnMomo = findViewById(R.id.btnMoMo);
        Button btnData = findViewById(R.id.btnData);
        Button btnCheckData = findViewById(R.id.btnData);
        Button btnCallUser = findViewById(R.id.btnCallUser);
        Button btnHelp = findViewById(R.id.btnHelp);

        btnBalance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendUssdCode("*124#");
            }
        });

        btnMomo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendUssdCode("*170#");
            }
        });

        btnData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendUssdCode("*138#");
            }
        });

        btnCheckData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendUssdCode("*131#");
            }
        });

        btnCallUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CallUser.class);
                startActivity(intent);
            }
        });
        btnHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HelpActivity.class);
                startActivity(intent);
            }
        });

    }
}