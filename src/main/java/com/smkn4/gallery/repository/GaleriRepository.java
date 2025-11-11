package com.smkn4.gallery.repository;

import com.smkn4.gallery.entity.Galeri;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GaleriRepository extends JpaRepository<Galeri, Long> {
}
