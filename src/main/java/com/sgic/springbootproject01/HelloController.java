package com.sgic.springbootproject01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String sayhello() {
        return "Hello World Spring boot Project01";
    }
}
