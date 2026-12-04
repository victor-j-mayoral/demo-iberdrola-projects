package com.iberdrola.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;


@Configuration
@EnableWebMvc
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	
        return http.authorizeHttpRequests(auth -> auth
        		
        									.requestMatchers(HttpMethod.GET, "/api/users").permitAll()
        		
					                        .requestMatchers("/api/users/**").authenticated()
					                        .anyRequest().permitAll()
				                		)
	                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()))
	                .build();
    }
    
}
