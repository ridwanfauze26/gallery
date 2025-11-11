package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Users;
import java.util.List;

public interface UsersService {
    List<Users> findAll();
    Users findById(Long id);
    Users save(Users users);
    Users update(Long id, Users users);
    void delete(Long id);
}
