package com.smkn4.gallery.controller;

import com.smkn4.gallery.entity.Users;
import com.smkn4.gallery.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<Users> list = usersService.findAll();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", list);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Users data = usersService.findById(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", data);
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Users users) {
        Users saved = usersService.save(users);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data created successfully");
        res.put("data", saved);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Long id, @RequestBody Users users) {
        Users updated = usersService.update(id, users);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data updated successfully");
        res.put("data", updated);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        usersService.delete(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data deleted successfully");
        return ResponseEntity.ok(res);
    }
}
