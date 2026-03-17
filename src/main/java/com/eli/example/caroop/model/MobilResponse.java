package com.eli.example.caroop.model;

/**
 * DTO sederhana untuk mengirim data mobil ke client.
 * Diubah dari record ke class biasa supaya kompatibel dengan semua versi Java.
 */
public class MobilResponse {

    private final String tipe;
    private final String merk;
    private final String model;
    private final int kecepatan;
    private final boolean mesinMenyala;
    private final Double muatanMaksKg;
    private final double konsumsiBbmPer100Km;

    public MobilResponse(String tipe,
                         String merk,
                         String model,
                         int kecepatan,
                         boolean mesinMenyala,
                         Double muatanMaksKg,
                         double konsumsiBbmPer100Km) {
        this.tipe = tipe;
        this.merk = merk;
        this.model = model;
        this.kecepatan = kecepatan;
        this.mesinMenyala = mesinMenyala;
        this.muatanMaksKg = muatanMaksKg;
        this.konsumsiBbmPer100Km = konsumsiBbmPer100Km;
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

    public int getKecepatan() {
        return kecepatan;
    }

    public boolean isMesinMenyala() {
        return mesinMenyala;
    }

    public Double getMuatanMaksKg() {
        return muatanMaksKg;
    }

    public double getKonsumsiBbmPer100Km() {
        return konsumsiBbmPer100Km;
    }
}

