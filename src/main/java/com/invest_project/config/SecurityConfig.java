package com.invest_project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disable CSRF for APIs
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/user/**",
                                "/signup",
                                "/login",
                                "/user/generateOtp",
                                "/user/validateOtp",
                                "/generateToken",
                                "/user/addAccount/",
                                "/addNominee/"
                        ).permitAll()
                        .anyRequest().authenticated() // protect all other endpoints
                )
                .formLogin(form -> form.disable()) // disable default login page
                .httpBasic(httpBasic -> httpBasic.disable()); // disable basic auth

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
