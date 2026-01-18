package com.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class SettingsService {
    public String updateSettings(Map<String, Object> settings) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = (auth != null) ? auth.getName() : null;
        // Here you would update settings for the user, e.g., in the database
        // For now, just return a message
        return "Settings updated for user: " + username;
    }
}
