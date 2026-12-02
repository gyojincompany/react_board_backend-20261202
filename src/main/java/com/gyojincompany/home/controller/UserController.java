package com.gyojincompany.home.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.home.entity.SiteUser;
import com.gyojincompany.home.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	//회원가입 요청
	@PostMapping("/signup")
	public SiteUser userCreate(@RequestBody SiteUser user) {
		
		//비밀번호 암호화한 후 저장해야 함
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userRepository.save(user);
	}
	
	//현재 로그인 중인 username을 JSON타입으로 반환하는 요청
	@GetMapping("/me")
	public ResponseEntity<?> me(Authentication auth) {
		return ResponseEntity.ok(Map.of("username", auth.getName()));
		//{ username : tiger }
	}
	
	
}
