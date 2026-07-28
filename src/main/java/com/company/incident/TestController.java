package com.company.incident;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class TestController {

    @GetMapping
    public String greet(){
        return "It's working baby gurl!!!!";
    }

    @GetMapping("/api/test")
    public String test() {
        return "JWT Authentication Successful!";
    }

}
