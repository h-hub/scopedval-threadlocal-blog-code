package com.controller;

import com.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AuthControllerIntegrationTest {
    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testSettingsEndpointWithToken() {
        // Register user
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("testpass");
        restTemplate.postForEntity("/auth/register", user, String.class);

        // Login to get token
        ResponseEntity<Map> loginResp = restTemplate.postForEntity("/auth/login", user, Map.class);
        assertThat(loginResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        String token = (String) loginResp.getBody().get("accessToken");
        assertThat(token).isNotBlank();

        // Call /settings with token
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(Map.of("theme", "dark"), headers);
        ResponseEntity<Map> resp = restTemplate.postForEntity("/auth/settings", entity, Map.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody().get("message").toString()).contains("testuser");
    }
}
