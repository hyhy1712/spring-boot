package com.example.demo.schedule;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class DailyJob {
//    @Scheduled(cron = "0 * * * * *")
//    public void runEveryMinute() {
//        System.out.println("Job chạy lúc: " + new Date());
//    }

//    @Scheduled(fixedRate = 2000) // chạy mỗi 2 giây
//    public void job1() throws InterruptedException {
//        System.out.println("Job1 start " + new Date() + " " + Thread.currentThread().getName());
//        Thread.sleep(5000); // job1 giả lập chạy lâu 5 giây
//        System.out.println("Job1 end " + new Date() + " " + Thread.currentThread().getName());
//    }
//
//    @Scheduled(fixedRate = 2000) // chạy mỗi 2 giây
//    public void job2() {
//        System.out.println("Job2 run " + new Date() + " " + Thread.currentThread().getName());
//    }
}
