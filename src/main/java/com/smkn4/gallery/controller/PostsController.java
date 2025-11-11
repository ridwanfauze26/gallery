package com.smkn4.gallery.controller;

import com.smkn4.gallery.entity.Posts;
import com.smkn4.gallery.service.PostsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostsController {

    private final PostsService postsService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<Posts> list = postsService.findAll();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", list);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Posts data = postsService.findById(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data retrieved successfully");
        res.put("data", data);
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Posts posts) {
        Posts saved = postsService.save(posts);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data created successfully");
        res.put("data", saved);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Long id, @RequestBody Posts posts) {
        Posts updated = postsService.update(id, posts);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data updated successfully");
        res.put("data", updated);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        postsService.delete(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", "Data deleted successfully");
        return ResponseEntity.ok(res);
    }
}
