package com.example.belajarandroid10pplg2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmRegister extends AppCompatActivity {

    TextView tvNama;
    TextView tvEmail;
    TextView tvAlamat;
    TextView tvWhatsApp;
    TextView tvPassword;
    TextView tvConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        setContentView(R.layout.activity_confirm_register);

        tvNama = findViewById(R.id.tvNama);
        tvEmail = findViewById(R.id.tvEmail);
        tvAlamat = findViewById(R.id.tvAlamat);
        tvWhatsApp = findViewById(R.id.tvWhatsApp);
        tvPassword = findViewById(R.id.tvPassword);
        tvConfirm = findViewById(R.id.tvConfirm);

        String Username = getIntent().getStringExtra("nama");
        String Useremail = getIntent().getStringExtra("email");
        String Useralamat = getIntent().getStringExtra("alamat");
        String Userwa = getIntent().getStringExtra("nomorwa");
        String Userpassword = getIntent().getStringExtra("password");
        String Userconfirm = getIntent().getStringExtra("confirmpass");

        tvNama.setText("Hi, \n" + Username);
        tvEmail.setText("Email : " + Useremail);
        tvAlamat.setText("Alamat : " + Useralamat);
        tvWhatsApp.setText("Nomor WA : " + Userwa);
        tvPassword.setText("Password : " + Userpassword);
        tvConfirm.setText("Confirmation Password : " + Userconfirm);




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}