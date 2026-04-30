package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListSiswa extends AppCompatActivity {

    RecyclerView rvListSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_siswa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvListSiswa = findViewById(R.id.rvListSiswa);

        // membuat arrayList menggunakan Siswamodel

        ArrayList<SiswaModel> listDataSiswa = new ArrayList<>();

        SiswaModel siswa1 = new SiswaModel("Albay","1","Jati", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa2 = new SiswaModel("Abdillah","2","Ngembal", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa3 = new SiswaModel("Dzakiy","10","Ploso", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa4 = new SiswaModel("Zizo","3","Mayong", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa5 = new SiswaModel("Arhaqi","5","Kuningan", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa6 = new SiswaModel("Javier","17","Gondang Manis", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa7 = new SiswaModel("Kitaro","22","Purwosari", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa8 = new SiswaModel("Azzam","29","Dersalam", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa9 = new SiswaModel("Diwa","8","Blora", R.drawable.lanang, "ini detail untuk siswanya");
        SiswaModel siswa10 = new SiswaModel("Bhisma","6","Blok M", R.drawable.lanang, "ini detail untuk siswanya");

        listDataSiswa.add(siswa1);
        listDataSiswa.add(siswa2);
        listDataSiswa.add(siswa3);
        listDataSiswa.add(siswa4);
        listDataSiswa.add(siswa5);
        listDataSiswa.add(siswa6);
        listDataSiswa.add(siswa7);
        listDataSiswa.add(siswa8);
        listDataSiswa.add(siswa9);
        listDataSiswa.add(siswa10);

        AdapterListSiswa adapter = new AdapterListSiswa(listDataSiswa, siswa -> {
            Toast.makeText(
                    this,
                    "Hallo, " + siswa.getName(),
                    Toast.LENGTH_SHORT
            ).show();

            Intent in = new Intent(ListSiswa.this, DetailListSiswa.class);
            in.putExtra("name", siswa.getName());
            in.putExtra("detail", siswa.getDetail());
            startActivity(in);

        });

        rvListSiswa.setLayoutManager(new LinearLayoutManager(this));
        rvListSiswa.setAdapter(adapter);


    }
}