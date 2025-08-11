package com.example.mtnapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HelpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_help);
        TextView txtHelp = findViewById(R.id.txtHelp);
        txtHelp.setText("📱 App Guide:\n\n" +
                "• Use buttons to trigger USSD codes like checking balance, buying data, etc.\n" +
                "• Tap 'Call a Contact' to call any number of your choice.\n" +
                "• Grant call permissions when asked.\n\n" +
                "✔ Designed for MTN Ghana SIMs.\n\n" +
                "Need more help? Visit any MTN service center.");
    }
}