package com.jobportal.service;

import com.jobportal.entity.Job;
import com.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {
	private final JobRepository jobRepository;

	public JobService(JobRepository jobRepository) {
		this.jobRepository = jobRepository;
	}

	public List<Job> getAllJobs() {
		return jobRepository.findAll();
	}

	public Job getJobById(Long id) {
		return jobRepository.findById(id).orElseThrow(() -> new RuntimeException("Job not found"));
	}

	public Job createJob(Job job) {
		return jobRepository.save(job);
	}

	public Job updateJob(Long id, Job updated) {
		Job existing = getJobById(id);
		existing.setTitle(updated.getTitle());
		existing.setCompany(updated.getCompany());
		existing.setLocation(updated.getLocation());
		existing.setDescription(updated.getDescription());
		existing.setSalary(updated.getSalary());
		existing.setJobType(updated.getJobType());
		existing.setCategory(updated.getCategory());
		existing.setExperience(updated.getExperience());
		return jobRepository.save(existing);
	}

	public void deleteJob(Long id) {
		jobRepository.deleteById(id);
	}

	public List<Job> searchByTitle(String title) {
		return jobRepository.findByTitleContainingIgnoreCase(title);
	}
}
