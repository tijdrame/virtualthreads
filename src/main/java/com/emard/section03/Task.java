package com.emard.section03;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Task {
    private static final Logger log = LoggerFactory.getLogger(com.emard.section03.Task.class);

    public static void cpuIntensive(int i){
        //log.info("Starting CPU. Thread info : {}", Thread.currentThread());
        var timeTaken = CommonUtils.timer(()-> findFib(i));
        //log.info("Ending CPU task. time taken: {} ms", timeTaken);
    }
    public static long findFib(long input){
        if(input < 2) {
            return input;
        }
        return findFib(input - 1) + findFib(input - 2);
    }
}
