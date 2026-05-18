package com.mslr.referendum.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageContrloer {

    @GetMapping("/")
    public String showLandingPage() {
        return "homepage";
    }


    @GetMapping("/register")
    public String showRegistrationPage() {
        return "voterregistration";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "voterlogin";
    }

    @GetMapping("/admin-login")
    public String showAdminLoginPage() {
        return "electoralcomloginpg";
    }
}
