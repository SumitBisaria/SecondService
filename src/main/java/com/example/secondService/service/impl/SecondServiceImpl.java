package com.example.secondService.service.impl;

import com.example.secondService.service.SecondService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Service implementation class is used to provide definition of each abstraction.
 * @author SBisaria
 */
@Service
public class SecondServiceImpl implements SecondService {

    private final RestTemplate restTemplate;

    private final ExecutorService executors = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

    // Constructor injection.
    public SecondServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Method is used to call Service C in parallel.
     * @return each response attached with thread with instance of {@link String}
     * @author SBisaria
     */
    @Override
    public CompletableFuture<String> fetchDataFromServiceC() {
        return CompletableFuture.supplyAsync(() ->
                        restTemplate.getForObject
                                ("http://localhost:8082/api/getFinalRecords",
                                        String.class), executors)
                .exceptionally(ex -> "Exception received.");  // Handle exception in case of failure.
    }
}
