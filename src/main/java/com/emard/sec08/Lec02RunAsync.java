package com.emard.sec08;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class Lec02RunAsync {
    private static final Logger log = LoggerFactory.getLogger(Lec02RunAsync.class);

    void main() {
        log.info("main starts");
        runAsync()
                .thenRun(()-> log.info("it is done"))
                .exceptionally(e->{
                    log.info("error {}", e.getMessage());
                    return null;
                });
        log.info("main ends");
        CommonUtils.sleep(Duration.ofSeconds(2));
    }

    private static CompletableFuture<Void> runAsync() {
        log.info("method runAsync starts");
        var cf = CompletableFuture.runAsync(()->{
            CommonUtils.sleep(Duration.ofSeconds(1));
            //log.info("task completed");
            throw new RuntimeException("oops");
        }, Executors.newVirtualThreadPerTaskExecutor());
        log.info("method runAsync ended");
        return cf;
    }
}
