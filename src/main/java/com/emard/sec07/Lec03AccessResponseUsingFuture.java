package com.emard.sec07;

import com.emard.sec07.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;

public class Lec03AccessResponseUsingFuture {
    private static final Logger log = LoggerFactory.getLogger(Lec03AccessResponseUsingFuture.class);

    public static void main(String[] args) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            int id = 1;
            //Future<String> future = executor.submit(() -> Client.getProduct(id));
            var product1 = executor.submit(() -> Client.getProduct(id));
            var product2 = executor.submit(() -> Client.getProduct(2));
            var product3 = executor.submit(() -> Client.getProduct(3));

            //log.info("product {} is {}", id, future.get());//.get est de type bloquant
            log.info("product -1 is {}", product1.get());
            log.info("product -2 is {}", product2.get());
            log.info("product -3 is {}", product3.get());
        }
    }
}
