package com.example.springboot20240820.async;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
* 异步
* 正常的流程
* 开启一个新线程 (多线程，就是异步的java实现)，不推荐这个方法，springboot使用注解的方法
* */
@RestController
@Slf4j
public class MemberAsyncService_2 {
    @RequestMapping("/addMember2")
    public String addMemer(){
        //1.向数据库插入数据
        log.info(">01<");
        //2.发送短信
        //开启一个新线程，执行sms()
        new Thread(new Runnable() {
            @Override
            public void run() {
                sms();
            }
        }).start();
        log.info(">04<");
        return "用户注册成功2";
    }

    public String sms() {
        log.info(">02<");
        try {
            log.info(">正在发送短信..<");
            //人为停留3秒
            Thread.sleep(3000);
        }catch (Exception e){
            //todo
        }
        log.info(">03<");
        return "短信发布完成";
    }
}
