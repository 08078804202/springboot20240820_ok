package com.example.springboot20240820.pojo;


import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
@Data
public class ResponseData {
    private Integer status;
    private String msg;
}
