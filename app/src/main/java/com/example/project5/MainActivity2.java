package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    private TextView TextHitung, TextHasil;
    String jenisHitung;
    double hasil;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        TextHitung = findViewById(R.id.TextHitung);
        TextHasil = findViewById(R.id.TextHasil);

        Intent intent = getIntent();
        if(intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
            jenisHitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
            TextHitung.setText(jenisHitung + "=");
        }
        if(intent.hasExtra(MainActivity.EXTRA_HASIL)) {
            hasil = intent.getIntExtra(MainActivity.EXTRA_HASIL, 0);
            if(jenisHitung.contains("Perkalian")) {
                TextHasil.setText(String.valueOf(hasil+""));
                }
            else {
                TextHasil.setText(String.valueOf((int)hasil+""));

            }
        }

    }
}