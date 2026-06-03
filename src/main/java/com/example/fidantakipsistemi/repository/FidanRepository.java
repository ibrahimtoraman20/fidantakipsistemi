package com.example.fidantakipsistemi.repository;

import com.example.fidantakipsistemi.entity.Fidan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FidanRepository extends JpaRepository<Fidan, Long> {

    List<Fidan> findBySaglikliMi(boolean saglikliMi);

    List<Fidan> findByTurContainingIgnoreCase(String tur);

    List<Fidan> findByLokasyonAndSaglikliMi(String lokasyon, boolean saglikliMi);

    long countBySaglikliMi(boolean saglikliMi);

    boolean existsByTurIgnoreCase(String tur);
}