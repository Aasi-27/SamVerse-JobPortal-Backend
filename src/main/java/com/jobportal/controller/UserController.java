package com.jobportal.controller;
import com.jobportal.entity.User;
import com.jobportal.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) { 
    	this.userService = userService;
    	}

    @GetMapping("/profile")
    public ResponseEntity<User> getProfile() { 
    	return ResponseEntity.ok(userService.getProfile());
    	}

    @PutMapping("/profile")
    public ResponseEntity<User> updateProfile(@RequestBody User user) {
    	return ResponseEntity.ok(userService.updateProfile(user));
    	}
}
