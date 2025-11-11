package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Petugas;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.PetugasRepository;
import com.smkn4.gallery.service.PetugasService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PetugasServiceImpl implements PetugasService {

    private final PetugasRepository petugasRepository;

    @Override
    public List<Petugas> findAll() {
        return petugasRepository.findAll();
    }

    @Override
    public Petugas findById(Long id) {
        return petugasRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Petugas not found with id " + id));
    }

    @Override
    public Petugas save(Petugas petugas) {
        return petugasRepository.save(petugas);
    }

    @Override
    public Petugas update(Long id, Petugas petugas) {
        Petugas existing = findById(id);
        petugas.setId(existing.getId());
        return petugasRepository.save(petugas);
    }

    @Override
    public void delete(Long id) {
        Petugas existing = findById(id);
        petugasRepository.delete(existing);
    }
}
