package com.emard.sec07;

import com.emard.sec07.aggregator.AggregatorService;
import com.emard.sec07.aggregator.ProductDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class Lec04AggragatorDemo {
    private static final Logger log = LoggerFactory.getLogger(Lec04AggragatorDemo.class);

    public static void main(String[] args) throws Exception {
        //var executor = Executors.newVirtualThreadPerTaskExecutor();//c des threads daemon mais il le programme ne s'arrete pas à cause du f.get()
        var executor = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("vins", 1).factory());
        //pour donner le factory car newVirtualThreadPerTaskExecutor ne prend pas de param mais appel
        //derriere newThreadPerTaskExecutor qui elle prend un fatory
        var aggregator = new AggregatorService(executor);

        List<Future<ProductDto>> futures = IntStream.rangeClosed(1,50)
                        .mapToObj(id -> executor.submit(
                                ()-> aggregator.getProductDto(id)))
                                .toList();
        List<ProductDto> list = futures.stream()
                .map(Lec04AggragatorDemo::toProductDto)
                .toList();
        //log.info("product {}", aggregator.getProductDto(1));
        log.info("list {}", list);//le programme s'arretera aprés avoir afficher cette liste
    }

    private static ProductDto toProductDto(Future<ProductDto> future){
        try {
            return future.get();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
