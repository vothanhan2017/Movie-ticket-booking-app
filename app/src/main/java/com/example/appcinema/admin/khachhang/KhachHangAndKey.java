package com.example.appcinema.admin.khachhang;

import java.io.Serializable;

public class KhachHangAndKey implements Serializable {
    String key;
    KhachHang khachHang;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public KhachHangAndKey(String key, KhachHang khachHang) {
        this.key = key;
        this.khachHang = khachHang;
    }

    public KhachHangAndKey() {
    }
}
