package com.eli.example.caroop.model;

/**
 * Contoh subclass lain: MobilTruk.
 * Masih Mobil, tapi karakteristik konsumsi BBM dan batas kecepatan berbeda.
 */
public class MobilTruk extends Mobil {

    private final double muatanMaksKg;

    public MobilTruk(String merk, String model, double muatanMaksKg) {
        super(merk, model);
        this.muatanMaksKg = muatanMaksKg;
    }

    public double getMuatanMaksKg() {
        return muatanMaksKg;
    }

    @Override
    public void gas(int targetKecepatan) {
        // Truk kecepatannya kita batasi, misalnya maksimum 120 km/jam
        if (targetKecepatan > 120) {
            targetKecepatan = 120;
        }
        super.gas(targetKecepatan);
    }

    @Override
    public double hitungKonsumsiBbmPer100Km() {
        // Asumsi truk sedikit lebih irit (tapi pelan), angka contoh
        return 8.0;
    }
}

