package com.emard.sec08.aggregator;

import com.emard.sec08.externalservice.Client;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class AggregatorService {
    private final ExecutorService executor;

    public AggregatorService(ExecutorService executor) {
        this.executor = executor;
    }

    public ProductDto getProductDto(int id) {
        var product = CompletableFuture.supplyAsync(()-> Client.getProduct(id), executor)
                .orTimeout(1250, TimeUnit.MILLISECONDS)
                .exceptionally(e -> "product-not-found");
        var rating = CompletableFuture.supplyAsync(()-> Client.getRating(id), executor)
                .exceptionally(e -> -1)
                .orTimeout(1250, TimeUnit.MILLISECONDS)
                .exceptionally(e -> -2);
        return new ProductDto(id, product.join(), rating.join());
    }
}
