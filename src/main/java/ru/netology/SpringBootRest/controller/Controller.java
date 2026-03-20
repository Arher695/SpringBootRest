package ru.netology.SpringBootRest.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@ConfigurationProperties("h")

public class Controller {
    @Value("${he.isController:NotFind}")
    private String isController;
    @Value("${he.isController2:NotFind}")
    private String isController2;

    @GetMapping("/hello!")
    public String hello() {
        return String.format("Hello World from Me is %s!", isController);
    }
    @GetMapping("/hello!!")
    public String hello2() {
        return String.format("Hello World from Me is %s!", isController2);
    }

    /*private String isController;
    private String isTest1;
    private String isTest2;

    public void setIsController(String isController) {
        this.isController = isController;
    }

    public void setIsTest1(String isTest1) {
        this.isTest1 = isTest1;
    }

    public void setIsTest2(String isTest2) {
        this.isTest2 = isTest2;
    }


    @GetMapping("/h1")// это ответ на @ConfigurationProperties("h")
    public String hello() {
        return String.format("Hello World from Me is %s!", isController);
    }

    @GetMapping("/l")
    public String love() {
        return String.format("Love World from Me %s!", isTest1);
    }

    @GetMapping("/h2")
    public String hello2() {
        return String.format("Hello World from Me %s!", isTest2);
    }

    @GetMapping("/love")
    public String love2() {
        return "Love World from Me!";
    }

    @GetMapping("/hello")
    public String hello3() {
        return "Hello World from Me!";
    }*/
}
