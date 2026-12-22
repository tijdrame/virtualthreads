package com.emard.sec08.aggregator;

import com.emard.sec08.externalservice.Client;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

public class AggregatorService {
    private final ExecutorService executor;

    public AggregatorService(ExecutorService executor) {
        this.executor = executor;
    }

    public ProductDto getProductDto(int id) throws Exception{
        var product = CompletableFuture.supplyAsync(()-> Client.getProduct(id), executor)
                .exceptionally(e -> "product-not-found");
        var rating = CompletableFuture.supplyAsync(()-> Client.getRating(id), executor)
                .exceptionally(e -> -1);
        return new ProductDto(id, product.get(), rating.get());
    }
}
