package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile addProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepo.findById(id).orElse(null);
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {
        profile.setId(id);
        return profileRepo.save(profile);
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepo.deleteById(id);
    }

    @Override
    public List<Profile> getProfilesByName(String firstName) {
        return profileRepo.findByFirstName(firstName);
    }

    @Override
    public List<Profile> getProfilesByNameAndAddress(String firstName, String address) {
        return profileRepo.findByFirstNameAndAddress(firstName, address);
    }
}

