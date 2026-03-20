package ru.netology.SpringBootRest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@SpringBootApplication
public class SpringBootRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootRestApplication.class, args);
    }
   /* @GetMapping("/love")
    public String love2() {
        return "Love World from Me!";
    }

    @GetMapping("/hello")
    public String hello3() {
        return "Hello World from Me!";
    }*/
}
