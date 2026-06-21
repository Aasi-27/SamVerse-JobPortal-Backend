package com.jobportal.service;

import com.jobportal.dto.*;
import com.jobportal.entity.User;
import com.jobportal.repository.UserRepository;
import com.jobportal.security.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	private final AuthenticationManager authenticationManager;
	private final CustomUserDetailsService userDetailsService;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil,
			AuthenticationManager authenticationManager, CustomUserDetailsService userDetailsService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
		this.authenticationManager = authenticationManager;
		this.userDetailsService = userDetailsService;
	}

	public AuthResponse register(AuthRequest request) {
		if (userRepository.existsByEmail(request.getEmail()))
			throw new RuntimeException("Email already registered!");
		User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(User.Role.USER);
		userRepository.save(user);
		UserDetails ud = userDetailsService.loadUserByUsername(user.getEmail());
		return new AuthResponse(jwtUtil.generateToken(ud), user.getEmail(), user.getName(), user.getRole().name());
	}

	public AuthResponse login(LoginRequest request) {
		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
		UserDetails ud = userDetailsService.loadUserByUsername(request.getEmail());
		User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
		return new AuthResponse(jwtUtil.generateToken(ud), user.getEmail(), user.getName(), user.getRole().name());
	}
}
