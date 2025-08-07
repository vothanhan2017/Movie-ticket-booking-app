package com.example.appcinema.admin.taikhoan;

import java.io.Serializable;

public class Admin implements Serializable {
    String soDT;
    String matKhau;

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

    public Admin(String soDT, String matKhau) {
        this.soDT = soDT;
        this.matKhau = matKhau;
    }

    public Admin() {
    }
}
