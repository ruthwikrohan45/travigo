package com.travigo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeRedirectController {
    
    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping("/{path:[^\\.]*}")
    public String redirect(@org.springframework.web.bind.annotation.PathVariable String path) {
        if (path.startsWith("api")) {
            return null; // Let the RestControllers handle it
        }
        return "forward:/index.html";
    }
}
