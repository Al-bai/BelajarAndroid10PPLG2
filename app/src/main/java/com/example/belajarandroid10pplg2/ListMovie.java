package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListMovie extends AppCompatActivity {

    RecyclerView rvListMovie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_movie);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvListMovie = findViewById(R.id.rvListMovie);

        ArrayList<MovieModel> listDataMovie = new ArrayList<>();

        MovieModel movie1 = new MovieModel("GHOST IN THE CELL","HORROR","2026",R.drawable.ghost," Di rumah berhantu, penghuninya bisa kabur. Di gedung yang berhantu, penghuninya bisa kabur. Ketika hantu muncul di Lembaga Pemasyarakatan Labuan Angsana, tentu saja para penghuninya tidak bisa ke mana-mana. Sial.", "Joko Anwar", "1 hour 46 minute");
        MovieModel movie2 = new MovieModel("LEE CRONIN`S THE MUMMY","HORROR","2026",R.drawable.mummy," Putri muda seorang jurnalis menghilang di padang pasir tanpa jejak—delapan tahun kemudian, keluarga yang hancur itu terkejut ketika ia kembali kepada mereka, dan apa yang seharusnya menjadi reuni yang penuh sukacita berubah menjadi mimpi buruk yang mengerikan.","Lee Cronin","2 hour 14 minute");
        MovieModel movie3 = new MovieModel("AYAH, INI ARAHNYA KEMANA, YA?","DRAMA","2026",R.drawable.ayah," Seorang anak perempuan tumbuh serumah dengan ayah yang selalu ada namun tak pernah benar-benar hadir, ketika krisis keluarga memaksanya menanggung beban orang dewasa, ia harus belajar hidup tanpa arah yang seharusnya datang dari sosok yang paling ia rindukan ayahnya sendiri. Dira (Mawar De Jongh) dan Darin (Rey bong) tumbuh di bawah atap “Soto Bu Lia”: sebuah rumah warung yang tampak akrab dari luar tapi dipenuhi bisu kata-kata yang tak sempat diucap dan janji-janji yang selalu meleset. Yudi ( Dwi Sasono ) ada di sana, tapi kehadirannya tidak pernah memberi arah, Lia ( Unique Priscilla ) bekerja tanpa henti, menutupi utang dan luka keluarga agar tampak utuh untuk anak-anaknya. Kenangan awal mereka manis dan sederhana, namun di bawahnya tersimpan kekosongan yang menunggu pemicu. Segalanya berubah saat sebuah insiden dalam rumah, ledakan kompor yang brutal menghantam langsung rutinitas keluarga. Lia ( Unique Priscilla )terluka parah, penopang utama rumah tangga runtuh. Lalu rumah menjadi rumah sakit darurat, dan beban biaya medis menjulang. Momen itu membuka pintu ke kerapuhan yang selama ini disembunyikan, utang yang menumpuk, ketidakpastian, dan kebenaran yang tak lagi bisa ditutup dengan senyum. Dari situ kehidupan keluarga yang semula berputar dalam kebiasaan dipercepat menjadi darurat, dan Dira ( Mawar De Jongh) ditarik ke garis depan perjuangan.","Kuntz Agus","1 hour 43 minute");
        MovieModel movie4 = new MovieModel("DANUR: THE LAST CHAPTER","HORROR","2026",R.drawable.danur," Setelah bertahun-tahun berpisah dengan teman-teman hantunya, Risa (Prilly Latuconsina) melanjutkan kehidupannya dan menutup gerbang dialog dengan hantu manapun. Namun, hal itu berubah ketika adiknya, Riri (Zee Asadel), dilamar di gedung pertunjukan tua dan mulai bersikap janggal menjelang pernikahannya. Tak hanya perubahan Riri, Risa pun mulai mengalami serangkaian kejadian aneh, seakan dirinya mengalami kematian menyakitkan berkali-kali. Risa curiga ini terjadi karena teman-teman hantunya, Peter Cs, sedang berusaha menyampaikan sesuatu.","Awi Suryadi","1 hour 38 minute");
        MovieModel movie5 = new MovieModel("WIND BREAKER","ACTION","2026",R.drawable.wind," Haruka Sakura mendaftar di SMA furin yang terkenal suka membuat masalah. Dia bertekad untuk menjadi nomor satu di sekolah yang lama ditakuti karena murid-muridnya yang badung. Namun malah, dia menemukan Bofurn (atau dikenal sebagai Wind Breaker), sekelompok murid yang menjadi penjaga kota. Dengan enggan dia bergabung dengan mereka, Sakura bertarung bersama anggota lainnya Nirei, Suo, dan Sugishita untuk menjaga keamanan kota. Tidak lama, Sakura bersinggungan dengan Shishitoren, geng saingan Bofurin yang kejam yang bertekad mengejar kekuasan dan kini menargetkan Bofurn. Karena sudah bertekad merebut posisi teratas di Bofurin, dia harus menghadapi konsekuensi ketika Shishitoren menyerbu kota tersebut dan membuat Nirei terluka parah.", "Kentaro Hagiwara", "2 hour 2 minute");
        MovieModel movie6 = new MovieModel("SHOPLIFTERS","DRAMA","2026",R.drawable.shoplifters," Osamu, seorang pengutil yang tinggal bersama keluarganya, menemukan Yuri, seorang gadis kecil, kedinginan dan membawanya pulang. Osamu memutuskan untuk mengadopsi Yuri ketika dia mengetahui tentang orang tuanya.","Hirokazu Kore-eda"," 1 hour 58 minute");
        MovieModel movie7 = new MovieModel("READY OR NOT 2: HERE I COME","THRILLER","2026",R.drawable.here," Hanya beberapa saat setelah penyerangan brutal dari keluarga Le Domas, Grace mendapati dirinya sampai pada permainan mimpi buruk berlevel lebih berat—dan kali ini bersama adiknya yang sempat menjauh, Faith di sisinya. Grace punya satu peluang untuk bertahan, menjaga adiknya tetap hidup, serta merebut Tahta Agung dalam Dewan yang mengendalikan dunia. Empat keluarga bersaing untuk memburu Grace demi tahta itu, dan yang menang akan menguasai segalanya.","Matt Bettinelli-Olpin, Tyler Gillett"," 1 hour 48 minute");

        listDataMovie.add(movie1);
        listDataMovie.add(movie2);
        listDataMovie.add(movie3);
        listDataMovie.add(movie4);
        listDataMovie.add(movie5);
        listDataMovie.add(movie6);
        listDataMovie.add(movie7);

        AdapterListMovie adapter = new AdapterListMovie(listDataMovie, movie -> {
            Intent in = new Intent(ListMovie.this, DetailListMovie.class);
            in.putExtra("title", movie.getTitle());
            in.putExtra("genre", movie.getGenre());
            in.putExtra("tahun", movie.getTahun());
            in.putExtra("poster", movie.getVisualPoster());
            in.putExtra("sinopsis", movie.getSinopsis());
            in.putExtra("director", movie.getDirector());
            in.putExtra("duration", movie.getDuration());
            startActivity(in);

        });

        rvListMovie.setLayoutManager(new LinearLayoutManager(this));
        rvListMovie.setAdapter(adapter);


    }
}