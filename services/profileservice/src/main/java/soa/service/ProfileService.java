package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.model.Profile;
import soa.repo.ProfileRepo;

@Service
public class ProfileService {

    private final ProfileRepo profileRepo;

    public ProfileService(ProfileRepo profileRepo) {
        this.profileRepo = profileRepo;
    }

    public Profile addProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    public Profile getProfileById(Long id) {
        return profileRepo.findById(id).orElse(null);
    }

    public Profile updateProfile(Long id, Profile profile) {

        Profile existingProfile = profileRepo.findById(id).orElse(null);

        if (existingProfile != null) {

            existingProfile.setUserId(profile.getUserId());
            existingProfile.setName(profile.getName());
            existingProfile.setEmail(profile.getEmail());
            existingProfile.setPhone(profile.getPhone());
            existingProfile.setSkills(profile.getSkills());
            existingProfile.setEducation(profile.getEducation());
            existingProfile.setExperience(profile.getExperience());
            existingProfile.setRole(profile.getRole());

            return profileRepo.save(existingProfile);
        }

        return null;
    }

    public void deleteProfile(Long id) {
        profileRepo.deleteById(id);
    }
}