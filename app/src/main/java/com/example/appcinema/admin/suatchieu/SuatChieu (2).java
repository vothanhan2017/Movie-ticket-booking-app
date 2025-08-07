package com.example.appcinema.admin.suatchieu;

import java.io.Serializable;

public class SuatChieu implements Serializable {
    String gioBatDau;
    String maPhim;
    String maPhong;
    String maRap;
    String ngayChieu;

    public String getGioBatDau() {
        return gioBatDau;
    }

    public void setGioBatDau(String gioBatDau) {
        this.gioBatDau = gioBatDau;
    }

    public String getMaPhim() {
        return maPhim;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public String getMaRap() {
        return maRap;
    }

    public void setMaRap(String maRap) {
        this.maRap = maRap;
    }

    public String getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(String ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public SuatChieu(String gioBatDau, String maPhim, String maPhong, String maRap, String ngayChieu) {
        this.gioBatDau = gioBatDau;
        this.maPhim = maPhim;
        this.maPhong = maPhong;
        this.maRap = maRap;
        this.ngayChieu = ngayChieu;
    }

    public SuatChieu() {
    }
}
