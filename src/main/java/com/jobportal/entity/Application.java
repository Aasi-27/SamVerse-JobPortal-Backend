package com.jobportal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "job_id", nullable = false)
	private Job job;

	@Enumerated(EnumType.STRING)
	private Status status;

	private LocalDateTime appliedAt;
	private String applicantPhone;
	private String applicantExperience;
	private String applicantSkills;
	private String coverLetter;

	@PrePersist
	public void prePersist() {
		this.appliedAt = LocalDateTime.now();
		this.status = Status.PENDING;
	}

	public enum Status {
		PENDING, REVIEWED, ACCEPTED, REJECTED
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Job getJob() {
		return job;
	}

	public void setJob(Job job) {
		this.job = job;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public LocalDateTime getAppliedAt() {
		return appliedAt;
	}

	public void setAppliedAt(LocalDateTime appliedAt) {
		this.appliedAt = appliedAt;
	}

	public String getApplicantPhone() {
		return applicantPhone;
	}

	public void setApplicantPhone(String applicantPhone) {
		this.applicantPhone = applicantPhone;
	}

	public String getApplicantExperience() {
		return applicantExperience;
	}

	public void setApplicantExperience(String applicantExperience) {
		this.applicantExperience = applicantExperience;
	}

	public String getApplicantSkills() {
		return applicantSkills;
	}

	public void setApplicantSkills(String applicantSkills) {
		this.applicantSkills = applicantSkills;
	}

	public String getCoverLetter() {
		return coverLetter;
	}

	public void setCoverLetter(String coverLetter) {
		this.coverLetter = coverLetter;
	}
}
