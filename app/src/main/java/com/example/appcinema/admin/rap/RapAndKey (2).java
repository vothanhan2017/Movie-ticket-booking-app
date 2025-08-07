package com.example.appcinema.admin.rap;

import java.io.Serializable;

public class RapAndKey implements Serializable {
    String key;
    Rap rap;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Rap getRap() {
        return rap;
    }

    public void setRap(Rap rap) {
        this.rap = rap;
    }

    public RapAndKey(String key, Rap rap) {
        this.key = key;
        this.rap = rap;
    }

    public RapAndKey() {
    }
}
