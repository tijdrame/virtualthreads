package com.emard.section05;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class Lec03ThreadPinning {
    private static final Logger log = LoggerFactory.getLogger(Lec03ThreadPinning.class);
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

    private static synchronized void updateSharedDocument() {
        CommonUtils.sleep(Duration.ofSeconds(10));
    }
    private static void fetchUserProgile() {
        CommonUtils.sleep(Duration.ofSeconds(1));
    }


}
