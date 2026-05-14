package com.example.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
@PostMapping("/register") public String register(){ return "ROLE_PACIENTE"; }
@PostMapping("/login") public String login(){ return "JWT 1h"; }
}