package com.gyojincompany.home.service;

import org.springframework.stereotype.Service;

import com.gyojincompany.home.entity.SiteUser;
import com.gyojincompany.home.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	
	//아이디로 유저 정보 가져오기
	public SiteUser getUser(Long id) {
		return userRepository.findById(id).orElse(null);
	}
	
	//유저 회원 가입하기
	public SiteUser userCreate(SiteUser user) {
		return userRepository.save(user);
	}
	
	//username으로 회원 정보 가져오기
	

}
