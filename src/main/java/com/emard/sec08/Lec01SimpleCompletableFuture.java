package com.emard.sec08;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class Lec01SimpleCompletableFuture {
    private static final Logger log = LoggerFactory.getLogger(Lec01SimpleCompletableFuture.class);
    void main(){
        log.info("main starts");
        var cf = slowTask();
        //cf.get();//c la meme chose que join mais lui peut lancer une exception
        cf.thenAccept(v -> log.info("value = {}", v));
        //log.info("value = {}", cf.join());
        log.info("main ends");
        CommonUtils.sleep(Duration.ofSeconds(2));//pour donner au temps au threads d'afficher le rslt
    }

    private static CompletableFuture<String> fastTask() {
        log.info("method starts");
        var cf = new CompletableFuture<String>();
        cf.complete("hi");
        log.info("method ended");
        return cf;
    }

    private static CompletableFuture<String> slowTask() {
        log.info("method slowTask starts");
        var cf = new CompletableFuture<String>();

        Thread.ofVirtual().start(()-> {
            //Thread.sleep(Duration.ofSeconds(1L));
            CommonUtils.sleep(Duration.ofSeconds(1));
            cf.complete("hi");
        });
        log.info("method slowTask ended");
        return cf;
    }
}
