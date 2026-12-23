package com.emard.sec09;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lec04ScopedValue {
    private static final Logger log = LoggerFactory.getLogger(Lec04ScopedValue.class);
    public static final ScopedValue<String> SESSION_TOKEN = ScopedValue.newInstance();
    void main (){
        ScopedValue.where(SESSION_TOKEN, "session-1")
                        .run(Lec04ScopedValue::checBinding);
        //checBinding();
    }
    public static void checBinding(){
        log.info("is bound? : {}", SESSION_TOKEN.isBound());
        //log.info("value : {}", SESSION_TOKEN.get());
        log.info("value : {}", SESSION_TOKEN.orElse("dummy token"));
    }
}
