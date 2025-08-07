package com.example.appcinema.admin.ve;

import java.io.Serializable;

public class VeAndKey implements Serializable {
    String key;
    Ve ve;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Ve getVe() {
        return ve;
    }

    public void setVe(Ve ve) {
        this.ve = ve;
    }

    public VeAndKey() {
    }

    public VeAndKey(String key, Ve ve) {
        this.key = key;
        this.ve = ve;
    }
}
