package com.myproject.board.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import com.myproject.board.dto.BoardDTO;

import lombok.RequiredArgsConstructor;

@Repository // 레포지토리 클래스 빈 등록 DB에 데이터를 넣거나 가져오는 역할
@RequiredArgsConstructor  // 자바 롬북(Lombok) 라이브러리가 제공하는 어노테이션으로 초기화되지 않은 final 필드나 @NonNull이 붙은 필수 필드에 대한 생성자를 자동으로 만들어줌
 //근데 지금 Lombok 이 제대로 이클립스에 설치가 안됐는지 생성자를 자동으로 안만들어 줘서 밑에 코드로 대체
public class BoardRepository {
    private final SqlSessionTemplate sql; 		 // mybatis를 사용하기 위해서 SqlSessionTemplate객체를 사용한다
    											 // insert메서드의 파라미터로 mapper의 namespace인 Board로 접근해서 sql문을 수행
    										     // 위 board-mapper.xml에서 해당 매퍼의 namespace를 Board로 지정해놓음

    public void save(BoardDTO boardDTO) { // boardDTO 파라미터 값을 넘겨서 board-mappr.xml에 #{boardTitle} 같은 자리에 값을 넣어줌
        sql.insert("Board.save", boardDTO);// MyBatis에게 Board.save라는 SQL을 실행하고 boardDTO를 전달
        // Board = board-mapper.xml 에서 -> (맵핑 <mapper namespace="Board">) 
        // save -> <insert id="save"> 를 찾음
    }
    
    public List<BoardDTO> findAll(){
      //System.out.println("findAll");			// DB에서 나온 결과를 받음
    	return sql.selectList("Board.findAll"); // save 메서드 처럼 boardDTO 매개변수를 안받는 이유는 board-mapper.xml 에서 save 메서드는 
    											// #{boardTitle} 이런식으로 값을 받아서 채워 넣어줘야하는데 이 쿼리에는 #{...} 같은 채워야 할 값 자체가 없음 
    											// 게시글 리스트만 보여주는 메소드임 
    } //board-mapper.xml 에서 Board 라는 namespace 를 갖는 매퍼에서 id가 findAll인 sql을 찾아가도록 한다
    
	public void updateHits(Long id) {
		sql.update("Board.updateHits", id);
	}
	
	public BoardDTO findById(Long id) {
		return sql.selectOne("Board.findById", id); // 조회수기능은 반환값이 따로 필요 없지만 상세조회는 글내용에 대한 데이터를 반환해야 하기 때문에 
    												// sql.selectOne으로 데이터를 받아 BoardDTO객체에 담아 반환한다.
    }
	
	public void update(BoardDTO boardDTO) {
		sql.update("Board.update", boardDTO);
	}
	
	public void delete(Long id) {
		sql.delete("Board.delete", id);
	}
}

	// POST /save
	//↓
	//BoardController.save()
	//↓
	//BoardService.save()
	//↓
	//BoardRepository.save()
	//↓
	//sql.insert("Board.save", boardDTO)
	//↓
	//❌ MyBatis에서 SQL 처리 오류