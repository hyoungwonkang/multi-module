package com.example.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.common.MyStringUtil;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ModuleApiController {
    
    @GetMapping("/hello")
    public String hello(@RequestParam String name) {
        return MyStringUtil.addGreeting(name);
    }
    
}
