package com.vcube.VcubeNaukriPortal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.VcubeNaukriPortal.exception.DuplicateApplicationException;
import com.vcube.VcubeNaukriPortal.model.Application;
import com.vcube.VcubeNaukriPortal.model.Job;
import com.vcube.VcubeNaukriPortal.model.User;
import com.vcube.VcubeNaukriPortal.service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {

	@Autowired
	JobService jobService;

	@PostMapping("/insertJob")
	Job postJobInfo(@RequestBody Job job) {
		return jobService.postJob(job);
	}

	@PostMapping("/insertUser")
	User createUserInfo(@RequestBody User user) {
		return jobService.createUser(user);
	}

	@PostMapping("/apply")
	Application apply(@RequestParam Long userId, @RequestParam Long jobId) throws DuplicateApplicationException {
		return jobService.applyJob(userId, jobId);
	}

	@GetMapping
	public Page<Job> getJobs(@RequestParam(defaultValue = "") String location,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
		return jobService.getJobs(location, page, size);
	}

}
