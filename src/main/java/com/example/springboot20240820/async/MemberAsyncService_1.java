package com.example.springboot20240820.async;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/*
*
* 正常的流程（单线程）
* */
@RestController
@Slf4j
public class MemberAsyncService_1 {
    @RequestMapping("/addMember")
    public String addMemer(){
        //1.向数据库插入数据
        log.info(">01<");
        //2.发送短信
        sms();
        log.info(">04<");
        return "用户注册成功";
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
