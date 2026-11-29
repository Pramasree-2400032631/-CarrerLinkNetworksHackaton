
package soa;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import soa.model.Profile;
import soa.repo.ProfileRepo;
import soa.service.ProfileService;

@ExtendWith(MockitoExtension.class)
class ProfileserviceApplicationTests {

    @Mock
    private ProfileRepo profileRepo;

    @InjectMocks
    private ProfileService profileService;

    // Test 1: Add a profile
    @Test
    void testAddProfile() {
        Profile profile = mock(Profile.class);

        when(profileRepo.save(profile)).thenReturn(profile);

        Profile result = profileService.addProfile(profile);

        assertNotNull(result);
        assertSame(profile, result);
        verify(profileRepo).save(profile);
    }

    // Test 2: Get all profiles
    @Test
    void testGetAllProfiles() {
        List<Profile> profiles =
                List.of(mock(Profile.class), mock(Profile.class));

        when(profileRepo.findAll()).thenReturn(profiles);

        List<Profile> result = profileService.getAllProfiles();

        assertEquals(2, result.size());
        verify(profileRepo).findAll();
    }

    // Test 3: Get profile by ID
    @Test
    void testGetProfileById() {
        Profile profile = mock(Profile.class);

        when(profileRepo.findById(1L))
                .thenReturn(Optional.of(profile));

        Profile result = profileService.getProfileById(1L);

        assertNotNull(result);
        assertSame(profile, result);
        verify(profileRepo).findById(1L);
    }

    // Test 4: Get profile with invalid ID
    @Test
    void testGetProfileByInvalidId() {
        when(profileRepo.findById(100L))
                .thenReturn(Optional.empty());

        Profile result = profileService.getProfileById(100L);

        assertNull(result);
        verify(profileRepo).findById(100L);
    }

    // Test 5: Update an existing profile

@Test
void testUpdateProfile() {
    Profile existingProfile = new Profile();
    Profile updatedProfile = new Profile();

    updatedProfile.setUserId(2L);
    updatedProfile.setName("Sree Updated");
    updatedProfile.setEmail("updated@gmail.com");
    updatedProfile.setPhone("9876543210");
    updatedProfile.setSkills("Java, Spring Boot");
    updatedProfile.setEducation("B.Tech");
    updatedProfile.setExperience("Fresher");
    updatedProfile.setRole("JOB_SEEKER");

    when(profileRepo.findById(1L))
            .thenReturn(Optional.of(existingProfile));

    when(profileRepo.save(existingProfile))
            .thenReturn(existingProfile);

    Profile result =
            profileService.updateProfile(1L, updatedProfile);

    assertNotNull(result);
    assertEquals(2L, result.getUserId());
    assertEquals("Sree Updated", result.getName());
    assertEquals("updated@gmail.com", result.getEmail());
    assertEquals("9876543210", result.getPhone());
    assertEquals("Java, Spring Boot", result.getSkills());
    assertEquals("B.Tech", result.getEducation());
    assertEquals("Fresher", result.getExperience());
    assertEquals("JOB_SEEKER", result.getRole());

    verify(profileRepo).save(existingProfile);
}


    // Test 6: Update profile with invalid ID
    @Test
    void testUpdateInvalidProfile() {
        Profile updatedProfile = mock(Profile.class);

        when(profileRepo.findById(100L))
                .thenReturn(Optional.empty());

        Profile result =
                profileService.updateProfile(100L, updatedProfile);

        assertNull(result);
        verify(profileRepo, never()).save(any(Profile.class));
    }

    // Test 7: Delete profile
    @Test
    void testDeleteProfile() {
        profileService.deleteProfile(1L);

        verify(profileRepo).deleteById(1L);
    }
}
