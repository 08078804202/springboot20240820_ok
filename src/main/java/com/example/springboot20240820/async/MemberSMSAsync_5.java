package com.example.springboot20240820.async;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/*
* 异步注解失效怎么办
* 1.其实是aop可能失效了，没有拦截到异步的请求，需要结果代理类调用接口
* 2.需要将异步的代码单独抽出来做成一个类调用接口
* */
/*
* 这个方法也是有缺陷的，它没有线程池，理论上可以无限增加线程，没有线程的复用，企业项目里性能考核不允许
* 所以必须增加线程池，要再创建一个线程池的配置文件
*
* */
@Component
@Slf4j
//将异步的代码单独抽出来做成一个类调用接口
public class MemberSMSAsync_5 {
    //指定线程池名称
    @Async("taskExecutor")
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


