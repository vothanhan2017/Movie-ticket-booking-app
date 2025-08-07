package com.example.appcinema.ui.home;

import com.example.appcinema.admin.phim.PhimAndKey;

import java.io.Serializable;
import java.util.List;

public class HomeItem implements Serializable {
    String ngayChieu;
    List<PhimAndKey> phimList;

    public String getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(String ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public List<PhimAndKey> getPhimList() {
        return phimList;
    }

    public void setPhimList(List<PhimAndKey> phimList) {
        this.phimList = phimList;
    }

    public HomeItem(String ngayChieu, List<PhimAndKey> phimList) {
        this.ngayChieu = ngayChieu;
        this.phimList = phimList;
    }

    public HomeItem() {

    }
}
