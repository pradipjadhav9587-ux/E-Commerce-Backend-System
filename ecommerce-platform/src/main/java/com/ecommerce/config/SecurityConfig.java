package com.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    //Password encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //Security config
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            //Disable CSRF
            .csrf(csrf -> csrf.disable())

            //Stateless session
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            //Authorization rules (FIXED)
            .authorizeHttpRequests(auth -> auth

                //Public APIs
                .requestMatchers("/api/auth/**").permitAll()

                //IMPORTANT: Allow Stripe redirect
                .requestMatchers("/api/payment/success").permitAll()

                //Protected APIs
                .requestMatchers("/api/products/**").hasAuthority("USER")
                .requestMatchers("/api/cart/**").hasAuthority("USER")
                .requestMatchers("/api/payment/**").hasAuthority("USER")

                //Everything else
                .anyRequest().authenticated()
            )

            //JWT Filter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}