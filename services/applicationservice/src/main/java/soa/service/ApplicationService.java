package soa.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import soa.client.JobClient;
import soa.client.ProfileClient;
import soa.model.Application;
import soa.repo.ApplicationRepo;

@Service
public class ApplicationService {

    private final ApplicationRepo applicationRepo;
    private final JobClient jobClient;
    private final ProfileClient profileClient;

    public ApplicationService(ApplicationRepo applicationRepo,
                              JobClient jobClient,
                              ProfileClient profileClient) {
        this.applicationRepo = applicationRepo;
        this.jobClient = jobClient;
        this.profileClient = profileClient;
    }

    public Application applyForJob(Application application) {

        jobClient.getJobById(application.getJobId());
        profileClient.getProfileById(application.getCandidateId());

        application.setStatus("APPLIED");
        application.setAppliedDate(LocalDateTime.now());

        return applicationRepo.save(application);
    }

    public List<Application> getAllApplications() {
        return applicationRepo.findAll();
    }

    public Application getApplicationById(Long id) {
        return applicationRepo.findById(id).orElse(null);
    }

    public Application updateStatus(Long id, String status) {

        Application application =
                applicationRepo.findById(id).orElse(null);

        if (application != null) {
            application.setStatus(status);
            return applicationRepo.save(application);
        }

        return null;
    }

    public void deleteApplication(Long id) {
        applicationRepo.deleteById(id);
    }
}