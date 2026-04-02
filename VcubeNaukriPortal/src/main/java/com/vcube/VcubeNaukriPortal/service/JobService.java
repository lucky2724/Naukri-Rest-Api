package com.vcube.VcubeNaukriPortal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.vcube.VcubeNaukriPortal.exception.DuplicateApplicationException;
import com.vcube.VcubeNaukriPortal.model.Application;
import com.vcube.VcubeNaukriPortal.model.Job;
import com.vcube.VcubeNaukriPortal.model.User;
import com.vcube.VcubeNaukriPortal.repository.ApplicationRepository;
import com.vcube.VcubeNaukriPortal.repository.JobRepository;
import com.vcube.VcubeNaukriPortal.repository.UserRepository;

@Service
public class JobService {

	@Autowired
	JobRepository jobRepo;

	@Autowired
	UserRepository userRepo;

	@Autowired
	ApplicationRepository applRepo;

	public Job postJob(Job job) {
		return jobRepo.save(job);
	}

	public User createUser(User user) {
		return userRepo.save(user);
	}

	public Application applyJob(Long userId, Long jobId) throws DuplicateApplicationException {
		if (applRepo.existsByUserIdAndJobId(userId, jobId)) {
			throw new DuplicateApplicationException("Already applied for this job !!");
		}

		User user = userRepo.findById(userId).orElseThrow();
		Job job = jobRepo.findById(jobId).orElseThrow();

		Application app = new Application();
		app.setUser(user);
		app.setJob(job);

		return applRepo.save(app);
	}

	public Page<Job> getJobs(String location, int page, int size) {
		return jobRepo.findByLocationContaining(location, PageRequest.of(page, size));
	}

}
