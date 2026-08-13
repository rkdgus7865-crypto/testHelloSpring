package com.myproject.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.ResponseBody;

import com.myproject.board.dto.BoardDTO;
import com.myproject.board.service.BoardService;

import lombok.RequiredArgsConstructor;

import java.util.List;

@Controller //컨트롤러 클래스라는 것을 스프링이 알수 있게함. 어떤 요청이 들어왔는지 판단하고 적절한 Service를 호출
@RequiredArgsConstructor // 초기화되지 않은 final 필드를 자동으로 생성자 주입해줌 근데 지금 Lombok 이 제대로 이클립스에 설치가 안됐는지 생성자를 자동으로 안만들어 줘서 밑에 코드로 대체
//@ResponseBody // return "save" 를 문자열로 브라우저 body(화면에) 그대로 보여줌

public class BoardController {
    private final BoardService boardService;
    
    // Java 는 오버로딩을 제공하기 때문에 같은 이름의 메서드를 매개변수의 타입이나 개수에 따라서 다르게 선언 할 수 있다
    // 그리고 같은 URL요청이라도 HTTP메서드의 종류에 따라서 다르게 선언할 수 있기 때문에 아래와 같은 코드를 작성 가능
    
    @GetMapping("/save")  // Get 요청으로 들어오는 /save 는 글작성 화면으로 넘어가는 메서드
    public String save() {
    	return "save"; // // Spring이 save.html을 찾아서 렌더링 브라우저에 save.html 화면이 보임
    }
    
    					  // Post 요청으로 들어오는 /save 는 글을 DB에 저장하는 메서드
    @PostMapping("/save") // Post 요청을 받아서 해당 메서드로 매핑해줌 (save 라는 주소로 POST 요청이 오면 게시글 저장 작업을 실행 하라는 뜻) /save = 같은 주소 자체가 API의 사용 가능한 기능/통로라고 생각
    public String save(BoardDTO boardDTO){ // save.html 에서 입력한 값을 Spring 이 BoardDTO에 담아줌.
    	boardService.save(boardDTO); // BoardController -> BoardService
        return "redirect:/list"; // 글을 작성하면 리다이렉션이 되지 않음 반환 타입을 void -> String으로 변경하고
        					     // /list url로 리다이렉션 해주면 글작성 성공하면 localhost:8082/list로 페이지가 넘어감
    }
    
    /**
     게시글 리스트 보여주는 메서드
     */
    
    @GetMapping("/list") 
    public String findAll(Model model) { // Spring 이 Model 자동 생성, Controller에서 HTML로 데이터 전달할 때 사용 Model 사용 Model 방법이 제일 간단함
    	List<BoardDTO> boardDTOList = boardService.findAll(); // boardDTOList = DB에서 전체 목록 가져옴 // 반환된 boardDTO가 담긴 리스트 형태의 자료구조를 boardDTOList라는 이름으로 모델에 담아서 반환 함
    	model.addAttribute("boardList", boardDTOList);		  // HTML에서 boardList로 접근할 수 있도록 데이터 전달 boardList = key , boardDTOList = value(실제 넘기는값)
    	return "list";										  // list.html 렌더링  // DB에서 값을 성공적으로 반환받으면 list 페이지로 화면을 전환한다
    }
    
    /**
    게시글 조회수 증가, 게시글 상세보는 메서드
    */
    
    @GetMapping("/{id}")
    public String findByID(@PathVariable("id") Long id, Model model) {// @PathVariable이라는 어노테이션을 사용하면 자동으로 url 요청을 변수에 담을 수 있다.
    																  // 클라이언트 측에서 localhost:8080/id 형태로 요청을 했으니 이 패턴을 읽고 id 라는 변수에 담아준다
    	//조회수 처리
    	boardService.updateHits(id);								  // 일단 요청이 들어오면 updateHits()라는 메서드로 조회수를 올린다. 그다음 글 상세내용을 조회하는 메서드가 실행된다.
    	//상세내용 가져오기
    	BoardDTO boardDTO = boardService.findById(id);	
    	model.addAttribute("board", boardDTO);						  // 다음 요청이 성공적으로 마무리되면 Model객체에 "boardDTO"를 담아서 뷰로 보내고 /detail로 페이지 이동한다
    	return "detail";
    }
    
    /**
     수정버튼 클릭시 수정화면 넘어가도록 하는 메서드 
     */
    
    @GetMapping("/update/{id}")
    public String update(@PathVariable("id") Long id, Model model) {
    	BoardDTO boardDTO = boardService.findById(id);
    	model.addAttribute("board", boardDTO);
    	return "update";
    }
    
    /**
    수정버튼 클릭시 수정 요청 하는 메서드
    */
    
    @PostMapping("/update/{id}")
    public String update(BoardDTO boardDTO, Model model) {
    	boardService.update(boardDTO); // update요청
    	BoardDTO dto = boardService.findById(boardDTO.getId()); //findById로 수정된 내용을 다시조회
    	model.addAttribute("board", dto);
    	return "detail";
    }
    
    /**
    삭제버튼 클릭시 삭제 요청 하는 메서드
    */
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
    	boardService.delete(id);
    	return "redirect:/list"; // 요청을 받아 DB로 요청을 넘겨주면 된다. 이때 return값을 "redirect:/list"로 하는 이유는 "/list"로 요청하게 되면 
    							 //	정적인 페이지를 반환하여 글목록이 보이지 않기 때문이다. delete메서드는 db로 삭제 sql만 요청한다
    							 // 그다음 다시 글 목록을 받아오는 로직은 포함되어 있지 않다. 때문에 다시 글 목록을 불러오기 위해서는 요청이 새로 이루어져야 하고 이를 위해 redirect를 사용한다
    }
}



