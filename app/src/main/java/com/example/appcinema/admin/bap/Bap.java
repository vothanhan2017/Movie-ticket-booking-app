package com.example.appcinema.admin.bap;

import java.io.Serializable;

public class Bap implements Serializable {
    double giaTien;
    String viBap;
    String anhBap;

    public String getAnhBap() {
        return anhBap;
    }

    public void setAnhBap(String anhBap) {
        this.anhBap = anhBap;
    }

    public Bap(double giaTien, String viBap, String anhBap) {
        this.giaTien = giaTien;
        this.viBap = viBap;
        this.anhBap = anhBap;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public String getViBap() {
        return viBap;
    }

    public void setViBap(String viBap) {
        this.viBap = viBap;
    }

    public Bap() {
    }

}
