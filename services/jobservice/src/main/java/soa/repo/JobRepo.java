package soa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import soa.model.Job;

public interface JobRepo extends JpaRepository<Job, Long> {

}