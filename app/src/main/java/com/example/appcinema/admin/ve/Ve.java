package com.example.appcinema.admin.ve;

import java.io.Serializable;

public class Ve implements Serializable {
    String maHD;
    String maSuat;
    String sttGhe;
    String sttHang;

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getMaSuat() {
        return maSuat;
    }

    public void setMaSuat(String maSuat) {
        this.maSuat = maSuat;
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

    public Ve() {
    }

    public Ve(String maHD, String maSuat, String sttGhe, String sttHang) {
        this.maHD = maHD;
        this.maSuat = maSuat;
        this.sttGhe = sttGhe;
        this.sttHang = sttHang;
    }
}
