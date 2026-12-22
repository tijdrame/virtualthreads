package com.emard.sec08;

import com.emard.sec08.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class Lec04GetProduct {
    private static final Logger log = LoggerFactory.getLogger(Lec04GetProduct.class);

    public static void main(String[] args) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            int id = 1;
            var product1 = CompletableFuture.supplyAsync(() -> Client.getProduct(id), executor);
            var product2 = CompletableFuture.supplyAsync(() -> Client.getProduct(2), executor);
            var product3 = CompletableFuture.supplyAsync(() -> Client.getProduct(3), executor);

            log.info("product -1 is {}", product1.get());
            log.info("product -2 is {}", product2.get());
            log.info("product -3 is {}", product3.get());
        }
    }
}
