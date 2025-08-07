package com.example.appcinema.admin.suatchieu;

import com.example.appcinema.admin.suatchieu.SuatChieu;

import java.io.Serializable;

public class SuatChieuAndKey implements Serializable {
    String key;
    SuatChieu suatChieu;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public SuatChieu getSuatChieu() {
        return suatChieu;
    }

    public void setSuatChieu(SuatChieu suatChieu) {
        this.suatChieu = suatChieu;
    }

    public SuatChieuAndKey(String key, SuatChieu suatChieu) {
        this.key = key;
        this.suatChieu = suatChieu;
    }

    public SuatChieuAndKey() {
    }
}
