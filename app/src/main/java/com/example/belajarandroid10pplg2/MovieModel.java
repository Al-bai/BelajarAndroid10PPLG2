package com.example.belajarandroid10pplg2;

public class MovieModel {

    String title;
    String genre;
    String tahun;
    int visualPoster;
    String sinopsis;
    String director;
    String duration;

    public MovieModel(String title, String genre, String tahun, int visualPoster, String sinopsis, String director, String duration){
        this.title = title;
        this.genre = genre;
        this.tahun = tahun;
        this.visualPoster = visualPoster;
        this.sinopsis = sinopsis;
        this.director = director;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getTahun() {
        return tahun;
    }

    public int getVisualPoster() {
        return visualPoster;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public String getDirector() {
        return director;
    }

    public String getDuration() {
        return duration;
    }
}
