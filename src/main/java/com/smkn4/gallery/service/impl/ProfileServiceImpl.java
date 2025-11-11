package com.smkn4.gallery.service.impl;

import com.smkn4.gallery.entity.Profile;
import com.smkn4.gallery.exception.NotFoundException;
import com.smkn4.gallery.repository.ProfileRepository;
import com.smkn4.gallery.service.ProfileService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;

    @Override
    public List<Profile> findAll() {
        return profileRepository.findAll();
    }

    @Override
    public Profile findById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Profile not found with id " + id));
    }

    @Override
    public Profile save(Profile profile) {
        return profileRepository.save(profile);
    }

    @Override
    public Profile update(Long id, Profile profile) {
        Profile existing = findById(id);
        profile.setId(existing.getId());
        return profileRepository.save(profile);
    }

    @Override
    public void delete(Long id) {
        Profile existing = findById(id);
        profileRepository.delete(existing);
    }
}
