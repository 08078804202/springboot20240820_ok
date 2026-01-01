package com.example.springboot20240820.async;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
* 异步注解失效怎么办
* 1.其实是aop可能失效了，没有拦截到异步的请求，需要结果代理类调用接口
* 2.需要将异步的代码单独抽出来做成一个类调用接口
* */
@RestController
@Slf4j
public class MemberAsyncService_4 {
    @RequestMapping("/addMember4")
    public String addMemer(){
        //1.向数据库插入数据
        log.info(">01<");
        //2.发送短信
        sms();
        log.info(">04<");
        return "用户注册成功4";
    }

    /*
    * 异步方法的注解,说明这个方法是异步方法 @Async
    * 1.在方法上面标注 @Async
    * 2.在启动类上面标注@EnableAsync
    * 执行结果
    * 2024-05-16 11:53:34.983  INFO 12576 --- [nio-8086-exec-1] c.e.s.async.MemberAsyncService_2         : >01<
    * 2024-05-16 11:53:34.984  INFO 12576 --- [nio-8086-exec-1] c.e.s.async.MemberAsyncService_2         : >04<
    * 2024-05-16 11:53:34.984  INFO 12576 --- [      Thread-15] c.e.s.async.MemberAsyncService_2         : >02<
    * 2024-05-16 11:53:34.984  INFO 12576 --- [      Thread-15] c.e.s.async.MemberAsyncService_2         : >正在发送短信..<
    * 2024-05-16 11:53:37.991  INFO 12576 --- [      Thread-15] c.e.s.async.MemberAsyncService_2         : >03<
    * 异步创建了 Thread-15 线程
    * */

    /*
    * 讲课中提到这个方法可能失效，还是按照单线程的顺序执行 （P35课，2020年的）
    * 现在运行来看没有出现这个问题。当作知识掌握。
    *  //2.发送短信
        sms();
    *
    * */
    @Async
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
