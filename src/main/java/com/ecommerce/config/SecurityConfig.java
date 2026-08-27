package com.ecommerce.config;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ecommerce.security.JwtAuthenticationFilter;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	public SecurityConfig(
			JwtAuthenticationFilter jwtAuthenticationFilter) {

		this.jwtAuthenticationFilter =
				jwtAuthenticationFilter;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(
			HttpSecurity http) throws Exception {

		http
		.cors(cors -> {})
	    .csrf(csrf -> csrf.disable())

			.sessionManagement(session ->
				session.sessionCreationPolicy(
						SessionCreationPolicy.STATELESS))

			.authorizeHttpRequests(auth -> auth

				.requestMatchers(
						"/api/auth/**",
						"/swagger-ui/**",
						"/swagger-ui.html",
						"/v3/api-docs/**")
				.permitAll()

				.requestMatchers("/api/order/**")
				.authenticated()

				.requestMatchers("/api/cart/**")
				.authenticated()

				.requestMatchers("/api/cart-item/**")
				.authenticated()

				.anyRequest()
				.permitAll()
			)

			.addFilterBefore(
					jwtAuthenticationFilter,
					UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration configuration = new CorsConfiguration();

	    configuration.setAllowedOrigins(
	            List.of("http://localhost:5173")
	    );

	    configuration.setAllowedMethods(
	            List.of(
	                    "GET",
	                    "POST",
	                    "PUT",
	                    "PATCH",
	                    "DELETE",
	                    "OPTIONS"
	            )
	    );

	    configuration.setAllowedHeaders(
	            List.of("*")
	    );

	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration(
	            "/**",
	            configuration
	    );

	    return source;
	}
}