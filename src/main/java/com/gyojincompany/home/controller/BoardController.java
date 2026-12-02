package com.gyojincompany.home.controller;

import com.gyojincompany.home.repository.UserRepository;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.home.entity.Board;
import com.gyojincompany.home.entity.SiteUser;
import com.gyojincompany.home.service.BoardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/board")
@RequiredArgsConstructor
public class BoardController {
	
	private final UserRepository userRepository;
	private final BoardService boardService;
	
	
	//전체 게시글 조회 요청
	@GetMapping // /api/board 요청 시 -> 모든 게시글 조회
	public List<Board> boardList() {
		return boardService.getBoardList();
	}
	
	//글 아이디로 조회 요청
	@GetMapping("/{id}")
	public Board getBoard(@PathVariable("id") Long id) {
		return boardService.getBoard(id);
	}
	
	//글 삭제 요청
	@DeleteMapping("/{id}")
	public String deleteBoard(@PathVariable("id") Long id) {
		boardService.boardDelete(id);
		return "글 삭제 성공";
	}
	
	//글 쓰기 요청
	@PostMapping
	public Board boardCreate(@RequestBody Board board, Authentication auth) {
		//현재 로그인 중인 유저의 username -> auth.getName()
		SiteUser user = userRepository.findByUsername(auth.getName());
		return boardService.boardCreate(board, user);
	}
	

}
