package com.example.security;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/")
    public String home() {
        return "index"; // non-secure home
    }

    @GetMapping("/home")
    public String secureHome() {
        return "home"; // secure page
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/register")
public String register(@RequestParam String username,
                       @RequestParam String password,
                       HttpServletRequest request) {

    authService.registerAndLogin(username, password, request);

    return "redirect:/home";
}

}
