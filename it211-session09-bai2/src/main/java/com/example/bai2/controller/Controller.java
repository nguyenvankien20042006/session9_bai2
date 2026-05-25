package com.example.bai2.controller;

import com.example.bai2.service.Service;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {
    private Service service;

    @GetMapping
    public String index() {
        service.service("sonbui", "sonbui");
        return "index";
    }
}
