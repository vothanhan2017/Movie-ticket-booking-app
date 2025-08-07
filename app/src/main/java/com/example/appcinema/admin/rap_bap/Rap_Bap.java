package com.example.appcinema.admin.rap_bap;

import java.io.Serializable;

public class Rap_Bap implements Serializable {
    String maRap;
    int soLuongTon;
    String viBap;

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

    public String getViBap() {
        return viBap;
    }

    public void setViBap(String viBap) {
        this.viBap = viBap;
    }

    public Rap_Bap() {
    }

    public Rap_Bap(String maRap, int soLuongTon, String viBap) {
        this.maRap = maRap;
        this.soLuongTon = soLuongTon;
        this.viBap = viBap;
    }
}
