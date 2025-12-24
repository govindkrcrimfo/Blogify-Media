package com.auth_service.controller;

import com.auth_service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {
    @Autowired
    AuthService authService;

    @GetMapping("/msg")
    public  String authMsg(){
        return "Auth service is workign fine";
    }

    @GetMapping("/getConfigMsg")
    public  String getConfigServiceMsg(){
        return  authService.getConfigMsg();
    }
}
