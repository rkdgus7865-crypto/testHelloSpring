package com.myproject.board.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter		//getter 메서드를 자동생성
@Setter		//setter 메서드를 자동생성
@ToString	//ToString메서드를 통해 DTO 내부정보를 printout 할 수 있게 해줌

public class BoardDTO{
	
	    private long id;
	    private String boardWriter;
	    private String boardPass;
	    private String boardTitle;
	    private String boardContents;
	    private int boardHits;
	    private String createdAt;
}