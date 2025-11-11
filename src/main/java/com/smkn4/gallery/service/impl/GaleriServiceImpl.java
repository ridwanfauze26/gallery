package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Galeri;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.GaleriRepository;
import com.smkn4.gallery.service.GaleriService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class GaleriServiceImpl implements GaleriService {

    private final GaleriRepository galeriRepository;

    @Override
    public List<Galeri> findAll() {
        return galeriRepository.findAll();
    }

    @Override
    public Galeri findById(Long id) {
        return galeriRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Galeri not found with id " + id));
    }

    @Override
    public Galeri save(Galeri galeri) {
        return galeriRepository.save(galeri);
    }

    @Override
    public Galeri update(Long id, Galeri galeri) {
        Galeri existing = findById(id);
        galeri.setId(existing.getId());
        return galeriRepository.save(galeri);
    }

    @Override
    public void delete(Long id) {
        Galeri existing = findById(id);
        galeriRepository.delete(existing);
    }
}
