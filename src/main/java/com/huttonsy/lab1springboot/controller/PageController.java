package com.huttonsy.lab1springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index"; // maps to index.html
    }

    @GetMapping("/about")
    public String about() {
        return "about"; // maps to about.html
    }
}
