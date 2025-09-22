package com.fitness.activityService.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientException;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserValidationService {
    private final WebClient userServiceWebClient;

    public boolean validateUser(String userId) {
        log.info("Calling User Validation API for userId: {}", userId);
        try{
            return userServiceWebClient.get()
                    .uri("/api/users/{userId}/validate", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
        }
        catch (WebClientResponseException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND)
                throw new RuntimeException("User not found: " + userId);
            else if (e.getStatusCode() == HttpStatus.BAD_REQUEST)
                throw new RuntimeException("Invalid Request: " + userId);
        }
           return  false;
    }

//    public boolean validateUser(String userId) {
//        log.info("Calling User Validation API for userId: {}", userId);
//        try {
//            Boolean result = userServiceWebClient.get()
//                    .uri(uriBuilder -> uriBuilder.path("/api/users/{userId}/validate").build(userId))
//                    .retrieve()
//                    .onStatus(HttpStatusCode::is4xxClientError, resp -> {
//                        if (resp.statusCode() == HttpStatus.NOT_FOUND) {
//                            return Mono.error(new RuntimeException("User not found: " + userId));
//                        }
//                        return Mono.error(new RuntimeException("Invalid request for userId: " + userId));
//                    })
//                    .onStatus(HttpStatusCode::is5xxServerError,
//                            resp -> Mono.error(new RuntimeException("User service unavailable")))
//                    .bodyToMono(Boolean.class)
//                    .timeout(Duration.ofSeconds(5))
//                    .defaultIfEmpty(Boolean.FALSE) // handle empty body -> false
//                    .block();
//
//            return Boolean.TRUE.equals(result);
//        }
//        catch (WebClientRequestException e) {
//            // DNS/connection/timeouts (e.g., NXDOMAIN, refused, etc.)
//            throw new RuntimeException("Could not reach user service (network/DNS): " + e.getMessage(), e);
//        }
//        catch (WebClientResponseException e) {
//            // Should be covered by onStatus, but keep as a safety net
//            throw new RuntimeException("User service error: " + e.getStatusCode(), e);
//        }
//    }

//
}
