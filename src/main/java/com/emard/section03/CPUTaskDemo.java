package com.emard.section03;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CountDownLatch;

public class CPUTaskDemo {
    private static final Logger log = LoggerFactory.getLogger(CPUTaskDemo.class);

    private static final int TASKS_COUNT = 3 * Runtime.getRuntime().availableProcessors();
    public static void main(String[] args) {
        log.info("Task count = {}",TASKS_COUNT);
        for (int i = 0; i < 3; i++) {
            var totaltimeTaken = CommonUtils.timer(()->demo(Thread.ofVirtual()));
            log.info("Total time taken with virtual {} ms", totaltimeTaken);
            totaltimeTaken = CommonUtils.timer(()->demo(Thread.ofPlatform()));
            log.info("Total time taken with Platform {} ms", totaltimeTaken);
        }
    }

    private static void demo(Thread.Builder builder){
        var latch = new CountDownLatch(TASKS_COUNT);
        for (int i = 1; i <= TASKS_COUNT; i++) {
            builder.start(()-> {
                Task.cpuIntensive(45);
                latch.countDown();
            });
        }
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
