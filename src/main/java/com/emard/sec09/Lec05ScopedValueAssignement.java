package com.emard.sec09;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.UUID;

public class Lec05ScopedValueAssignement {
    private static final Logger log = LoggerFactory.getLogger(Lec05ScopedValueAssignement.class);
    private static final ScopedValue<String> SESSION_TOKEN = ScopedValue.newInstance();
    void main(){
        Thread.ofVirtual().name("request-1").start(()->authFilter(Lec05ScopedValueAssignement::orderController));
        Thread.ofVirtual().name("request-2").start(()->authFilter(Lec05ScopedValueAssignement::orderController));
        CommonUtils.sleep(Duration.ofSeconds(1));
    }

    //cette methode permet d'avoir un token pour chaque requete
    private static void authFilter(Runnable runnable){
        ScopedValue.where(SESSION_TOKEN, authenticate())
                .run(runnable);
    }

    private static String authenticate(){
        var token = UUID.randomUUID().toString();
        log.info("token = {}", token);
        return token;
    }

    private static void orderController(){
        log.info("orderController: {}", SESSION_TOKEN.get());
    }
}
