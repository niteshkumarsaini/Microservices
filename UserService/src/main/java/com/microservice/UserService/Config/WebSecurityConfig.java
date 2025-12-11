package com.microservice.UserService.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable()) // Disable CSRF for REST APIs
				.authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.GET, "/users")

						.permitAll() // <-- PUBLIC
						.anyRequest().authenticated() // everything else requires token
				).oauth2ResourceServer(oauth2 -> oauth2.jwt()); // Okta JWT validation

		return http.build();
	}
}
