package com.example.project5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editBil1, editBil2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editBil1 = findViewById(R.id.editBil1);
        editBil2 = findViewById(R.id.editBil2);
    }

    // ---------------------- VALIDASI ----------------------
    private boolean isEmpty(EditText e) {
        return e.getText().toString().trim().isEmpty();
    }

    private boolean checkInput() {
        if (isEmpty(editBil1)) {
            editBil1.setError("Isi angka dulu");
            return false;
        }
        if (isEmpty(editBil2)) {
            editBil2.setError("Isi angka dulu");
            return false;
        }
        return true;
    }
    // ------------------------------------------------------


    public void tambah(View view) {
        if (!checkInput()) return;

        int bil1 = getBil1();
        int bil2 = getBil2();
        int hasil = bil1 + bil2;
        openSecond("Penjumlahan", hasil);
    }

    public void kurang(View view) {
        if (!checkInput()) return;

        int bil1 = getBil1();
        int bil2 = getBil2();
        int hasil = bil1 - bil2;
        openSecond("Pengurangan", hasil);
    }

    public void kali(View view) {
        if (!checkInput()) return;

        int bil1 = getBil1();
        int bil2 = getBil2();
        int hasil = bil1 * bil2;
        openSecond("Perkalian", hasil);
    }

    public void bagi(View view) {
        if (!checkInput()) return;

        int bil1 = getBil1();
        int bil2 = getBil2();

        // Cegah error bagi 0
        if (bil2 == 0) {
            editBil2.setError("Tidak bisa membagi dengan 0");
            return;
        }

        int hasil = bil1 / bil2;
        openSecond("Pembagian", hasil);
    }


    private int getBil1() {
        return Integer.parseInt(editBil1.getText().toString().trim());
    }

    private int getBil2() {
        return Integer.parseInt(editBil2.getText().toString().trim());
    }

    private void openSecond(String jenisHitung, int hasil) {
        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
        intent.putExtra(EXTRA_HITUNG, jenisHitung);
        intent.putExtra(EXTRA_HASIL, hasil);
        startActivity(intent);
    }
}
