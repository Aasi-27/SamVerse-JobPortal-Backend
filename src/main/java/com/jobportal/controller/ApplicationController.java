package com.jobportal.controller;

import com.jobportal.dto.ApplyRequest;
import com.jobportal.entity.Application;
import com.jobportal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
	private final ApplicationService applicationService;

	public ApplicationController(ApplicationService applicationService) {
		this.applicationService = applicationService;
	}

	@PostMapping("/apply/{jobId}")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<Application> applyForJob(@PathVariable Long jobId, @RequestBody ApplyRequest request) {
		return ResponseEntity.ok(applicationService.applyForJob(jobId, request));
	}

	@GetMapping("/my")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<List<Application>> getMyApplications() {
		return ResponseEntity.ok(applicationService.getMyApplications());
	}

	@GetMapping("/job/{jobId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Application>> getApplicationsForJob(@PathVariable Long jobId) {
		return ResponseEntity.ok(applicationService.getApplicationsForJob(jobId));
	}

	@PutMapping("/{applicationId}/status")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Application> updateStatus(@PathVariable Long applicationId, @RequestParam String status) {
		return ResponseEntity.ok(applicationService.updateStatus(applicationId, status));

	}
}
