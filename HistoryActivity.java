package com.isaiah.myfirstapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HistoryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        TextView tvHistory = findViewById(R.id.tvHistory);
        Button btnBack = findViewById(R.id.btnBack);

        String history = getIntent().getStringExtra("history");
        tvHistory.setText(history != null && !history.isEmpty() ? history : "No calculations yet");

        btnBack.setOnClickListener(v -> finish());
    }
}