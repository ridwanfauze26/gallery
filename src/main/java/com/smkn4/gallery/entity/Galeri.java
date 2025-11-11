package com.smkn4.gallery.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "galeri")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Galeri {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama")
    private String nama;

    @Column(name = "deskripsi")
    private String deskripsi;

    @Column(name = "kategori_id")
    private Long kategoriId;

    @Column(name = "status")
    private Boolean status;

    @Column(name = "urutan")
    private Integer urutan;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
