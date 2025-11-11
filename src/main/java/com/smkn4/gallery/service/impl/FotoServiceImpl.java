package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Foto;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.FotoRepository;
import com.smkn4.gallery.service.FotoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class FotoServiceImpl implements FotoService {

    private final FotoRepository fotoRepository;

    @Override
    public List<Foto> findAll() {
        return fotoRepository.findAll();
    }

    @Override
    public Foto findById(Long id) {
        return fotoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Foto not found with id " + id));
    }

    @Override
    public Foto save(Foto foto) {
        return fotoRepository.save(foto);
    }

    @Override
    public Foto update(Long id, Foto foto) {
        Foto existing = findById(id);
        foto.setId(existing.getId());
        return fotoRepository.save(foto);
    }

    @Override
    public void delete(Long id) {
        Foto existing = findById(id);
        fotoRepository.delete(existing);
    }
}
