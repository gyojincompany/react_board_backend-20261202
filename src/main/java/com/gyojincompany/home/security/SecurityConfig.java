package com.gyojincompany.home.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity //백엔드로 들어오는 모든 요청 url이 스프링 시큐리티의 제어를 받게 해주는 annotation
public class SecurityConfig {
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf -> csrf.disable())
			.cors(Customizer.withDefaults())
			.authorizeHttpRequests(auth -> auth
					.requestMatchers( //아래 등록되어 있는 요청은 로그인하지 않은 사용자도 접근 가능
						"/api/auth/signup",
						"/api/auth/login",
						"/api/board",
						"/api/board/**",
						"/swagger-ui/**",
						"/v3/api/api-docs/**",
						"/v3/api-docs/**"
					).permitAll()
					.anyRequest().authenticated() 
					//위에 등록되어 있는 요청을 제외한 요청은 전부 로그인 인증받은 사용자만 접근 가능하게 설정 
			)
			.formLogin(login -> login
				.loginProcessingUrl("/api/auth/login") //로그인 요청 등록
				.usernameParameter("username")
				.passwordParameter("password")
				.successHandler((req, res, auth) -> res.setStatus(HttpServletResponse.SC_OK))
				//req->클라이언트가 보낸 요청 정보
				//res->클라이언트에게 보낼 응답 정보
				//auth->인증에 성공한 사용자 정보		
				//로그인 성공 시 -> 200코드를 클라이언트에게 보냄
				//리액트에서 로그인 시도를 했을때 res 값->200이면 로그인 성공
				.failureHandler((req, res, auth)-> res.setStatus(HttpServletResponse.SC_UNAUTHORIZED))
				//리액트에 로그인실패 코드 -> 401을 보냄
			)
			.logout(logout -> logout
				.logoutUrl("/api/auth/logout")
				.logoutSuccessHandler((req, res, auth) -> res.setStatus(HttpServletResponse.SC_OK))			
			);
		
		return http.build();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration configuration =
	            new CorsConfiguration();

	    configuration.setAllowedOrigins(
	            List.of("http://localhost:3000")
	    );

	    configuration.setAllowedMethods(
	            List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
	    );

	    configuration.setAllowedHeaders(
	            List.of("*")
	    );

	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration("/**", configuration);

	    return source;
	}

}
