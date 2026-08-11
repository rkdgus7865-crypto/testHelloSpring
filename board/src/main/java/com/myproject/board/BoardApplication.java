package com.myproject.board;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BoardApplication { 
	// 스프링 프로젝트를 실행하는 메인 메서드 이 메서드를 실행하면 서버가 구동 됨
	public static void main(String[] args) {
		SpringApplication.run(BoardApplication.class, args);
	}

}
