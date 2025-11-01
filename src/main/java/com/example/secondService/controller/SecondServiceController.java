package com.example.secondService.controller;

import com.example.secondService.service.SecondService;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

/**
 * Controller class is used to provide operation related to records.
 * @author SBisaria
 */
@RestController
@RequestMapping("/api")
public class SecondServiceController {

    private final SecondService secondService;

    // Constructor injection
    public SecondServiceController(SecondService secondService) {
        this.secondService = secondService;
    }

    /**
     * Method is used to provide dummy records.
     * @return instance of {@link ResponseEntity<CompletableFuture>}
     * @author SBisaria
     */
    @GetMapping("/getRecords")
    @TimeLimiter(name = "timeLimiterForServiceC", fallbackMethod = "fallBackResponse")
    public ResponseEntity<String> getRecords() {
        return new ResponseEntity<>(secondService.fetchDataFromServiceC().join(), HttpStatus.OK);
    }

    /**
     * Method is used in case of timeout received from another service call.
     * @return instance of {@link CompletableFuture}
     * @author SBisaria
     */
    public ResponseEntity<CompletableFuture<String>> fallBackResponse() {
        return new ResponseEntity<>(CompletableFuture.supplyAsync(() -> "Dummy response fetch."), HttpStatus.OK);
    }



}
