package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Foto;
import java.util.List;

public interface FotoService {
    List<Foto> findAll();
    Foto findById(Long id);
    Foto save(Foto foto);
    Foto update(Long id, Foto foto);
    void delete(Long id);
}
