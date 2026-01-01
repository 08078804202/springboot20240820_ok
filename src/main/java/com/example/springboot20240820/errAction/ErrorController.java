package com.example.springboot20240820.errAction;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ErrorController {
    /*
     * 人为制造测试系统错误
     * */

    @RequestMapping("/checkExceptionHandlerHtml")
   public int checkExceptionHandlerHtml(Integer age){
        System.out.println(age);
        int j = 1 / age;
        return j;
   }

}
