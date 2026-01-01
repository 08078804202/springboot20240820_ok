package com.example.springboot20240820.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Brand {
    private int _id;
    private String brandname;
    private String brandPrice;
    private Date ctime;
}
