package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Kategori;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.KategoriRepository;
import com.smkn4.gallery.service.KategoriService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class KategoriServiceImpl implements KategoriService {

    private final KategoriRepository kategoriRepository;

    @Override
    public List<Kategori> findAll() {
        return kategoriRepository.findAll();
    }

    @Override
    public Kategori findById(Long id) {
        return kategoriRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kategori not found with id " + id));
    }

    @Override
    public Kategori save(Kategori kategori) {
        return kategoriRepository.save(kategori);
    }

    @Override
    public Kategori update(Long id, Kategori kategori) {
        Kategori existing = findById(id);
        kategori.setId(existing.getId());
        return kategoriRepository.save(kategori);
    }

    @Override
    public void delete(Long id) {
        Kategori existing = findById(id);
        kategoriRepository.delete(existing);
    }
}
