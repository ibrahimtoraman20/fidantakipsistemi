package com.example.fidantakipsistemi.controller;

import com.example.fidantakipsistemi.dto.FidanRequest;
import com.example.fidantakipsistemi.entity.Fidan;
import com.example.fidantakipsistemi.service.FidanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fidanlar")
public class FidanController {

    private final FidanService fidanService;

    public FidanController(FidanService fidanService) {
        this.fidanService = fidanService;
    }

    @GetMapping
    public List<Fidan> getAllFidans() {
        return fidanService.tumFidanlariGetir();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fidan> getFidanById(@PathVariable Long id) {
        return fidanService.fidanGetirById(id)
                .map(fidan -> ResponseEntity.ok(fidan))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Fidan> createFidan(@Valid @RequestBody FidanRequest fidanRequest) {
        Fidan createdFidan = fidanService.fidanEkle(fidanRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFidan);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fidan> updateFidan(
            @PathVariable Long id,
            @Valid @RequestBody FidanRequest fidanRequest
    ) {
        Fidan updatedFidan = fidanService.fidanGuncelle(id, fidanRequest);

        if (updatedFidan != null) {
            return ResponseEntity.ok(updatedFidan);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFidan(@PathVariable Long id) {
        boolean deleted = fidanService.fidanSil(id);

        if (deleted) {
            return ResponseEntity.ok("Fidan silindi.");
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/saglikli/{saglikliMi}")
    public List<Fidan> getFidansBySaglikStatus(@PathVariable boolean saglikliMi) {
        return fidanService.saglikDurumunaGoreGetir(saglikliMi);
    }

    @GetMapping("/search")
    public List<Fidan> searchFidansByTur(@RequestParam String tur) {
        return fidanService.tureGoreAra(tur);
    }

    @GetMapping("/filter")
    public List<Fidan> filterFidans(
            @RequestParam String lokasyon,
            @RequestParam boolean saglikliMi
    ) {
        return fidanService.lokasyonVeSaglikDurumunaGoreFiltrele(lokasyon, saglikliMi);
    }

    @GetMapping("/count")
    public long countFidansBySaglikStatus(@RequestParam boolean saglikliMi) {
        return fidanService.saglikDurumunaGoreSay(saglikliMi);
    }

    @GetMapping("/exists")
    public boolean existsFidanByTur(@RequestParam String tur) {
        return fidanService.turSistemdeVarMi(tur);
    }

    @PostMapping("/rollback-test")
    public ResponseEntity<Fidan> createFidanWithRollbackTest(@Valid @RequestBody FidanRequest fidanRequest) {
        Fidan createdFidan = fidanService.fidanEkleVeRollbackTestiYap(fidanRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFidan);
    }
}