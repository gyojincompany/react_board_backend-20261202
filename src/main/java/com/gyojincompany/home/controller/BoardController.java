package com.gyojincompany.home.controller;

import com.gyojincompany.home.repository.UserRepository;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.home.entity.Board;
import com.gyojincompany.home.entity.SiteUser;
import com.gyojincompany.home.service.BoardService;
import com.gyojincompany.home.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/board")
@RequiredArgsConstructor
@Tag(name="게시판 관리 API", description = "게시판 관리 API 컨트롤러 정리")
public class BoardController {
	
	private final UserService userService;
	private final BoardService boardService;
	
	
	//전체 게시글 조회 요청
	@GetMapping // /api/board 요청 시 -> 모든 게시글 조회
	@Operation(
		summary = "게시판 모든 목록 조회",
		description = "게시판의 모든 글을 조회하는 api입니다."
	)	
	public List<Board> boardList() {
		return boardService.getBoardList();
	}
	
	//글 아이디로 조회 요청
	@GetMapping("/{id}")
	@Operation(
			summary = "게시판의 id로 특정 글 조회",
			description = "게시판의 번호로 해당 글을 조회하는 api입니다."
		)	
	public Board getBoard(@PathVariable("id") Long id) {
		return boardService.getBoard(id);
	}
	
	//글 삭제 요청	
	@Operation(
			summary = "게시판 글 삭제",
			description = "게시판 글의 번호로 글을 삭제하는 api입니다."
		)	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBoard(@PathVariable("id") Long id) {

	    boardService.boardDelete(id);

	    return ResponseEntity.noContent().build();
	}
	
	//글 쓰기 요청
	@PostMapping
	@Operation(
			summary = "게시판 글 등록 api",
			description = "게시판의 글을 저장하는 api입니다."
		)	
	public Board boardCreate(@RequestBody Board board, Authentication auth) {
		//현재 로그인 중인 유저의 username -> auth.getName()
		SiteUser user = userService.getUserInfo(auth.getName());
		System.out.println(user.getUsername());
		return boardService.boardCreate(board, user);
	}
	
	//글 수정 요청
	@PutMapping("/{id}")
	public ResponseEntity<?> updateBoard(@PathVariable("id") Long id, 
			@RequestBody Board board,
			Authentication auth) {			
		
		Board updateBoard = boardService.boardUpdate(id, board);
		
		return ResponseEntity.ok(updateBoard);
	}
	

}
