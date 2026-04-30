package com.example.belajarandroid10pplg2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Kalkulator extends AppCompatActivity {

    EditText edAngka1;
    EditText edAngka2;
    Button btnTambah;
    Button btnKurang;
    Button btnKali;
    Button btnBagi;
    Button btnReset;
    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_kalkulator);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        edAngka1 = (EditText) findViewById(R.id.edAngka1);
        edAngka2 = (EditText) findViewById(R.id.edAngka2);
        btnTambah = (Button) findViewById(R.id.btnTambah);
        btnKurang = (Button) findViewById(R.id.btnKurang);
        btnKali = (Button) findViewById(R.id.btnKali);
        btnBagi = (Button) findViewById(R.id.btnBagi);
        btnReset = (Button) findViewById(R.id.btnReset);
        tvHasil = (TextView) findViewById(R.id.tvHasil);


        btnTambah.setOnClickListener(v -> hitung('+'));
        btnKurang.setOnClickListener(v -> hitung('-'));
        btnKali.setOnClickListener(v -> hitung('*'));
        btnBagi.setOnClickListener(v -> hitung('/'));


        btnReset.setOnClickListener(v -> {
            edAngka1.setText("");
            edAngka2.setText("");
            tvHasil.setText("hasil");
        });

    }

    private void hitung(char operator) {
        String input1 = edAngka1.getText().toString().trim();
        String input2 = edAngka2.getText().toString().trim();

        // deklarasi tipe input
        double angka1, angka2;
        // inisialisasi input
        angka1 = Double.parseDouble(input1);
        angka2 = Double.parseDouble(input2);
        // deklarasi dan inisialisasi hasil
        double hasil = 0;

        switch (operator) {
            case '+':
                hasil = angka1 + angka2;
                break;
            case '-':
                hasil = angka1 - angka2;
                break;
            case '*':
                hasil = angka1 * angka2;
                break;
            case '/':
                if (angka2 == 0) {
                    Toast.makeText(this, "Tidak bisa dibagi 0!", Toast.LENGTH_SHORT).show();
                    return;
                }
                hasil = angka1 / angka2;
                break;
        }

        tvHasil.setText(String.valueOf(hasil));
    }
}
