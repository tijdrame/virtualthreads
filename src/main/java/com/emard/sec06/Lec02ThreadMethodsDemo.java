package com.emard.sec06;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class Lec02ThreadMethodsDemo {
    private static final Logger log = LoggerFactory.getLogger(Lec02ThreadMethodsDemo.class);

    public static void main(String[] args) throws InterruptedException {
        interrupt();
    }

    private static void isVirtual() {
        var t1 = Thread.ofVirtual().start(()-> CommonUtils.sleep(Duration.ofSeconds(2)));
        var t2 = Thread.ofPlatform().start(()-> CommonUtils.sleep(Duration.ofSeconds(2)));
        log.info("Is t1 virtual: {}", t1.isVirtual());
        log.info("Is t2 virtual: {}", t2.isVirtual());
        log.info("Is current thread virtual: {}", Thread.currentThread().isVirtual());
    }

    private static void join() throws InterruptedException {
        var t1 = Thread.ofVirtual().start(()-> {
            CommonUtils.sleep(Duration.ofSeconds(2));
            log.info("Called product service");
        });
        var t2 = Thread.ofVirtual().start(()-> {
            CommonUtils.sleep(Duration.ofSeconds(2));
            log.info("Called pricing service");
        });
        t1.join();
        t2.join();
    }
    private static void interrupt(){
        var t1 = Thread.ofVirtual().start(()-> {
            CommonUtils.sleep(Duration.ofSeconds(2));
            log.info("Called product service");
        });
        log.info("is t1 interrupted: {}", t1.isInterrupted());
        t1.interrupt();
        log.info("is t1 interrupted: {}", t1.isInterrupted());
    }

}
