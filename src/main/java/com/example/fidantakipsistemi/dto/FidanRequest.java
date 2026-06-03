package com.example.fidantakipsistemi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class FidanRequest {

    @NotBlank(message = "Fidan türü boş bırakılamaz.")
    @Size(min = 2, max = 50, message = "Tür 2 ile 50 karakter arasında olmalıdır.")
    private String tur;

    @NotBlank(message = "Lokasyon boş bırakılamaz.")
    @Size(min = 2, max = 100, message = "Lokasyon 2 ile 100 karakter arasında olmalıdır.")
    private String lokasyon;

    @Min(value = 0, message = "Yaş (Ay) 0'dan küçük olamaz.")
    private int yasAy;

    @NotNull(message = "Sağlık durumu boş bırakılamaz.")
    private Boolean saglikliMi;

    public FidanRequest() {
    }

    public FidanRequest(String tur, String lokasyon, int yasAy, Boolean saglikliMi) {
        this.tur = tur;
        this.lokasyon = lokasyon;
        this.yasAy = yasAy;
        this.saglikliMi = saglikliMi;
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

    public Boolean getSaglikliMi() {
        return saglikliMi;
    }

    public void setSaglikliMi(Boolean saglikliMi) {
        this.saglikliMi = saglikliMi;
    }
}
