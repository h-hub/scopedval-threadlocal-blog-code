package com.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Qualifier;

import com.service.SettingsService;

import com.model.User;
import com.repo.UserRepository;
import com.util.JwtUtils;

@RestController
@RequestMapping("/auth")
public class AuthController {

  @Autowired
  private AuthenticationManager authManager;
  @Autowired
  private UserRepository userRepository;
  @Autowired
  private PasswordEncoder encoder;
  @Autowired
  private JwtUtils jwtUtils;
  @Autowired
  private SettingsService settingsService;

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody User user) {
    user.setPassword(encoder.encode(user.getPassword()));
    userRepository.save(user);
    return ResponseEntity.ok("User registered successfully");
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody User loginReq) {
    Authentication auth = authManager.authenticate(
        new UsernamePasswordAuthenticationToken(loginReq.getUsername(), loginReq.getPassword()));

    String token = jwtUtils.generateToken(auth.getName());
    return ResponseEntity.ok(Map.of("accessToken", token));
  }

  @PostMapping("/settings")
  // @PreAuthorize("hasRole('ROLE_USER')")
  public ResponseEntity<?> updateSettings(@RequestBody Map<String, Object> settings) {
    String result = settingsService.updateSettings(settings);
    return ResponseEntity.ok(Map.of("message", result));
  }
}
