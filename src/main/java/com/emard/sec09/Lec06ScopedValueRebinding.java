package com.emard.sec09;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/*
    A simple demo of scoped value rebinding
 */
public class Lec06ScopedValueRebinding {

    private static final Logger log = LoggerFactory.getLogger(Lec06ScopedValueRebinding.class);
    private static final ScopedValue<String> SESSION_TOKEN = ScopedValue.newInstance();

    void main() {
        authFilter(Lec06ScopedValueRebinding::orderController);
    }

    // below code is just to demonstrate the workflow
    // WebFilter
    private static void authFilter(Runnable runnable) {
        ScopedValue.where(SESSION_TOKEN, authenticate())
                .run(runnable);
    }

    // Security
    private static String authenticate() {
        var token = UUID.randomUUID().toString();
        log.info("token={}", token);
        return token;
    }

    // @Principal
    // POST /orders
    private static void orderController() {
        log.info("orderController: {}", SESSION_TOKEN.get());
        orderService();
    }

    private static void orderService() {
        log.info("orderService: {}", SESSION_TOKEN.get());
        ScopedValue.where(SESSION_TOKEN, "new-token")
                .run(Lec06ScopedValueRebinding::callProductService);
        callInventoryService();
    }

    // This is a client to call product service
    private static void callProductService() {
        log.info("calling product-service with header. Authorization: Bearer {}", SESSION_TOKEN.get());
    }

    // This is a client to call inventory service
    private static void callInventoryService() {
        log.info("calling inventory-service with header. Authorization: Bearer {}", SESSION_TOKEN.get());
    }

}
