package com.example.fidantakipsistemi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Fidan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tur;
    private String lokasyon;
    private int yasAy;
    private boolean saglikliMi;

    public Fidan() {
    }

    public Fidan(Long id, String tur, String lokasyon, int yasAy, boolean saglikliMi) {
        this.id = id;
        this.tur = tur;
        this.lokasyon = lokasyon;
        this.yasAy = yasAy;
        this.saglikliMi = saglikliMi;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTur() {
        return tur;
    }

    public void setTur(String tur) {
        this.tur = tur;
    }

    public String getLokasyon() {
        return lokasyon;
    }

    public void setLokasyon(String lokasyon) {
        this.lokasyon = lokasyon;
    }

    public int getYasAy() {
        return yasAy;
    }

    public void setYasAy(int yasAy) {
        this.yasAy = yasAy;
    }

    public boolean isSaglikliMi() {
        return saglikliMi;
    }

    public void setSaglikliMi(boolean saglikliMi) {
        this.saglikliMi = saglikliMi;
    }
}