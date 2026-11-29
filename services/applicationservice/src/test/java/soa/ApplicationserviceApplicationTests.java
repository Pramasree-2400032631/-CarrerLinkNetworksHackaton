
package soa;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import soa.client.JobClient;
import soa.client.ProfileClient;
import soa.model.Application;
import soa.repo.ApplicationRepo;
import soa.service.ApplicationService;

@ExtendWith(MockitoExtension.class)
class ApplicationserviceApplicationTests {

    @Mock
    private ApplicationRepo applicationRepo;

    @Mock
    private JobClient jobClient;

    @Mock
    private ProfileClient profileClient;

    @InjectMocks
    private ApplicationService applicationService;

    // Test 1: Apply for a job
    @Test
    void testApplyForJob() {
        Application application = mock(Application.class);

        when(application.getJobId()).thenReturn(1L);
        when(application.getCandidateId()).thenReturn(2L);
        when(applicationRepo.save(application)).thenReturn(application);

        Application result =
                applicationService.applyForJob(application);

        assertNotNull(result);

        verify(jobClient).getJobById(1L);
        verify(profileClient).getProfileById(2L);
        verify(application).setStatus("APPLIED");
        verify(application).setAppliedDate(any(LocalDateTime.class));
        verify(applicationRepo).save(application);
    }

    // Test 2: Get all applications
    @Test
    void testGetAllApplications() {
        List<Application> applications =
                List.of(mock(Application.class), mock(Application.class));

        when(applicationRepo.findAll()).thenReturn(applications);

        List<Application> result =
                applicationService.getAllApplications();

        assertEquals(2, result.size());
        verify(applicationRepo).findAll();
    }

    // Test 3: Get application by ID
    @Test
    void testGetApplicationById() {
        Application application = mock(Application.class);

        when(applicationRepo.findById(1L))
                .thenReturn(Optional.of(application));

        Application result =
                applicationService.getApplicationById(1L);

        assertNotNull(result);
        assertSame(application, result);
        verify(applicationRepo).findById(1L);
    }

    // Test 4: Get application with invalid ID
    @Test
    void testGetApplicationByInvalidId() {
        when(applicationRepo.findById(100L))
                .thenReturn(Optional.empty());

        Application result =
                applicationService.getApplicationById(100L);

        assertNull(result);
        verify(applicationRepo).findById(100L);
    }

    // Test 5: Update application status
    @Test
    void testUpdateStatus() {
        Application application = mock(Application.class);

        when(applicationRepo.findById(1L))
                .thenReturn(Optional.of(application));

        when(applicationRepo.save(application))
                .thenReturn(application);

        Application result =
                applicationService.updateStatus(1L, "SHORTLISTED");

        assertNotNull(result);
        verify(application).setStatus("SHORTLISTED");
        verify(applicationRepo).save(application);
    }

    // Test 6: Update application with invalid ID
    @Test
    void testUpdateInvalidApplication() {
        when(applicationRepo.findById(100L))
                .thenReturn(Optional.empty());

        Application result =
                applicationService.updateStatus(100L, "SHORTLISTED");

        assertNull(result);
        verify(applicationRepo, never()).save(any(Application.class));
    }

    // Test 7: Delete application
    @Test
    void testDeleteApplication() {
        applicationService.deleteApplication(1L);

        verify(applicationRepo).deleteById(1L);
    }
}
