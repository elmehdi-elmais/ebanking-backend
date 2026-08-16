package com.jcore.digitalbank.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/api/demo")
    public String hello() {
        return "OK";
    }
}
