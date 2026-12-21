package com.emard.sec07;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lec02ExecutorService {
    private static final Logger log = LoggerFactory.getLogger(Lec02ExecutorService.class);

    public static void main(String[] args) {
        //execute(Executors.newSingleThreadExecutor(), 3);
        //execute(Executors.newFixedThreadPool(1), 20);
        //execute(Executors.newCachedThreadPool(), 200);//ici on va avoir des OfPlatform donc on peut avoir OutOfmemory
        //execute(Executors.newVirtualThreadPerTaskExecutor(), 200);//pas ici
        scheduled();
    }
    public static void scheduled(){
        try(var executorService = Executors.newSingleThreadScheduledExecutor()){
            executorService.scheduleAtFixedRate(()->{
                log.info("executing task");
            }, 0, 1, TimeUnit.SECONDS);
            CommonUtils.sleep(Duration.ofSeconds(5));
        }
    }
    public static void execute(ExecutorService executorService, int taskCount){
        try(executorService){
            for (int i = 0; i < taskCount; i++) {
                int j = i;
                executorService.submit(()-> ioTask(j));
            }
            log.info("submitted");
        }
    }
    public static void ioTask(int i) {
        log.info("Task started: {}. Thread Info {} ",i, Thread.currentThread());
        CommonUtils.sleep(Duration.ofSeconds(5));
        log.info("Task ended: {}. Thread Info {} ",i, Thread.currentThread());
    }
}
