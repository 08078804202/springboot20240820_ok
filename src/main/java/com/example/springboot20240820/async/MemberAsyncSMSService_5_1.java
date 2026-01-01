package com.example.springboot20240820.async;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
* 异步注解失效怎么办
* 1.其实是aop可能失效了，没有拦截到异步的请求，需要结果代理类调用接口
* 2.需要将异步的代码单独抽出来做成一个类调用接口
* */
@RestController
@Slf4j
public class MemberAsyncSMSService_5_1 {

    @Autowired
    private MemberSMSAsync_5 memberSMSAsync_5;
    @RequestMapping("/addMember5")
    public String addMemer(){
        //1.向数据库插入数据
        log.info(">01<");
        //2.发送短信
        //调用异步类的方法
        memberSMSAsync_5.sms();



        log.info(">04<");
        return "用户注册成功5";
    }

}
