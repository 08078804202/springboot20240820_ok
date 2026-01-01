package com.example.springboot20240820.errAction;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.Map;
import java.util.HashMap;

/*
 * 全局捕获异常注解 ControllerAdvice
 * 当其他地方的代码运行出现异常的时候，exceptionHandler会捕获这个异常，向页面返回异常信息或异常提示页面
 * */
@ControllerAdvice
public class exceptionHandler {
    /**
     * 下面两个只能打开一个
     * */

    /*
     * 向页面返回提示页面
     * */
//    @ExceptionHandler(RuntimeException.class)
//    public String exceptionHandlerHtml(){
//        return "404";
//    }

    /*
     * 向页面返回文字信息 json格式
     * */
    @ExceptionHandler(RuntimeException.class)
    @ResponseBody
    public Map<Object,Object> exceptionHandlerJson(){
        HashMap<Object, Object> result = new HashMap<>();
        result.put("code",500);
        result.put("msg","系统错误");
        return result;
    }
}
