package com.emard.sec08;

//import com.emard.sec07.Lec04AggragatorDemo;
import com.emard.sec08.aggregator.AggregatorService;
import com.emard.sec08.aggregator.ProductDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class Lec06AllOf {
    private static final Logger log = LoggerFactory.getLogger(Lec06AllOf.class);

    void main(){
        var executor = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("vins", 1).factory());
        var aggregator = new AggregatorService(executor);

        var futures = IntStream.rangeClosed(1,100)
                .mapToObj(id -> CompletableFuture.supplyAsync(
                        ()-> aggregator.getProductDto(id), executor))
                .toList();
        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();
        List<ProductDto> list = futures.stream()
                .map(CompletableFuture::join)
                .toList();
        log.info("list {}", list);
    }
}
