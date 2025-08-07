package com.example.appcinema.admin.phim;

import java.io.Serializable;

public class Phim implements Serializable {

    String anhPhim;

    String tenPhim;

    String theLoai;
    int thoiLuong;

    String daoDien;
    int doTuoi;
    double giaTien;
    String ngayChieu;
    String tomTat;
    String trailer;

    public Phim(String anhPhim, String tenPhim, String theLoai, int thoiLuong, String daoDien, int doTuoi, double giaTien, String ngayChieu, String tomTat, String trailer) {
        this.anhPhim = anhPhim;
        this.tenPhim = tenPhim;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.daoDien = daoDien;
        this.doTuoi = doTuoi;
        this.giaTien = giaTien;
        this.ngayChieu = ngayChieu;
        this.tomTat = tomTat;
        this.trailer = trailer;
    }
    Phim() {

    }

    public String getAnhPhim() {
        return anhPhim;
    }

    public void setAnhPhim(String anhPhim) {
        this.anhPhim = anhPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public String getDaoDien() {
        return daoDien;
    }

    public void setDaoDien(String daoDien) {
        this.daoDien = daoDien;
    }

    public int getDoTuoi() {
        return doTuoi;
    }

    public void setDoTuoi(int doTuoi) {
        this.doTuoi = doTuoi;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public String getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(String ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public String getTomTat() {
        return tomTat;
    }

    public void setTomTat(String tomTat) {
        this.tomTat = tomTat;
    }

    public String getTrailer() {
        return trailer;
    }

    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }
}
