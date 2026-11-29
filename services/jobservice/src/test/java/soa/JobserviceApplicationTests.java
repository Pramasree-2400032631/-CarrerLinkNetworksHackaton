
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

import soa.model.Job;
import soa.repo.JobRepo;
import soa.service.JobService;

@ExtendWith(MockitoExtension.class)
class JobserviceApplicationTests {

    @Mock
    private JobRepo jobRepo;

    @InjectMocks
    private JobService jobService;

    // Test 1: Add a new job
    @Test
    void testAddJob() {
        Job job = new Job();

        when(jobRepo.save(job)).thenReturn(job);

        Job result = jobService.addJob(job);

        assertNotNull(result);
        assertSame(job, result);
        verify(jobRepo).save(job);
    }

    // Test 2: Get all jobs
    @Test
    void testGetAllJobs() {
        List<Job> jobs = List.of(new Job(), new Job());

        when(jobRepo.findAll()).thenReturn(jobs);

        List<Job> result = jobService.getAllJobs();

        assertEquals(2, result.size());
        verify(jobRepo).findAll();
    }

    // Test 3: Get job by ID
    @Test
    void testGetJobById() {
        Job job = new Job();

        when(jobRepo.findById(1L))
                .thenReturn(Optional.of(job));

        Job result = jobService.getJobById(1L);

        assertNotNull(result);
        assertSame(job, result);
        verify(jobRepo).findById(1L);
    }

    // Test 4: Get job with invalid ID
    @Test
    void testGetJobByInvalidId() {
        when(jobRepo.findById(100L))
                .thenReturn(Optional.empty());

        Job result = jobService.getJobById(100L);

        assertNull(result);
        verify(jobRepo).findById(100L);
    }

    // Test 5: Update an existing job
    @Test
    void testUpdateJob() {
        Job existingJob = mock(Job.class);
        Job updatedJob = mock(Job.class);

        when(jobRepo.findById(1L))
                .thenReturn(Optional.of(existingJob));

        when(jobRepo.save(existingJob))
                .thenReturn(existingJob);

        Job result = jobService.updateJob(1L, updatedJob);

        assertNotNull(result);
        assertSame(existingJob, result);
        verify(jobRepo).save(existingJob);
    }

    // Test 6: Update a job with invalid ID
    @Test
    void testUpdateInvalidJob() {
        Job updatedJob = new Job();

        when(jobRepo.findById(100L))
                .thenReturn(Optional.empty());

        Job result = jobService.updateJob(100L, updatedJob);

        assertNull(result);
        verify(jobRepo, never()).save(any(Job.class));
    }

    // Test 7: Delete a job
    @Test
    void testDeleteJob() {
        jobService.deleteJob(1L);

        verify(jobRepo).deleteById(1L);
    }
}
