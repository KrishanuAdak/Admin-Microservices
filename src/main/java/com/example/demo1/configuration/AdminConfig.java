package com.example.demo1.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo1.filter.JwtFilter;
import com.example.demo1.userdetails.UserDetailsImpl;
 

@Configuration
//@EnableWebSecurity 
public class AdminConfig {
	
//	@Autowired
//	private JwtFilter jwtFilter;
//	
//	@Autowired 
//	private UserDetailsImpl userDetails;
//	
//	@Bean
//	public SecurityFilterChain secureHttpRequests(HttpSecurity http) throws Exception {
//		http.csrf().disable()
//		.authorizeHttpRequests(auth->auth.requestMatchers("/admin/login","/admin/register","/actuator/info","/actuator/health").permitAll()
//				.anyRequest().authenticated())
//		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//		.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
//		return http.build();
//	}
	
	
//	@Bean
//	public PasswordEncoder passwordEncoder() {
//		return new BCryptPasswordEncoder();
//		
//	}
//	
//	@Bean
//	public AuthenticationProvider authProvider() {
//		DaoAuthenticationProvider auth=new DaoAuthenticationProvider();
//		auth.setUserDetailsService(userDetails);
//		auth.setPasswordEncoder(passwordEncoder());
//		return auth;
//		
//	}
//	
//	@Bean
//	public AuthenticationManager configurationManager(AuthenticationConfiguration configuration) throws Exception {
//		return configuration.getAuthenticationManager();
//	}

}
