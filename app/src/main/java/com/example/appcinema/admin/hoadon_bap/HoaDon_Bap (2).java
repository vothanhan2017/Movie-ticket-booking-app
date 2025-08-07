package com.example.appcinema.admin.hoadon_bap;

import java.io.Serializable;

public class HoaDon_Bap implements Serializable {
    String maHD;
    int soLuong;
    double tongGiaTien;
    String viBap;

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getTongGiaTien() {
        return tongGiaTien;
    }

    public void setTongGiaTien(double tongGiaTien) {
        this.tongGiaTien = tongGiaTien;
    }

    public String getViBap() {
        return viBap;
    }

    public void setViBap(String viBap) {
        this.viBap = viBap;
    }

    public HoaDon_Bap(String maHD, int soLuong, double tongGiaTien, String viBap) {
        this.maHD = maHD;
        this.soLuong = soLuong;
        this.tongGiaTien = tongGiaTien;
        this.viBap = viBap;
    }

    public HoaDon_Bap() {
    }
}
