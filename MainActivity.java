package com.example.voyageo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_PAYS = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SaisieLieuActivity.class);
            startActivityForResult(intent, REQUEST_CODE_PAYS);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_PAYS && resultCode == RESULT_OK) {
            String pays = data.getStringExtra("pays");
            Toast.makeText(this, "Pays choisi : " + pays, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, LoadingActivity.class);
            intent.putExtra("pays", pays);
            startActivity(intent);
        }
    }
}
