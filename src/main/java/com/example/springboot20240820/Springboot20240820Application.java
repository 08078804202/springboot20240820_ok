package com.example.springboot20240820;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/*
 * @EnableAutoConfiguration  以前用的方法来设定启动类
 *
 * @EnableAutoConfiguration + @ComponentScan  => 被代替了 相当于 @SpringBootApplication
 * */
@SpringBootApplication()
//@ComponentScan("com")
//@EnableScheduling
@EnableAsync
public class Springboot20240820Application {

    public static void main(String[] args) {
        SpringApplication.run(Springboot20240820Application.class, args);
    }

}
