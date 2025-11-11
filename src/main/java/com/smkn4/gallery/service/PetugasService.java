package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Petugas;
import java.util.List;

public interface PetugasService {
    List<Petugas> findAll();
    Petugas findById(Long id);
    Petugas save(Petugas petugas);
    Petugas update(Long id, Petugas petugas);
    void delete(Long id);
}
