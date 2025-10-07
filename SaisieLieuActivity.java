package com.example.voyagooo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class SaisieLieuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saisie_lieu);

        EditText etPays = findViewById(R.id.etPays);
        Button btnValider = findViewById(R.id.btnValider);

        btnValider.setOnClickListener(v -> {
            String pays = etPays.getText().toString().trim();
            if(!pays.isEmpty()){
                Intent intent = new Intent(SaisieLieuActivity.this, InfosLieuActivity.class);
                intent.putExtra("pays", pays);
                startActivity(intent);
            }
        });
    }
}
