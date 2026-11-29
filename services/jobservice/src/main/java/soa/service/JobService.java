package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.model.Job;
import soa.repo.JobRepo;

@Service
public class JobService {

    private final JobRepo jobRepo;

    public JobService(JobRepo jobRepo) {
        this.jobRepo = jobRepo;
    }

    public Job addJob(Job job) {
        return jobRepo.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    public Job getJobById(Long id) {
        return jobRepo.findById(id).orElse(null);
    }

    public Job updateJob(Long id, Job job) {

        Job existingJob = jobRepo.findById(id).orElse(null);

        if (existingJob != null) {

            existingJob.setTitle(job.getTitle());
            existingJob.setDescription(job.getDescription());
            existingJob.setCompany(job.getCompany());
            existingJob.setLocation(job.getLocation());
            existingJob.setSalary(job.getSalary());
            existingJob.setSkills(job.getSkills());
            existingJob.setRecruiterId(job.getRecruiterId());

            return jobRepo.save(existingJob);
        }

        return null;
    }

    public void deleteJob(Long id) {
        jobRepo.deleteById(id);
    }
}