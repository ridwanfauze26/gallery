package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Galeri;
import java.util.List;

public interface GaleriService {
    List<Galeri> findAll();
    Galeri findById(Long id);
    Galeri save(Galeri galeri);
    Galeri update(Long id, Galeri galeri);
    void delete(Long id);
}
