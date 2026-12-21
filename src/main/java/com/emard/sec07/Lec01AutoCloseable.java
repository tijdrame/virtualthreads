package com.emard.sec07;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.Executors;

public class Lec01AutoCloseable {
    private static final Logger log = LoggerFactory.getLogger(Lec01AutoCloseable.class);

    public static void main(String[] args) {
        /*var executorService = Executors.newSingleThreadExecutor();
        executorService.submit(Lec01AutoCloseable::task);
        log.info("submitted");
        //executorService.shutdown();
        executorService.shutdownNow();*/

        try (var executorService = Executors.newSingleThreadExecutor()){
            executorService.submit(Lec01AutoCloseable::task);
            log.info("submitted");
        }
    }

    public static void task() {
        CommonUtils.sleep(Duration.ofSeconds(1));
        log.info("task executed");
    }

}
