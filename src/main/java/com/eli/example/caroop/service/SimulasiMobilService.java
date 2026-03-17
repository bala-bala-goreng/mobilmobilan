package com.eli.example.caroop.service;

import com.eli.example.caroop.model.Mobil;
import com.eli.example.caroop.model.MobilTruk;
import com.eli.example.caroop.repository.MobilRepository;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

/**
 * Service sederhana untuk mensimulasikan beberapa jenis mobil.
 * Di sini service tidak membuat data sendiri, tetapi mengambil dari repository,
 * lalu menerapkan beberapa bisnis logic (filter, agregasi, dsb).
 */
@Service
public class SimulasiMobilService {

    private final MobilRepository mobilRepository;

    public SimulasiMobilService(MobilRepository mobilRepository) {
        this.mobilRepository = mobilRepository;
    }

    /**
     * Contoh paling dasar: hanya mengambil semua mobil dari repository.
     */
    public List<Mobil> getContohMobil() {
        return mobilRepository.findAll();
    }

    /**
     * Contoh bisnis logic:
     * Mengambil semua mobil yang punya kecepatan minimal tertentu.
     */
    public List<Mobil> getMobilDenganKecepatanMinimal(double minKecepatan) {
        return mobilRepository.findAll().stream()
                .filter(m -> m.getKecepatan() >= minKecepatan)
                .toList();
    }

    /**
     * Contoh bisnis logic agregasi:
     * Menghitung statistik konsumsi BBM per 100Km untuk seluruh mobil yang ada.
     */
    public DoubleSummaryStatistics getStatistikKonsumsiBbmPer100Km() {
        return mobilRepository.findAll().stream()
                .mapToDouble(Mobil::hitungKonsumsiBbmPer100Km)
                .summaryStatistics();
    }

    /**
     * Contoh bisnis logic khusus tipe tertentu:
     * Mengambil hanya mobil yang bertipe truk.
     */
    public List<MobilTruk> getSemuaTruk() {
        return mobilRepository.findAll().stream()
                .filter(m -> m instanceof MobilTruk)
                .map(m -> (MobilTruk) m)
                .toList();
    }
}

