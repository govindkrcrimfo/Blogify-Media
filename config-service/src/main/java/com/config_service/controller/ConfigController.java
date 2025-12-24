package com.config_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("config")
public class ConfigController {

    @GetMapping("/testMsg")
    public  String getConfigMsg(){
        return " Thanks for requestion config service , I am ready to serve you ";
    }
}
