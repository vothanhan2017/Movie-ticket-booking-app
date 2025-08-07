package com.example.appcinema.admin.hoadon;

import java.io.Serializable;

public class HoaDon implements Serializable {
    String ngayDat;
    String soDT;
    int soLuongBap;
    int soLuongNuoc;
    int soLuongVe;
    double tongGiaTien;
    String trangThai;

    public String getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(String ngayDat) {
        this.ngayDat = ngayDat;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public int getSoLuongBap() {
        return soLuongBap;
    }

    public void setSoLuongBap(int soLuongBap) {
        this.soLuongBap = soLuongBap;
    }

    public int getSoLuongNuoc() {
        return soLuongNuoc;
    }

    public void setSoLuongNuoc(int soLuongNuoc) {
        this.soLuongNuoc = soLuongNuoc;
    }

    public int getSoLuongVe() {
        return soLuongVe;
    }

    public void setSoLuongVe(int soLuongVe) {
        this.soLuongVe = soLuongVe;
    }

    public double getTongGiaTien() {
        return tongGiaTien;
    }

    public void setTongGiaTien(double tongGiaTien) {
        this.tongGiaTien = tongGiaTien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public HoaDon() {
    }

    public HoaDon(String ngayDat, String soDT, int soLuongBap, int soLuongNuoc, int soLuongVe, double tongGiaTien, String trangThai) {
        this.ngayDat = ngayDat;
        this.soDT = soDT;
        this.soLuongBap = soLuongBap;
        this.soLuongNuoc = soLuongNuoc;
        this.soLuongVe = soLuongVe;
        this.tongGiaTien = tongGiaTien;
        this.trangThai = trangThai;
    }
}
