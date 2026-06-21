package com.jobportal.service;

import com.jobportal.dto.ApplyRequest;
import com.jobportal.entity.*;
import com.jobportal.repository.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ApplicationService {
	private final ApplicationRepository applicationRepository;
	private final UserRepository userRepository;
	private final JobRepository jobRepository;

	public ApplicationService(ApplicationRepository applicationRepository, UserRepository userRepository,
			JobRepository jobRepository) {
		this.applicationRepository = applicationRepository;
		this.userRepository = userRepository;
		this.jobRepository = jobRepository;
	}

	public Application applyForJob(Long jobId, ApplyRequest request) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		if (applicationRepository.existsByUserIdAndJobId(user.getId(), jobId))
			throw new RuntimeException("Already applied!");
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found"));
		Application app = new Application();
		app.setUser(user);
		app.setJob(job);
		app.setApplicantPhone(request.getPhone());
		app.setApplicantExperience(request.getExperience());
		app.setApplicantSkills(request.getSkills());
		app.setCoverLetter(request.getCoverLetter());
		return applicationRepository.save(app);
	}

	public List<Application> getMyApplications() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		return applicationRepository.findByUserId(user.getId());
	}

	public List<Application> getApplicationsForJob(Long jobId) {
		return applicationRepository.findByJobId(jobId);
	}

	public Application updateStatus(Long applicationId, String status) {
		Application app = applicationRepository.findById(applicationId)
				.orElseThrow(() -> new RuntimeException("Application not found"));
		app.setStatus(Application.Status.valueOf(status.toUpperCase()));
		return applicationRepository.save(app);
	}
}
