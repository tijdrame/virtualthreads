package com.emard.section05;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Lec05reentrantLockWithIO {
    private static final Logger log = LoggerFactory.getLogger(Lec05reentrantLockWithIO.class);
    private static final Lock lock = new ReentrantLock();
    static {
        System.setProperty("jdk.tracePinnedThreads", "full");
    }
    
    public static void main(String[] args) {
        demo(Thread.ofVirtual());
        CommonUtils.sleep(Duration.ofSeconds(15));
    }
    
    private static void demo(Thread.Builder builder){
        // 50 threads attempting to update the shared doc (synchronized, run sequentialy)
        for (int i = 0; i < 50; i++) {
            builder.start(()-> {
                log.info("Update started. {}", Thread.currentThread());
                updateSharedDocument();
                log.info("Update ended. {}", Thread.currentThread());

            });
        }
        //3 threads fetching user profiles (run concurently)
        for (int i = 0; i < 3; i++) {
            builder.start(()-> {
                log.info("Fetch started. {}", Thread.currentThread());
                fetchUserProgile();
                log.info("Fetch ended. {}", Thread.currentThread());
            });
        }
        
    }

    private static void updateSharedDocument() {
        try {
            lock.lock();
            CommonUtils.sleep(Duration.ofSeconds(10));
        } finally {
            lock.unlock();
        }

    }
    private static void fetchUserProgile() {
        CommonUtils.sleep(Duration.ofSeconds(1));
    }


}
