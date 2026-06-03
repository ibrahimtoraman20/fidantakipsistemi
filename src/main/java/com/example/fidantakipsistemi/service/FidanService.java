package com.example.fidantakipsistemi.service;

import com.example.fidantakipsistemi.dto.FidanRequest;
import com.example.fidantakipsistemi.entity.Fidan;
import com.example.fidantakipsistemi.repository.FidanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class FidanService {

    private final FidanRepository fidanRepository;

    public FidanService(FidanRepository fidanRepository) {
        this.fidanRepository = fidanRepository;
    }

    public List<Fidan> tumFidanlariGetir() {
        return fidanRepository.findAll();
    }

    public Optional<Fidan> fidanGetirById(Long id) {
        return fidanRepository.findById(id);
    }

    @Transactional
    public Fidan fidanEkle(FidanRequest fidanRequest) {
        Fidan fidan = new Fidan();

        fidan.setTur(fidanRequest.getTur());
        fidan.setLokasyon(fidanRequest.getLokasyon());
        fidan.setYasAy(fidanRequest.getYasAy());

        if (fidanRequest.getSaglikliMi() != null) {
            fidan.setSaglikliMi(fidanRequest.getSaglikliMi());
        } else {
            fidan.setSaglikliMi(true);
        }

        return fidanRepository.save(fidan);
    }

    @Transactional
    public Fidan fidanGuncelle(Long id, FidanRequest fidanRequest) {
        Optional<Fidan> opsiyonelFidan = fidanRepository.findById(id);

        if (opsiyonelFidan.isPresent()) {
            Fidan mevcutFidan = opsiyonelFidan.get();

            mevcutFidan.setTur(fidanRequest.getTur());
            mevcutFidan.setLokasyon(fidanRequest.getLokasyon());
            mevcutFidan.setYasAy(fidanRequest.getYasAy());

            if (fidanRequest.getSaglikliMi() != null) {
                mevcutFidan.setSaglikliMi(fidanRequest.getSaglikliMi());
            }

            return fidanRepository.save(mevcutFidan);
        }

        return null;
    }

    @Transactional
    public boolean fidanSil(Long id) {
        Optional<Fidan> opsiyonelFidan = fidanRepository.findById(id);

        if (opsiyonelFidan.isPresent()) {
            fidanRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public List<Fidan> saglikDurumunaGoreGetir(boolean saglikliMi) {
        return fidanRepository.findBySaglikliMi(saglikliMi);
    }

    public List<Fidan> tureGoreAra(String tur) {
        return fidanRepository.findByTurContainingIgnoreCase(tur);
    }

    public List<Fidan> lokasyonVeSaglikDurumunaGoreFiltrele(String lokasyon, boolean saglikliMi) {
        return fidanRepository.findByLokasyonAndSaglikliMi(lokasyon, saglikliMi);
    }

    public long saglikDurumunaGoreSay(boolean saglikliMi) {
        return fidanRepository.countBySaglikliMi(saglikliMi);
    }

    public boolean turSistemdeVarMi(String tur) {
        return fidanRepository.existsByTurIgnoreCase(tur);
    }

    @Transactional
    public Fidan fidanEkleVeRollbackTestiYap(FidanRequest fidanRequest) {
        Fidan fidan = new Fidan();

        fidan.setTur(fidanRequest.getTur());
        fidan.setLokasyon(fidanRequest.getLokasyon());
        fidan.setYasAy(fidanRequest.getYasAy());

        if (fidanRequest.getSaglikliMi() != null) {
            fidan.setSaglikliMi(fidanRequest.getSaglikliMi());
        } else {
            fidan.setSaglikliMi(true);
        }

        Fidan kaydedilenFidan = fidanRepository.save(fidan);

        if (true) {
            throw new RuntimeException("Rollback testi için bilinçli hata oluşturuldu.");
        }

        return kaydedilenFidan;
    }
}