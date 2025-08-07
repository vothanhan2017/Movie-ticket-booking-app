package com.example.appcinema.admin.ghe;

import java.io.Serializable;

public class Ghe implements Serializable {
    String maPhong;
    String maRap;
    String sttGhe;
    String sttHang;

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

    public String getSttGhe() {
        return sttGhe;
    }

    public void setSttGhe(String sttGhe) {
        this.sttGhe = sttGhe;
    }

    public String getSttHang() {
        return sttHang;
    }

    public void setSttHang(String sttHang) {
        this.sttHang = sttHang;
    }

    public Ghe(String maPhong, String maRap, String sttGhe, String sttHang) {
        this.maPhong = maPhong;
        this.maRap = maRap;
        this.sttGhe = sttGhe;
        this.sttHang = sttHang;
    }

    public Ghe() {
    }
}
