package com.example.appcinema.admin.phim;

import com.example.appcinema.admin.phim.Phim;

import java.io.Serializable;

public class PhimAndKey implements Serializable {

    String key;
    Phim phim;

    public PhimAndKey() {
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Phim getPhim() {
        return phim;
    }

    public void setPhim(Phim phim) {
        this.phim = phim;
    }

    public PhimAndKey(String key, Phim phim) {
        this.key = key;
        this.phim = phim;
    }
}
