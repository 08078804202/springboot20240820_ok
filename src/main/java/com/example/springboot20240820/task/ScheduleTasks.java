package com.example.springboot20240820.task;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@EnableScheduling
public class ScheduleTasks {

//    @Scheduled(fixedRate = 3000)
//    public void taskService(){
//        log.info("taskService 定时任务："+System.currentTimeMillis());
//    }

    /**
     * cron是一个时间管理格式：
     * {秒数} {分钟} {小时} {日期} {月份} {星期} {年份(可为空)}
     * */
    //10秒一次
    @Scheduled(cron = "1/10  * * * * ?")
    public void taskCronService(){
        log.info("ScheduleTasks taskService 复杂设置 定时任务 cron :"+System.currentTimeMillis());
    }
}
