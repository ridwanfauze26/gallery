package com.smkn4.gallery.controller;

import com.smkn4.gallery.entity.Profile;
import com.smkn4.gallery.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<Profile> list = profileService.findAll();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", list);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Profile data = profileService.findById(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", data);
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Profile profile) {
        Profile saved = profileService.save(profile);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data created successfully");
        res.put("data", saved);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Long id, @RequestBody Profile profile) {
        Profile updated = profileService.update(id, profile);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data updated successfully");
        res.put("data", updated);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        profileService.delete(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data deleted successfully");
        return ResponseEntity.ok(res);
    }
}
