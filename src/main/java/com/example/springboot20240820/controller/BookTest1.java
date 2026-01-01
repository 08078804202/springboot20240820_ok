package com.example.springboot20240820.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class BookTest1 {
    @Value("${mayikt.userName}")
    private String userName;

    @Value("java data")
    private String info;

    @Value("${mayikt.age}")
    private Integer age;

    @GetMapping("/getUserName")
    @ResponseBody
    public String getUserName(){
        return  userName;
    }


    @GetMapping("/getJavaData")
    @ResponseBody
    public String getJavaData(){
        return  info;
    }

    @GetMapping("/getAge")
    @ResponseBody
    public Integer getAge(){
        return  age;
    }

}
