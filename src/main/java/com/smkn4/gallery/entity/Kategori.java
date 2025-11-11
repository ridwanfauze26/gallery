package com.smkn4.gallery.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "kategori")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Kategori {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama")
    private String nama;

    @Column(name = "slug")
    private String slug;

    @Column(name = "deskripsi")
    private String deskripsi;

    @Column(name = "icon")
    private String icon;

    @Column(name = "status")
    private Boolean status;

    @Column(name = "urutan")
    private Integer urutan;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
