package soa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import soa.model.Profile;

public interface ProfileRepo extends JpaRepository<Profile, Long> {

}