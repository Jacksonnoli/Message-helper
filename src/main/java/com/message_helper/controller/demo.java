package com.message_helper.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class demo {
    @GetMapping("/demo")
    public String demo() {
        return "Hello World!";
    }
}
