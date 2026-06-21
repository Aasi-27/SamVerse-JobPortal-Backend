package com.jobportal.service;

import com.jobportal.entity.User;
import com.jobportal.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User getProfile() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		user.setPassword(null);
		return user;
	}

	public User updateProfile(User updated) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		if (updated.getName() != null && !updated.getName().trim().isEmpty())
			user.setName(updated.getName().trim());

		if (updated.getPhone() != null && !updated.getPhone().trim().isEmpty())
			user.setPhone(updated.getPhone().trim());

		if (updated.getLocation() != null && !updated.getLocation().trim().isEmpty())
			user.setLocation(updated.getLocation().trim());

		if (updated.getSkills() != null)
			user.setSkills(updated.getSkills().trim());

		if (updated.getExperience() != null && !updated.getExperience().trim().isEmpty())
			user.setExperience(updated.getExperience().trim());

		if (updated.getLinkedin() != null)
			user.setLinkedin(updated.getLinkedin().trim());

		if (updated.getGithub() != null)
			user.setGithub(updated.getGithub().trim());

		User saved = userRepository.save(user);
		saved.setPassword(null);
		return saved;
	}
}