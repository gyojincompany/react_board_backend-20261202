package com.gyojincompany.home.service;

import org.springframework.stereotype.Service;

import com.gyojincompany.home.repository.BoardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	
	private final BoardRepository boardRepository;

}
