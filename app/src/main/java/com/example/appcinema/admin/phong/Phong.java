package com.example.appcinema.admin.phong;

import java.io.Serializable;

public class Phong implements Serializable {
    String maRap;
    int soLuongGhe;
    int soLuongHang;

    public Phong() {
    }

    public Phong(String maRap, int soLuongGhe, int soLuongHang) {
        this.maRap = maRap;
        this.soLuongGhe = soLuongGhe;
        this.soLuongHang = soLuongHang;
    }

    public String getMaRap() {
        return maRap;
    }

    public void setMaRap(String maRap) {
        this.maRap = maRap;
    }

    public int getSoLuongGhe() {
        return soLuongGhe;
    }

    public void setSoLuongGhe(int soLuongGhe) {
        this.soLuongGhe = soLuongGhe;
    }

    public int getSoLuongHang() {
        return soLuongHang;
    }

    public void setSoLuongHang(int soLuongHang) {
        this.soLuongHang = soLuongHang;
    }
}
