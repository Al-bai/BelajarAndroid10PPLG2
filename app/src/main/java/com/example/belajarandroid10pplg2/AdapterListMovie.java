package com.example.belajarandroid10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdapterListMovie extends RecyclerView.Adapter<AdapterListMovie.ViewHolder>{

    private ArrayList<MovieModel> listMovie;

    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(MovieModel movie);
    }

    public AdapterListMovie(ArrayList<MovieModel> listMovie, OnItemClickListener listener) {
        this.listMovie= listMovie;
        this.listener = listener;

    }


    @NonNull
    @Override
    public AdapterListMovie.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_movie_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterListMovie.ViewHolder holder, int position) {
        String title = listMovie.get(position).getTitle();
        String genre = listMovie.get(position).getGenre();
        String tahun= listMovie.get(position).getTahun();
        int poster= listMovie.get(position).getVisualPoster();

        holder.tvTitle.setText(title);
        holder.tvGenre.setText(genre);
        holder.tvYear.setText(tahun);
        holder.imgPoster.setImageResource(poster);

    }

    @Override
    public int getItemCount() {
        return listMovie.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvGenre;
        TextView tvYear;
        ImageView imgPoster;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvGenre = itemView.findViewById(R.id.tvGenre);
            tvYear = itemView.findViewById(R.id.tvYear);
            imgPoster = itemView.findViewById(R.id.imgPoster);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int posisi = getAdapterPosition();
                    listener.onItemClick((listMovie.get(posisi)));
                }
            });


        }
    }
}
