package com.example.springboot20240820.brandController;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * 如果你想要对所有的控制器或者请求应用跨域设置，可以使用全局配置。
 *
 * 在Spring Boot的配置类中，你可以添加一个WebMvcConfigurer实现，并覆盖addCorsMappings方法。
 * */
@Configuration
public class CrossWebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // 对所有路径应用跨域设置
                .allowedOrigins("http://localhost:3000") // 允许来自React前端的跨域请求
                .allowedMethods("GET", "POST", "PUT", "DELETE"); // 允许的请求方法
    }
}
