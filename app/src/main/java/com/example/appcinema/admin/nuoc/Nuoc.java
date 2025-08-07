package com.example.appcinema.admin.nuoc;

import java.io.Serializable;

public class Nuoc implements Serializable {
    double giaTien;
    String tenNuoc;
    String anhNuoc;

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public String getTenNuoc() {
        return tenNuoc;
    }

    public void setTenNuoc(String tenNuoc) {
        this.tenNuoc = tenNuoc;
    }

    public Nuoc() {
    }

    public String getAnhNuoc() {
        return anhNuoc;
    }

    public void setAnhNuoc(String anhNuoc) {
        this.anhNuoc = anhNuoc;
    }

    public Nuoc(double giaTien, String tenNuoc, String anhNuoc) {
        this.giaTien = giaTien;
        this.tenNuoc = tenNuoc;
        this.anhNuoc = anhNuoc;
    }
}
