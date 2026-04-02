package com.vcube.VcubeNaukriPortal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.VcubeNaukriPortal.model.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
	Page<Job> findByLocationContaining(String location, Pageable pageable);
}
