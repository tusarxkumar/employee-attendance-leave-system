package com.attendance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // EMPLOYEE APIs
                        .requestMatchers(
                                "/api/attendance/**",
                                "/api/leaves/apply/**",
                                "/api/leaves/employee/**"
                        ).hasAnyRole("EMPLOYEE", "ADMIN")

                        // ADMIN APIs
                        .requestMatchers(
                                "/api/leaves/pending",
                                "/api/leaves/approve/**",
                                "/api/leaves/reject/**"
                        ).hasRole("ADMIN")

                        // Any other request
                        .anyRequest().authenticated()
                )
                .httpBasic(httpBasic -> {});
        // simple auth (username/password)

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        return new InMemoryUserDetailsManager(
                User.withUsername("employee")
                        .password("{noop}emp123")
                        .roles("EMPLOYEE")
                        .build(),

                User.withUsername("admin")
                        .password("{noop}admin123")
                        .roles("ADMIN")
                        .build()
        );
    }

}
