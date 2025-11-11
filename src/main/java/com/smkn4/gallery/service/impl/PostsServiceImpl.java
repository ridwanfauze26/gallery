package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Posts;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.PostsRepository;
import com.smkn4.gallery.service.PostsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PostsServiceImpl implements PostsService {

    private final PostsRepository postsRepository;

    @Override
    public List<Posts> findAll() {
        return postsRepository.findAll();
    }

    @Override
    public Posts findById(Long id) {
        return postsRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Posts not found with id " + id));
    }

    @Override
    public Posts save(Posts posts) {
        return postsRepository.save(posts);
    }

    @Override
    public Posts update(Long id, Posts posts) {
        Posts existing = findById(id);
        posts.setId(existing.getId());
        return postsRepository.save(posts);
    }

    @Override
    public void delete(Long id) {
        Posts existing = findById(id);
        postsRepository.delete(existing);
    }
}
