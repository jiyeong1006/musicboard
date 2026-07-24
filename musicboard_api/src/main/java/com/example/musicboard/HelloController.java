package com.example.musicboard;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(){
        return "안녕하세요, 스프링 서버가 응답했어요!";
    }
}
