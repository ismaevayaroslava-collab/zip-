package com.smartbox.smartboxserver.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Привет! Сервер SmartBox Storage успешно запущен!";
    }
}