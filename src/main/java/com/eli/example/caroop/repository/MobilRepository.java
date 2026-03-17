package com.eli.example.caroop.repository;

import com.eli.example.caroop.model.Mobil;

import java.util.List;

/**
 * Repository interface untuk akses data Mobil.
 * Saat ini pakai in-memory implementation, nanti bisa diganti ke database.
 */
public interface MobilRepository {

    List<Mobil> findAll();
}

