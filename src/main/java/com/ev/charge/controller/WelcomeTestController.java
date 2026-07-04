package com.ev.charge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("test")
public class WelcomeTestController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome, this is a secured endpoint!";
    }
}
