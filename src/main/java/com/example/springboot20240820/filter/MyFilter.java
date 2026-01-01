package com.example.springboot20240820.filter;


import javax.servlet.*;
import javax.servlet.FilterConfig;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * 暂时的类名 以后再改和实装
 *
 * 参照URL： https://blog.csdn.net/2301_76419561/article/details/140712297
 * https://www.jb51.net/program/295499e24.htm
 *
 * */
public class MyFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
        System.out.println("过滤器被调用了");
    }
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        // 在这里可以对请求进行预处理操作，例如检查请求头、参数等
        System.out.println(httpServletRequest);

        // 继续执行过滤器链中的下一个过滤器或目标资源
        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
        // 销毁代码（可选）
        System.out.println("过滤器被销毁了");
    }
}
