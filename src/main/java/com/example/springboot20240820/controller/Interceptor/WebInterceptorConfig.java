package com.example.springboot20240820.controller.Interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 注册配置拦截器：实现WebMvcConfigurer接口，并重写addInterceptors方法
 * https://blog.csdn.net/qq_62254095/article/details/130239401
 * */

@Configuration
public class WebInterceptorConfig implements WebMvcConfigurer {
    //自定义的拦截器对象
    @Autowired
    private  ProjectInterceptor projectInterceptor;

    //注册自定义拦截器对象
    //重写 addInterceptors这个函数，需要事先导入。
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //注册自定义拦截器对象
       registry.addInterceptor(projectInterceptor)
               .addPathPatterns("/**")    //设置拦截器拦截的请求路径（ /** 表示拦截所有请求）
               .excludePathPatterns("/login"); //设置不拦截的请求路径
    }
}
/**
 * 在拦截器中除了可以设置/**拦截所有资源外，还有一些常见拦截路径设置：
 *
 * 拦截路径	   含义	                举例
 * /*	       一级路径	            能匹配/depts，/emps，/login，不能匹配 /depts/1
 * /**	       意级路径	            能匹配/depts，/depts/1，/depts/1/2
 * /depts/*	   /depts下的一级路径	    能匹配/depts/1，不能匹配/depts/1/2，/depts
 * /depts/**  /depts下的任意级路径	    能匹配/depts，/depts/1，/depts/1/2，不能匹配/emps/1
 *
 * */
