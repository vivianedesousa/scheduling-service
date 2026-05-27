package com.hospital.scheduling.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    // responsavel por criptografa senha e validar senha
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    // ROLE HIERARCHY
    @Bean
    public RoleHierarchy roleHierarchy() {

        return RoleHierarchyImpl.fromHierarchy("""
                ROLE_ADMIN > ROLE_DOCTOR
                ROLE_DOCTOR > ROLE_NURSE
                ROLE_NURSE > ROLE_PATIENT

                """);
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder
    ) {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("4567"))
                .roles("ADMIN")
                .build();

        UserDetails doctor = User.builder()
                .username("doctor")
                .password(passwordEncoder.encode("123"))
                .roles("DOCTOR")
                .build();

        UserDetails nurse = User.builder()
                .username("nurse")
                .password(passwordEncoder.encode("123"))
                .roles("NURSE")
                .build();

        UserDetails patient = User.builder()
                .username("patient")
                .password(passwordEncoder.encode("123"))
                .roles("PATIENT")
                .build();

        return new InMemoryUserDetailsManager(
                doctor,
                nurse,
                patient,
                admin
        );
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        )
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/v1/api/appointments/register"
                        )
                        .hasRole("NURSE")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/v1/api/appointments/history"
                        )
                        .hasAnyRole(
                                "DOCTOR",
                                "NURSE"
                        )

                        .requestMatchers(
                                HttpMethod.GET,
                                "/v1/api/appointments/history/*"
                        )
                        .hasAnyRole(
                                "DOCTOR",
                                "NURSE",
                                "PATIENT"
                        )

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/v1/api/appointments/*/update"
                        )
                        .hasRole("DOCTOR")

                        // CANCEL APPOINTMENT
                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/v1/api/appointments/*/cancel"
                        )
                        .hasRole("DOCTOR")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/v1/api/appointments/*/complete"
                        )
                        .hasRole("DOCTOR")

                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}