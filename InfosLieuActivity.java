package com.example.voyageo;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.ProgressBar;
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
        ProgressBar progressBar = findViewById(R.id.progressBarDetails);

        String pays = getIntent().getStringExtra("pays");
        if (pays == null || pays.isEmpty()) pays = "Inconnu";

        final String finalPays = pays;

        tvPays.setText(finalPays);
        progressBar.setVisibility(android.view.View.VISIBLE);
        tvInfos.setText("Chargement...");

        new Handler().postDelayed(() -> {
            progressBar.setVisibility(android.view.View.GONE);
            tvInfos.setText("Bienvenue à " + finalPays + "! Découvrez toutes les infos pour visiter ce pays.\n\n" +
                    "• Capitale: À découvrir\n" +
                    "• Population: Informations en cours\n" +
                    "• Langue: Données à charger\n" +
                    "• Monnaie: En cours de mise à jour");
            imgPays.setImageResource(R.drawable.default_place);
        }, 1500);
    }
}
