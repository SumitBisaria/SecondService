package com.example.secondService.service;

import java.util.concurrent.CompletableFuture;

/**
 * Service is used to provide abstraction for data fetch related task.
 * @author SBisaria
 */
public interface SecondService {

    CompletableFuture<String> fetchDataFromServiceC();

}
