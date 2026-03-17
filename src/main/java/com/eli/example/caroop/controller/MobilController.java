package com.eli.example.caroop.controller;

import com.eli.example.caroop.model.Mobil;
import com.eli.example.caroop.model.MobilResponse;
import com.eli.example.caroop.model.MobilTruk;
import com.eli.example.caroop.service.SimulasiMobilService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller REST yang expose endpoint berbasis analogi mobil.
 *
 * Endpoint:
 *   GET /api/mobil/contoh  -> lihat daftar mobil (sport + truk) dengan properti OOP-nya.
 */
@RestController
@RequestMapping("/api/mobil")
public class MobilController {

    private final SimulasiMobilService simulasiMobilService;
    private static final double DEFAULT_MIN_KECEPATAN_CEPAT = 100.0;

    public MobilController(SimulasiMobilService simulasiMobilService) {
        this.simulasiMobilService = simulasiMobilService;
    }

    @GetMapping("/contoh")
    public List<MobilResponse> getContohMobil() {
        List<Mobil> mobilList = simulasiMobilService.getContohMobil();

        return mobilList.stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Contoh endpoint yang memanggil bisnis logic filter di service.
     * GET /api/mobil/contoh-cepat -> hanya mobil yang punya kecepatan minimal tertentu.
     */
    @GetMapping("/contoh-cepat")
    public List<MobilResponse> getMobilCepat() {
        List<Mobil> mobilList = simulasiMobilService.getMobilDenganKecepatanMinimal(DEFAULT_MIN_KECEPATAN_CEPAT);

        return mobilList.stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Contoh endpoint yang memanggil bisnis logic agregasi di service.
     * GET /api/mobil/statistik-bbm -> menampilkan statistik konsumsi BBM.
     */
    @GetMapping("/statistik-bbm")
    public java.util.Map<String, Object> getStatistikBbm() {
        var stats = simulasiMobilService.getStatistikKonsumsiBbmPer100Km();
        return java.util.Map.of(
                "count", stats.getCount(),
                "min", stats.getMin(),
                "max", stats.getMax(),
                "average", stats.getAverage()
        );
    }

    /**
     * Contoh endpoint yang hanya mengembalikan mobil truk.
     * GET /api/mobil/truk -> daftar truk dengan Muatan Maks.
     */
    @GetMapping("/truk")
    public List<MobilResponse> getTrukSaja() {
        List<MobilTruk> trukList = simulasiMobilService.getSemuaTruk();

        return trukList.stream()
                .map(this::toResponse)
                .toList();
    }

    private MobilResponse toResponse(Mobil mobil) {
        Double muatanMaksKg = null;
        if (mobil instanceof MobilTruk truk) {
            muatanMaksKg = truk.getMuatanMaksKg();
        }

        return new MobilResponse(
                mobil.getClass().getSimpleName(),
                mobil.getMerk(),
                mobil.getModel(),
                mobil.getKecepatan(),
                mobil.isMesinMenyala(),
                muatanMaksKg,
                mobil.hitungKonsumsiBbmPer100Km()
        );
    }
}

