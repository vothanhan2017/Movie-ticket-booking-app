package com.example.appcinema.admin.hoadon_nuoc;

import java.io.Serializable;

public class HoaDon_Nuoc implements Serializable {
    String maHD;
    int soLuong;
    double tongGiaTien;
    String tenNuoc;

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

    public String getTenNuoc() {
        return tenNuoc;
    }

    public void setTenNuoc(String tenNuoc) {
        this.tenNuoc = tenNuoc;
    }

    public HoaDon_Nuoc(String maHD, int soLuong, double tongGiaTien, String tenNuoc) {
        this.maHD = maHD;
        this.soLuong = soLuong;
        this.tongGiaTien = tongGiaTien;
        this.tenNuoc = tenNuoc;
    }

    public HoaDon_Nuoc() {
    }
}
