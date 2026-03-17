package com.eli.example.caroop.repository;

import com.eli.example.caroop.model.Mobil;
import com.eli.example.caroop.entity.MobilEntity;
import com.eli.example.caroop.model.MobilSport;
import com.eli.example.caroop.model.MobilTruk;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Implementasi sederhana MobilRepository yang menyimpan data di memory.
 * Di sini kita punya "entity" (MobilEntity) sebagai representasi data mentah,
 * lalu di-mapping ke object domain Mobil/MobilSport/MobilTruk.
 */
@Repository
public class InMemoryMobilRepository implements MobilRepository {

    private final List<MobilEntity> dataEntity;

    public InMemoryMobilRepository() {
        // Mock data seolah-olah hasil query dari database
        this.dataEntity = List.of(
                new MobilEntity(1L, "SPORT", "SuperFast", "X1", null),
                new MobilEntity(2L, "TRUK", "HeavyDuty", "CargoMax", 10_000.0)
        );
    }

    @Override
    public List<Mobil> findAll() {
        return dataEntity.stream()
                .map(this::toDomain)
                .toList();
    }

    private Mobil toDomain(MobilEntity entity) {
        Mobil mobil;
        if ("TRUK".equalsIgnoreCase(entity.getTipe())) {
            mobil = new MobilTruk(entity.getMerk(), entity.getModel(), entity.getMuatanMaksKg());
            mobil.nyalakanMesin();
            mobil.gas(80);
        } else {
            mobil = new MobilSport(entity.getMerk(), entity.getModel());
            mobil.nyalakanMesin();
            mobil.gas(180);
        }
        return mobil;
    }
}

