package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class LoginAct extends AppCompatActivity {

    AppCompatEditText edInputNama;
    AppCompatButton btnSend;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);


        SharedPreferences sp = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // inisiasi
        edInputNama = findViewById(R.id.edInputNama);
        btnSend = findViewById(R.id.btnSend);


        String username = sp.getString("username", null);
        if (username != null) {
            startActivity(new Intent(this, Homepage.class));
            finish();
            return;
        }

        btnSend.setOnClickListener(v -> {
            String input = Objects.requireNonNull(edInputNama.getText()).toString();

            sp.edit().putString("username", input).apply();

            startActivity(new Intent(this, Homepage.class));
            finish();

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}