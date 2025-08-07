package com.example.appcinema.admin.rap;

import com.example.appcinema.admin.phong.Phong;

import java.io.Serializable;

public class Rap implements Serializable {
    String soDTRap;
    String emailRap;
    String gioMoCua;
    String gioDongCua;
    String ngayThanhLap;
    String quanRap;
    String thanhPhoRap;
    double doanhThuRap;



    public double getDoanhThuRap() {
        return doanhThuRap;
    }

    public void setDoanhThuRap(double doanhThuRap) {
        this.doanhThuRap = doanhThuRap;
    }

    public String getEmailRap() {
        return emailRap;
    }

    public void setEmailRap(String emailRap) {
        this.emailRap = emailRap;
    }

    public String getGioDongCua() {
        return gioDongCua;
    }

    public void setGioDongCua(String gioDongCua) {
        this.gioDongCua = gioDongCua;
    }

    public String getGioMoCua() {
        return gioMoCua;
    }

    public void setGioMoCua(String gioMoCua) {
        this.gioMoCua = gioMoCua;
    }

    public String getNgayThanhLap() {
        return ngayThanhLap;
    }

    public void setNgayThanhLap(String ngayThanhLap) {
        this.ngayThanhLap = ngayThanhLap;
    }

    public String getQuanRap() {
        return quanRap;
    }

    public void setQuanRap(String quanRap) {
        this.quanRap = quanRap;
    }

    public String getSoDTRap() {
        return soDTRap;
    }

    public void setSoDTRap(String soDTRap) {
        this.soDTRap = soDTRap;
    }

    public String getThanhPhoRap() {
        return thanhPhoRap;
    }

    public void setThanhPhoRap(String thanhPhoRap) {
        this.thanhPhoRap = thanhPhoRap;
    }

    public Rap(double doanhThuRap, String emailRap, String gioDongCua, String gioMoCua, String ngayThanhLap, String quanRap, String soDTRap, String thanhPhoRap) {
        this.doanhThuRap = doanhThuRap;
        this.emailRap = emailRap;
        this.gioDongCua = gioDongCua;
        this.gioMoCua = gioMoCua;
        this.ngayThanhLap = ngayThanhLap;
        this.quanRap = quanRap;
        this.soDTRap = soDTRap;
        this.thanhPhoRap = thanhPhoRap;

    }

    public Rap() {
    }
}
