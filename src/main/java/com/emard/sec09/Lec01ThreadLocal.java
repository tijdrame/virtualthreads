package com.emard.sec09;

import com.emard.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.UUID;

public class Lec01ThreadLocal {
    private static final Logger log = LoggerFactory.getLogger(Lec01ThreadLocal.class);
    private static final ThreadLocal<String> sessionTokenHolder = new ThreadLocal<>();
    void main(){


        //authFilter(Lec01ThreadLocal::orderController);
        //authFilter(Lec01ThreadLocal::orderController);
        Thread.ofVirtual().name("request-1").start(()->authFilter(Lec01ThreadLocal::orderController));
        Thread.ofVirtual().name("request-2").start(()->authFilter(Lec01ThreadLocal::orderController));
        CommonUtils.sleep(Duration.ofSeconds(1));
    }

    //cette methode permet d'avoir un token pour chaque requete
    private static void authFilter(Runnable runnable){
        try {
            var token = authenticate();
            sessionTokenHolder.set(token);
            runnable.run();
        }finally {
            sessionTokenHolder.remove();
        }
    }

    private static String authenticate(){
        var token = UUID.randomUUID().toString();
        log.info("token = {}", token);
        return token;
    }

    private static void orderController(){
        log.info("orderController: {}", sessionTokenHolder.get());
    }
}
