package com.emard.sec07;

import com.emard.sec07.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Gatherers;
import java.util.stream.IntStream;

public class Lec08MapConcurrent {
    private static final Logger log = LoggerFactory.getLogger(Lec08MapConcurrent.class);

    static void main() {
        var list = IntStream.rangeClosed(1, 50)
                .boxed()//on ne peut pas faire gatherer sur primitive
                //.gather(Gatherers.mapConcurrent(3, Lec08MapConcurrent::getProductName))
                .gather(Gatherers.mapConcurrent(50, Lec08MapConcurrent::getProductName))
                .toList();
        log.info("size list: {}", list.size());
    }

    private static String getProductName(int id) {
        var product = Client.getProduct(id);
        log.info("{} => {}", id, product);
        return product;
    }
}
