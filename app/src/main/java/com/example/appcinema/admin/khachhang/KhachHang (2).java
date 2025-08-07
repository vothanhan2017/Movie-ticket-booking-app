package com.example.appcinema.admin.khachhang;

import java.io.Serializable;

public class KhachHang implements Serializable {
    String tenKH;
    String soDT;
    boolean gioiTinh;
    String ngaySinh;
    String soTaiKhoan;

    double soDu;
    String thanhPho;
    String quan;

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public double getSoDu() {
        return soDu;
    }

    public void setSoDu(double soDu) {
        this.soDu = soDu;
    }

    public KhachHang(String tenKH, String soDT, boolean gioiTinh, String ngaySinh, String soTaiKhoan, double soDu, String thanhPho, String quan) {
        this.tenKH = tenKH;
        this.soDT = soDT;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.soTaiKhoan = soTaiKhoan;
        this.soDu = soDu;
        this.thanhPho = thanhPho;
        this.quan = quan;
    }

    public KhachHang() {
    }



    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }



    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public void setSoTaiKhoan(String soTaiKhoan) {
        this.soTaiKhoan = soTaiKhoan;
    }



    public String getThanhPho() {
        return thanhPho;
    }

    public void setThanhPho(String thanhPho) {
        this.thanhPho = thanhPho;
    }

    public String getQuan() {
        return quan;
    }

    public void setQuan(String quan) {
        this.quan = quan;
    }
}
