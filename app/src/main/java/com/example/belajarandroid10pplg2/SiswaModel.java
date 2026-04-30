package com.example.belajarandroid10pplg2;

public class SiswaModel {

    String name;
    String absen;
    String alamat;
    int imageUser;

    String detail;

    public SiswaModel(String name, String absen, String alamat, int imageUser, String detail){
        this.name = name;
        this.absen = absen;
        this.alamat = alamat;
        this.imageUser = imageUser;
        this.detail = detail;

    }

    public String getDetail(){
        return detail;
    }

    public int getImageUser() {
        return imageUser;
    }

    public String getName() {
        return name;
    }

    public String getAbsen() {
        return absen;
    }

    public String getAlamat() {
        return alamat;
    }
}
