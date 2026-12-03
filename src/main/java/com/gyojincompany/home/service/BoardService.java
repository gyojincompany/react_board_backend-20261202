package com.gyojincompany.home.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.gyojincompany.home.entity.Board;
import com.gyojincompany.home.entity.SiteUser;
import com.gyojincompany.home.repository.BoardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	
	private final BoardRepository boardRepository;
	
	//전체 게시글 조회
	public List<Board> getBoardList() {
		return boardRepository.findAll();
	}
	
	//특정 id의 게시글 조회
	public Board getBoard(Long id) {
		return boardRepository.findById(id).orElse(null);
	}
	
	//특정 id의 게시글 삭제
	public void boardDelete(Long id) {
		boardRepository.deleteById(id);
	}
	
	//글쓰기
	public Board boardCreate(Board board, SiteUser user) {
		board.setAuthor(user);
		return boardRepository.save(board);
	}
	
	//글수정
	public Board boardUpdate(Long id, Board board, String username) {
		//수정할 게시글 조회
		Board oldBoard = boardRepository.findById(id).orElseThrow(
				()->new RuntimeException("게시글을 찾을 수 없습니다.") 
				);
		
		//게시글 작성자 확인
		if(!board.getAuthor().getUsername().equals(username)) {
			throw new RuntimeException("수정 권한이 없습니다.");
		}
		
		//게시글 제목과 내용 수정
		oldBoard.setTitle(board.getTitle());
		oldBoard.setContent(board.getContent());
		
		return boardRepository.save(oldBoard);
	}

}
