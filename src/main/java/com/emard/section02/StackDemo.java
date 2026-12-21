package com.emard.section02;

import com.emard.util.CommonUtils;

import java.time.Duration;

public class StackDemo {
    public static void main(String[] args) {
        demo(Thread.ofVirtual().name("virtual-", 1));
        CommonUtils.sleep(Duration.ofSeconds(2));
    }
    
    private static void demo(Thread.Builder builder){
        for (int i = 0; i < 20; i++) {
            int j = i;
            builder.start(()-> Task.execute(j));
        }
    }
}
