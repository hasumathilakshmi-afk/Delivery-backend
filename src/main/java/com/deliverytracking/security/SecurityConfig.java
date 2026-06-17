package com.deliverytracking.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpMethod;
@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                                .requestMatchers("/auth/**")
                                .permitAll()

                                .requestMatchers(HttpMethod.GET,
                                        "/drivers/**")
                                .hasAnyRole("ADMIN", "MANAGER")

                                .requestMatchers(HttpMethod.POST,
                                        "/drivers/**")
                                .hasRole("ADMIN")

                                .requestMatchers(HttpMethod.PUT,
                                        "/drivers/**")
                                .hasRole("ADMIN")

                                .requestMatchers(HttpMethod.DELETE,
                                        "/drivers/**")
                                .hasRole("ADMIN")

                                .anyRequest()
                                .authenticated()
                        )
                
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}