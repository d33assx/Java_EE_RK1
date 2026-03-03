package com.example.rk1.controller;

import com.example.rk1.entity.AuthorProfile;
import com.example.rk1.service.AuthorProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class AuthorProfileController {

    @Autowired
    private AuthorProfileService profileService;

    @GetMapping
    public List<AuthorProfile> getAllProfiles() {
        return profileService.getAllProfiles();
    }

    @GetMapping("/{id}")
    public AuthorProfile getProfileById(@PathVariable Long id) {
        return profileService.getProfileById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuthorProfile createProfile(@Valid @RequestBody AuthorProfile profile) {
        return profileService.createProfile(profile);
    }

    @PutMapping("/{id}")
    public AuthorProfile updateProfile(@PathVariable Long id, @Valid @RequestBody AuthorProfile profile) {
        return profileService.updateProfile(id, profile);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProfile(@PathVariable Long id) {
        profileService.deleteProfile(id);
    }
}
