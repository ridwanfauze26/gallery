package com.smkn4.gallery.service;

import com.smkn4.gallery.entity.Profile;
import java.util.List;

public interface ProfileService {
    List<Profile> findAll();
    Profile findById(Long id);
    Profile save(Profile profile);
    Profile update(Long id, Profile profile);
    void delete(Long id);
}
