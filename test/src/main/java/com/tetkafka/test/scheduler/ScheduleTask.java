package com.tetkafka.test.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class ScheduleTask {

    // runs every 5 seconds (fixedDelay waits 5s after method finishes)
    @Scheduled(fixedDelay = 5000)
    public void fixedDelayTask() {
        System.out.println("fixedDelayTask: " + Instant.now());
    }

    // runs every 10 seconds measured from start of previous call
    @Scheduled(fixedRate = 10000)
    public void fixedRateTask() {
        System.out.println("fixedRateTask: " + Instant.now());
    }

    // cron — Spring cron has 6 fields: second minute hour day month day-of-week (optional year)
    // e.g. every day at 02:30:00
    @Scheduled(cron = "0 30 2 * * ?")
    public void cronTask() {
        System.out.println("cronTask: " + Instant.now());
    }
}
