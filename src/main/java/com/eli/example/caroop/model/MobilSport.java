package com.eli.example.caroop.model;

/**
 * Contoh inheritance + polymorphism:
 * MobilSport mewarisi Mobil, tapi perilaku gas & konsumsi BBM bisa berbeda.
 */
public class MobilSport extends Mobil {

    public MobilSport(String merk, String model) {
        super(merk, model);
    }

    @Override
    public void gas(int targetKecepatan) {
        // Mobil sport responsif: batasi kecepatan maksimal lebih tinggi
        if (targetKecepatan > 250) {
            targetKecepatan = 250;
        }
        super.gas(targetKecepatan);
    }

    @Override
    public double hitungKonsumsiBbmPer100Km() {
        // Anggap mobil sport lebih boros
        return 12.5; // liter per 100km (contoh angka saja)
    }
}

