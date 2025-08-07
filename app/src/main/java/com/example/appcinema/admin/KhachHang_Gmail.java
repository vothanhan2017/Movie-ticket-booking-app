package com.example.appcinema.admin;

import java.io.Serializable;

public class KhachHang_Gmail implements Serializable {
    String maKH;
    String gmail;

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public KhachHang_Gmail(String maKH, String gmail) {
        this.maKH = maKH;
        this.gmail = gmail;
    }

    public KhachHang_Gmail() {
    }
}
