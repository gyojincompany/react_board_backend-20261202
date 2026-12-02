package com.gyojincompany.home.service;

import org.springframework.stereotype.Service;

import com.gyojincompany.home.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;

}
