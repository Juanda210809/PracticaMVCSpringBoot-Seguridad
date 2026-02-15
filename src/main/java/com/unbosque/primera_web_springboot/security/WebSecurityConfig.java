package com.unbosque.primera_web_springboot.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig {
	
	@Bean
	public InMemoryUserDetailsManager userDetailsManager() {
		UserDetails user = User.builder()
				.username("user")
				.password("{bcrypt}$2a$10$wvpETV1vhW9nASIIrGM2EOyZ6.HuZwR4djXdh.yNXGVyYpPGgcxkq")
				.roles("USER")
				.build();
		UserDetails userAdmin = User.builder()
				.username("admin")
				.password("{bcrypt}$2a$10$wvpETV1vhW9nASIIrGM2EOyZ6.HuZwR4djXdh.yNXGVyYpPGgcxkq")
				.roles("ADMIN")
				.build();

		return new InMemoryUserDetailsManager(user,userAdmin) ;
	}
	@Bean
	protected SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity.authorizeHttpRequests(
				auth -> auth
				.requestMatchers("/personas").permitAll()
				.requestMatchers("/personas/nueva").hasAnyRole("ADMIN")
				.requestMatchers("/personas/editar/*","/personas/eliminar/*").hasAnyRole("ADMIN")
				.anyRequest().authenticated())
		.formLogin(Customizer.withDefaults())
		.exceptionHandling(e ->e.accessDeniedPage("/403"));
		return httpSecurity.build();
		        
	}
}
