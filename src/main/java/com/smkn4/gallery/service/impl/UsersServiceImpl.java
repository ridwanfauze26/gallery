package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Users;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.UsersRepository;
import com.smkn4.gallery.service.UsersService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {

    private final UsersRepository usersRepository;

    @Override
    public List<Users> findAll() {
        return usersRepository.findAll();
    }

    @Override
    public Users findById(Long id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id " + id));
    }

    @Override
    public Users save(Users users) {
        return usersRepository.save(users);
    }

    @Override
    public Users update(Long id, Users users) {
        Users existing = findById(id);
        users.setId(existing.getId());
        return usersRepository.save(users);
    }

    @Override
    public void delete(Long id) {
        Users existing = findById(id);
        usersRepository.delete(existing);
    }
}
