package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Posts;
import java.util.List;

public interface PostsService {
    List<Posts> findAll();
    Posts findById(Long id);
    Posts save(Posts posts);
    Posts update(Long id, Posts posts);
    void delete(Long id);
}
