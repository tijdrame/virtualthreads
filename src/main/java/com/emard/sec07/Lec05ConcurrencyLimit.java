package com.emard.sec07;

import com.emard.sec07.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec05ConcurrencyLimit {
    private static final Logger log = LoggerFactory.getLogger(Lec05ConcurrencyLimit.class);

    public static void main(String[] args) {
        //execute(Executors.newCachedThreadPool(), 20);
        //pas de limite newCachedThreadPool cree autant de threads qu'il faut pour exec tous les taches
        execute(Executors.newFixedThreadPool(3), 20);
        //newFixedThreadPool fixe une limite ici 3

    }
    public static void execute(ExecutorService executorService, int taskCount){
        try(executorService){
            for (int i = 1; i <= taskCount; i++) {
                int j = i;
                executorService.submit(()-> printProductInfo(j));
            }
            log.info("submitted");
        }
    }

    private static void printProductInfo(int id){
        log.info("{} => {}", id, Client.getProduct(id));
    }

}
