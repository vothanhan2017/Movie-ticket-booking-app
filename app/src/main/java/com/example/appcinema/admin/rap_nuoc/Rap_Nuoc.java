package com.example.appcinema.admin.rap_nuoc;

import java.io.Serializable;

public class Rap_Nuoc implements Serializable {
    String maRap;
    int soLuongTon;
    String tenNuoc;

    public String getMaRap() {
        return maRap;
    }

    public void setMaRap(String maRap) {
        this.maRap = maRap;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public String getTenNuoc() {
        return tenNuoc;
    }

    public void setTenNuoc(String tenNuoc) {
        this.tenNuoc = tenNuoc;
    }

    public Rap_Nuoc() {
    }

    public Rap_Nuoc(String maRap, int soLuongTon, String tenNuoc) {
        this.maRap = maRap;
        this.soLuongTon = soLuongTon;
        this.tenNuoc = tenNuoc;
    }
}
