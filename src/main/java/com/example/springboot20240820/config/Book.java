package com.example.springboot20240820.config;

import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Data
public class Book {

    private String name;

    private double price;

    private String description;
}