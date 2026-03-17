package com.eli.example.caroop.entity;

/**
 * Contoh "entity" sederhana untuk layer repository.
 * Di dunia nyata ini bisa jadi @Entity JPA yang mewakili tabel MOBIL di database.
 *
 * Di example ini kita pakai sebagai struktur data mock (in-memory).
 */
public class MobilEntity {

    private final Long id;
    private final String tipe; // misal: "SPORT", "TRUK"
    private final String merk;
    private final String model;
    private final Double muatanMaksKg; // hanya relevan untuk truk

    public MobilEntity(Long id,
                       String tipe,
                       String merk,
                       String model,
                       Double muatanMaksKg) {
        this.id = id;
        this.tipe = tipe;
        this.merk = merk;
        this.model = model;
        this.muatanMaksKg = muatanMaksKg;
    }

    public Long getId() {
        return id;
    }

    public String getTipe() {
        return tipe;
    }

    public String getMerk() {
        return merk;
    }

    public String getModel() {
        return model;
    }

    public Double getMuatanMaksKg() {
        return muatanMaksKg;
    }
}

