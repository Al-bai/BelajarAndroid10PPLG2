package com.example.belajarandroid10pplg2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailListMovie extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_list_movie);

        ImageView imgPoster;
        TextView tvTitle, tvGenreYear, tvDirector, tvDuration, tvSynopsis;

        imgPoster = findViewById(R.id.imgPoster);
        tvTitle = findViewById(R.id.tvTitle);
        tvGenreYear = findViewById(R.id.tvGenreYear);
        tvDirector = findViewById(R.id.tvDirector);
        tvDuration = findViewById(R.id.tvDuration);
        tvSynopsis = findViewById(R.id.tvSynopsis);



        String title = getIntent().getStringExtra("title");
        String genre = getIntent().getStringExtra("genre");
        String tahun = getIntent().getStringExtra("tahun");
        int poster = getIntent().getIntExtra("poster", 0);
        String sinopsis = getIntent().getStringExtra("sinopsis");
        String director = getIntent().getStringExtra("director");
        String duration = getIntent().getStringExtra("duration");

        tvTitle.setText(title);
        tvGenreYear.setText(genre + " • " + tahun);
        tvDirector.setText("Sutradara: " + director);
        tvDuration.setText("Durasi: " + duration);
        tvSynopsis.setText(sinopsis);
        imgPoster.setImageResource(poster);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}