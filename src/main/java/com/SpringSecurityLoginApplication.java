package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableMethodSecurity
@SpringBootApplication
public class SpringSecurityLoginApplication {

  public static void main(String[] args) {
    SpringApplication.run(SpringSecurityLoginApplication.class, args);
  }

}
