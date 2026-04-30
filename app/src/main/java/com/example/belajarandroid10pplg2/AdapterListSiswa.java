package com.example.belajarandroid10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AdapterListSiswa extends RecyclerView.Adapter<AdapterListSiswa.ViewHolder> {

    private List<SiswaModel> listSiswa;

    // ini object listener untuk menyambungkan ke activity
    OnItemClickListener listener;

    // interface class yang dipakai nanti di activity
    public interface OnItemClickListener {
        void onItemClick(SiswaModel siswa);
    }
    // constructor
    // ditambahkan parameter listener untuk menyambungkan ke activity
    public AdapterListSiswa(ArrayList<SiswaModel> listSiswa, OnItemClickListener listener) {
        this.listSiswa = listSiswa;
        this.listener = listener;

    }


    // ViewHolder
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama;
        TextView tvAbsen;
        TextView tvAlamat;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaSiswa);
            tvAbsen = itemView.findViewById(R.id.tvAbsen1);
            tvAlamat = itemView.findViewById(R.id.tvAlamat);

            tvNama.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int posisi = getAdapterPosition();
                    listener.onItemClick((listSiswa.get(posisi)));
                }
            });
        }
    }


    @NonNull
    @Override
    public AdapterListSiswa.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_siswa_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterListSiswa.ViewHolder holder, int position) {
        String nama = listSiswa.get(position).getName();
        String absen = listSiswa.get(position).getAbsen();
        String alamat = listSiswa.get(position).getAlamat();

        holder.tvNama.setText(nama);
        holder.tvAbsen.setText(absen);
        holder.tvAlamat.setText(alamat);

    }

    @Override
    public int getItemCount() {
        return listSiswa.size();
    }
}
