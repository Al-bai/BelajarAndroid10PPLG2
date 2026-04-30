package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class Register extends AppCompatActivity {



    EditText edInputName;

    EditText edInputEmail;

    EditText edInputAlamat;

    EditText edInputWA;

    EditText edInputPassword;

    EditText edInputConfirm;

    Button btnRegis;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        edInputName = findViewById(R.id.edInputName);
        edInputEmail = findViewById(R.id.edInputEmail);
        edInputAlamat =  findViewById(R.id.edInputAlamat);
        edInputWA =  findViewById(R.id.edInputWA);
        edInputPassword =  findViewById(R.id.edInputPassword);
        edInputConfirm =  findViewById(R.id.edInputConfirm);



        btnRegis = findViewById(R.id.btnRegis);

        btnRegis.setOnClickListener(v -> {

            String Username = Objects.requireNonNull(edInputName.getText()).toString();
            String Useremail = Objects.requireNonNull(edInputEmail.getText()).toString();
            String Useralamat = Objects.requireNonNull(edInputAlamat.getText()).toString();
            String Userwa = Objects.requireNonNull(edInputWA.getText()).toString();
            String Userpassword = Objects.requireNonNull(edInputPassword.getText()).toString();
            String Userconfirm = Objects.requireNonNull(edInputConfirm.getText()).toString();


            Intent intent = new Intent( Register.this, ConfirmRegister.class);

            intent.putExtra("nama", Username);
            intent.putExtra("email", Useremail);
            intent.putExtra("alamat", Useralamat);
            intent.putExtra("nomorwa", Userwa);
            intent.putExtra("password", Userpassword);
            intent.putExtra("confirmpass", Userconfirm);

            startActivity(intent);


        });





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}