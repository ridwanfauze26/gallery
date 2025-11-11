package com.smkn4.gallery.repository;

import com.smkn4.gallery.entity.Petugas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetugasRepository extends JpaRepository<Petugas, Long> {
}
