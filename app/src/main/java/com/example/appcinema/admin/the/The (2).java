package com.example.appcinema.admin.the;

import java.io.Serializable;

public class The implements Serializable {
    String soTaiKhoan;
    double soDu;
    String nganHang;
    String hanThe;
    String CVV;

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public void setSoTaiKhoan(String soTaiKhoan) {
        this.soTaiKhoan = soTaiKhoan;
    }

    public double getSoDu() {
        return soDu;
    }

    public void setSoDu(double soDu) {
        this.soDu = soDu;
    }

    public String getNganHang() {
        return nganHang;
    }

    public void setNganHang(String nganHang) {
        this.nganHang = nganHang;
    }

    public String getHanThe() {
        return hanThe;
    }

    public void setHanThe(String hanThe) {
        this.hanThe = hanThe;
    }

    public String getCVV() {
        return CVV;
    }

    public void setCVV(String CVV) {
        this.CVV = CVV;
    }

    public The() {
    }

    public The(String soTaiKhoan, double soDu, String nganHang, String hanThe, String CVV) {
        this.soTaiKhoan = soTaiKhoan;
        this.soDu = soDu;
        this.nganHang = nganHang;
        this.hanThe = hanThe;
        this.CVV = CVV;
    }
}
