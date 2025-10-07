package com.example.voyagooo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InfosLieuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_infos_lieu);

        TextView tvPays = findViewById(R.id.tvPays);
        TextView tvInfos = findViewById(R.id.tvInfos);
        ImageView imgPays = findViewById(R.id.imgPays);

        String pays = getIntent().getStringExtra("pays");
        tvPays.setText(pays);

        tvInfos.setText("Bienvenue à " + pays + "! Ici vous trouverez toutes les infos pour visiter ce pays.");

        imgPays.setImageResource(R.drawable.default_place);
    }
}
