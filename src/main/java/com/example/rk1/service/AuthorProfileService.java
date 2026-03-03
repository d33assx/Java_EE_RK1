package com.example.rk1.service;

import com.example.rk1.entity.Author;
import com.example.rk1.entity.AuthorProfile;
import com.example.rk1.exception.DuplicateResourceException;
import com.example.rk1.exception.ResourceNotFoundException;
import com.example.rk1.repository.AuthorProfileRepository;
import com.example.rk1.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorProfileService {

    @Autowired
    private AuthorProfileRepository profileRepository;

    @Autowired
    private AuthorRepository authorRepository;

    public List<AuthorProfile> getAllProfiles() {
        return profileRepository.findAll();
    }

    public AuthorProfile getProfileById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author profile not found with id: " + id));
    }

    public AuthorProfile createProfile(AuthorProfile profile) {
        if (profileRepository.findByEmail(profile.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Profile with email " + profile.getEmail() + " already exists");
        }

        if (profile.getAuthor() != null && profile.getAuthor().getId() != null) {
            Author author = authorRepository.findById(profile.getAuthor().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + profile.getAuthor().getId()));
            profile.setAuthor(author);
        }

        return profileRepository.save(profile);
    }

    public AuthorProfile updateProfile(Long id, AuthorProfile profileDetails) {
        AuthorProfile profile = getProfileById(id);

        if (!profile.getEmail().equals(profileDetails.getEmail()) &&
                profileRepository.findByEmail(profileDetails.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Profile with email " + profileDetails.getEmail() + " already exists");
        }

        profile.setBiography(profileDetails.getBiography());
        profile.setEmail(profileDetails.getEmail());
        profile.setWebsite(profileDetails.getWebsite());

        return profileRepository.save(profile);
    }

    public void deleteProfile(Long id) {
        AuthorProfile profile = getProfileById(id);
        profileRepository.delete(profile);
    }
}
