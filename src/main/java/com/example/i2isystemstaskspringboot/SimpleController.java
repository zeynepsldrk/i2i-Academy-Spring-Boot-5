package com.example.i2isystemstaskspringboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {
        @GetMapping("/")
        public String hello() {
            return "Welcome to i2i Academy";
        }
}
