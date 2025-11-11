package com.smkn4.gallery.controller;

import com.smkn4.gallery.entity.Kategori;
import com.smkn4.gallery.service.KategoriService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/kategori")
@RequiredArgsConstructor
public class KategoriController {

    private final KategoriService kategoriService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<Kategori> list = kategoriService.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Data retrieved successfully");
        response.put("data", list);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Kategori kategori = kategoriService.findById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Data retrieved successfully");
        response.put("data", kategori);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Kategori kategori) {
        Kategori saved = kategoriService.save(kategori);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Data created successfully");
        response.put("data", saved);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Long id, @RequestBody Kategori kategori) {
        Kategori updated = kategoriService.update(id, kategori);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Data updated successfully");
        response.put("data", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        kategoriService.delete(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Data deleted successfully");
        return ResponseEntity.ok(response);
    }
}
