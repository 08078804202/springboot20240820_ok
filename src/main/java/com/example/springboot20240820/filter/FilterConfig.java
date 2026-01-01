package com.example.springboot20240820.filter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.Filter;
/**
 * 在Spring Boot应用程序的配置类上添加@Configuration注解，并在该类中定义一个方法，
 * 该方法返回一个带有@Bean注解的FilterRegistrationBean实例。
 * 这将注册你的过滤器并将其添加到过滤器链中。
 * */
@Configuration
public class FilterConfig {
    @Bean
    public FilterRegistrationBean<MyFilter> myFilter(){
        FilterRegistrationBean<MyFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new MyFilter());
        registrationBean.addUrlPatterns("/user/*"); // 设置过滤器应用于哪些URL模式,/* 表示拦截所有请求
        registrationBean.setOrder(1);
        return registrationBean;
    }
}
