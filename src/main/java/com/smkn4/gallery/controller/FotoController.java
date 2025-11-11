package com.smkn4.gallery.controller;

import com.smkn4.gallery.entity.Foto;
import com.smkn4.gallery.service.FotoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/foto")
@RequiredArgsConstructor
public class FotoController {

    private final FotoService fotoService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<Foto> list = fotoService.findAll();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", list);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Foto data = fotoService.findById(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", data);
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Foto foto) {
        Foto saved = fotoService.save(foto);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data created successfully");
        res.put("data", saved);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Long id, @RequestBody Foto foto) {
        Foto updated = fotoService.update(id, foto);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data updated successfully");
        res.put("data", updated);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        fotoService.delete(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data deleted successfully");
        return ResponseEntity.ok(res);
    }
}
