package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Kategori;
import java.util.List;

public interface KategoriService {
    List<Kategori> findAll();
    Kategori findById(Long id);
    Kategori save(Kategori kategori);
    Kategori update(Long id, Kategori kategori);
    void delete(Long id);
}
