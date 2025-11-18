package com.example.voyageo;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class LoadingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loading);

        String pays = getIntent().getStringExtra("pays");

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(LoadingActivity.this, InfosLieuActivity.class);
            intent.putExtra("pays", pays);
            startActivity(intent);
            finish();
        }, 2000);
    }
}
