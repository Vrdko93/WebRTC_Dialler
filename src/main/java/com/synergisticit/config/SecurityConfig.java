package com.synergisticit.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.synergisticit.user.UserEntity;
import com.synergisticit.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
	
	private final JwtFilter jwtFilter;

    @Bean
    PasswordEncoder passwordEncoder() {
    	
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers(
                            "/api/auth/**",
                            "/html/**",
                            "/js/**",
                            "/css/**",
                            "/sounds/**",
                            "/ws/**")
                    .permitAll()
                    .anyRequest()
                    .authenticated());

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    CommandLineRunner initUsers(UserRepository repository, PasswordEncoder encoder) {

        return args -> {

            if (repository.findByUsername("agent1").isEmpty()) {

                UserEntity user = new UserEntity();

                user.setUsername("agent1");
                user.setPassword(encoder.encode("password"));

                user.setTenantId("tenant-a");

                repository.save(user);
            }
        };
    }
}
