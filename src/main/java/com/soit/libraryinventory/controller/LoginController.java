package com.soit.libraryinventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Send the site root to the book catalog (login is enforced by Spring Security)
    @GetMapping("/")
    public String home() {
        return "redirect:/Books/book";
    }
}

