package com.company.incident.shared.config;

import com.company.incident.identity.application.service.CustomUserDetailsService;
import com.company.incident.identity.infrastructure.security.JwtAuthenticationFilter;
import jakarta.servlet.Filter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Autowired
    JwtAuthenticationFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
    // Registers AuthenticationManager as a Spring Bean.
// Spring Security uses it to handle authentication requests.
// It delegates authentication to the configured AuthenticationProvider
// (DaoAuthenticationProvider in our application).
    //Registers AuthenticationManager as a Spring Bean. Whenever the application calls authenticationManager.authenticate(...),
    // Spring uses this bean to process the authentication request.
    // Registers AuthenticationManager as a Spring Bean.
// It is injected wherever AuthenticationManager is needed.
// When authenticate() is called, this bean handles the authentication request
// by delegating to the configured AuthenticationProvider(s).

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        ;
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/v1/auth/**",
                                "/swagger-ui/**",
                                "/actuator/**",
                                "/v3/api-docs/**",
                                "/error"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        //"For every incoming HTTP request, run JwtAuthenticationFilter before the username/password filter."

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
//    Registers DaoAuthenticationProvider as a Spring Bean.
//    Spring Security automatically uses this provider through the AuthenticationManager whenever authentication is required.
//    The provider loads the user using CustomUserDetailsService and verifies the password using PasswordEncoder
}
//
//AuthenticationManager
//        │
//                │  "Please authenticate this user."
//                ▼
//AuthenticationProvider
//        │
//                │  "I'll verify the credentials."
//                ▼
//CustomUserDetailsService
//        │
//                ▼
//Database