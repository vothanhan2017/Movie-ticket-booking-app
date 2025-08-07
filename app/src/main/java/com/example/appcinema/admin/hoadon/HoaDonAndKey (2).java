package com.example.appcinema.admin.hoadon;

import java.io.Serializable;

public class HoaDonAndKey implements Serializable {
    String key;
    HoaDon hoaDon;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public HoaDonAndKey(String key, HoaDon hoaDon) {
        this.key = key;
        this.hoaDon = hoaDon;
    }

    public HoaDonAndKey() {
    }
}
