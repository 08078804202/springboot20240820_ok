package com.example.springboot20240820.controller.Interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/*
 * 声明(定义)拦截器
 *
 * 有两个步骤
 * 第一个步骤 自定义一个拦截器并且@Component 实现 implements HandlerInterceptor (preHandle,postHandle,afterCompletion)
 * 第二个步骤 注册这个拦截器并且@Configuration，重写addInterceptors方法和设置拦截的路径
 * */
@Component
public class ProjectInterceptor implements HandlerInterceptor {
    //目标资源方法执行前执行。 返回true：放行    返回false：不放行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("拦截器 PropjectInterceptor preHandle... ");
        System.out.println("拦截器 handler="+handler);
        return true;
    }

    //目标资源方法执行后执行
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("拦截器 PropjectInterceptor postHandle... ");
    }

    //视图渲染完毕后执行，最后执行
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("拦截器 PropjectInterceptor afterCompletion...");
    }
}
