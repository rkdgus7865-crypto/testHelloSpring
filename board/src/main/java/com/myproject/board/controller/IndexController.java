//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//
//import lombok.extern.slf4j.Slf4j;
//
//
//@Controller // 이 클래스가 Spring MVC의 Controller 라는 것을 Spring 에게 알려주는 역할
//@Slf4j		// 는 로깅을 손쉽게 사용할 수 있게 해주는 어노테이션으로 메서드가 호출되는지 확인하기 위해 사용
//
//public class IndexController {
//
//	
//    @GetMapping("/") // 브라우저에서 http://localhost:8082/ 으로 접속했을 때 index() 메서드를 실행하라는 의미
//    public String index(){
//      log.info("fasfas");
//        return "index"; // index.html 또는 설정된 View 의 index 를 반환
//    }
//}
package com.myproject.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller // 이 클래스가 Spring MVC의 Controller 라는 것을 Spring 에게 알려주는 역할
@Slf4j		//  로깅을 손쉽게 사용할 수 있게 해주는 어노테이션으로 메서드가 호출되는지 확인하기 위해 사용

public class IndexController {

    //private static final Logger log = LoggerFactory.getLogger(IndexController.class); // @Slf4j 어노테이션을 쓰면 자동으로 Log를 쓸 수 있게 되는데.. lombok 설정이 제대로 안됐는지 안됨.. 그래서 이 코드로 대체

    @GetMapping("/")  // 브라우저에서 http://localhost:8082/ 으로 접속했을 때 index() 메서드를 실행하라는 의미
    public String index() {
        log.info(" IndexController 실행됨\""); //http://localhost:8082 접속 시 로그 찎힘
        
        return "index"; // "/" 루트요청을 index.html로 연결해 주기 위해 코드를 작성 localhost :8080으로 들어오는 Get 요청을 index.html페이지로 연결해 준다 (타임리프 의존성이 추가되지 않은 상태라면 스프링은 templates 폴더를 탐색하지 않는다. 때문에 404 에러가 발생 할 수 있다)
        //return 에 "index"라는 String 만 넣어도 index.html로 연결될 수 있는 이유는 스프링이 templates 라는 폴더에서 자동으로 정적 리소스들을 검색하기 때문
    }
}