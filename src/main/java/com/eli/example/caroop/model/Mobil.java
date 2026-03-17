package com.eli.example.caroop.model;

/**
 * Blueprint / class dasar untuk mobil.
 * Menunjukkan konsep field (state) dan method (behaviour).
 */
public abstract class Mobil {

    private final String merk;
    private final String model;
    private int kecepatan; // km/jam
    private boolean mesinMenyala;

    protected Mobil(String merk, String model) {
        this.merk = merk;
        this.model = model;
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

    public void nyalakanMesin() {
        this.mesinMenyala = true;
        this.kecepatan = 0;
    }

    public void matikanMesin() {
        this.mesinMenyala = false;
        this.kecepatan = 0;
    }

    /**
     * Gas mobil sampai kecepatan tertentu.
     * Implementasi default sederhana, bisa dioverride di subclass.
     */
    public void gas(int targetKecepatan) {
        if (!mesinMenyala) {
            throw new IllegalStateException("Mesin belum dinyalakan");
        }
        if (targetKecepatan < 0) {
            throw new IllegalArgumentException("Kecepatan tidak boleh negatif");
        }
        this.kecepatan = targetKecepatan;
    }

    public void rem() {
        this.kecepatan = 0;
    }

    /**
     * Polymorphism: tiap jenis mobil bisa punya cara perhitungan konsumsi BBM berbeda.
     */
    public abstract double hitungKonsumsiBbmPer100Km();
}

