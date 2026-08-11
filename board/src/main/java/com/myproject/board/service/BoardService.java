package com.myproject.board.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.myproject.board.dto.BoardDTO;
import com.myproject.board.repository.BoardRepository;

import lombok.RequiredArgsConstructor;

@Service //서비스 클래스 빈 등록
@RequiredArgsConstructor // 초기화되지 않은 final 필드를 자동으로 생성자 주입해줌

// 사실 현재까지는 Service계층에서 하는 일이 없다. 기능이 복잡해지면 비즈니스 로직이 들어가면서 Service 계층에서
// 할 일이 생긴다. 비록 기능은 없지만 MVC구조를 지키기 위해서 Service 를 거쳐서 가도록 한다

// 마찬가지로 아직은 별다른 기능이 없다. 컨트롤러의 요청을 레포지토리로 연결해 주는 작업만 수행한다.

public class BoardService {
    private final BoardRepository boardRepository;

    public void save(BoardDTO boardDTO){
        boardRepository.save(boardDTO);  // BoardService -> BoardRepository
    }
    
    public List<BoardDTO> findAll() {
    	return boardRepository.findAll();
    }
    
	public void updateHits(Long id) {
    	boardRepository.updateHits(id);
	}
	
	public BoardDTO findById(Long id) {
		return boardRepository.findById(id);
	}
}
