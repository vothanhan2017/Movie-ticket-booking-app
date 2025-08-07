package com.example.appcinema.admin.taikhoan;

import java.io.Serializable;

public class TaiKhoan implements Serializable {
    String soDT;
    String matKhau;
    boolean trangThaiKhoa;

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public TaiKhoan(String soDT, String matKhau, boolean trangThaiKhoa) {
        this.soDT = soDT;
        this.matKhau = matKhau;
        this.trangThaiKhoa = trangThaiKhoa;
    }

    public boolean isTrangThaiKhoa() {
        return trangThaiKhoa;
    }

    public void setTrangThaiKhoa(boolean trangThaiKhoa) {
        this.trangThaiKhoa = trangThaiKhoa;
    }

    public TaiKhoan() {
    }
}
