package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MvcController {
    @GetMapping("/")
    public String index() { return "index"; }

    @GetMapping("/help")
    public String help() { return "help"; }

    @GetMapping("/account")
    public String accountForm() { return "account"; }

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @GetMapping("/statistics")
    public String statisticsForm() { return "statistics"; }
}
