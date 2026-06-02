package com.studyplanner.controller;

import com.studyplanner.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService service;

    // ✅ LOGIN API
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> body) {

        String username = body.get("username");
        String password = body.get("password");

        boolean valid = service.login(username, password);

        if (valid) {
            return "SUCCESS";
        } else {
            return "FAIL";
        }
    }
}