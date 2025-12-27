package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Profile;

public interface ProfileService {
    Profile addProfile(Profile profile);
    List<Profile> getAllProfiles();
    Profile getProfileById(Long id);
    Profile updateProfile(Long id, Profile profile);
    void deleteProfile(Long id);
    List<Profile> getProfilesByName(String firstName);
    List<Profile> getProfilesByNameAndAddress(String firstName, String address);
} 
