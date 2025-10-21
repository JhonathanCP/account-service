package com.jcentti.account.client;

import com.jcentti.account.client.dto.response.CustomerResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.circuitbreaker.ReactiveCircuitBreakerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

@Slf4j
public class CustomerClient {
    private final WebClient webClient;
    private final ReactiveCircuitBreakerFactory circuitBreakerFactory;

    public CustomerClient(WebClient.Builder webClientBuilder, ReactiveCircuitBreakerFactory circuitBreakerFactory,
            String baseUrl) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public Mono<CustomerResponseDTO> getCustomerById(String id) {
        Mono<CustomerResponseDTO> customerResponseMono = webClient.get()
                .uri("/" + id)
                .retrieve()
                .bodyToMono(CustomerResponseDTO.class)
                .onErrorResume(WebClientResponseException.NotFound.class, ex -> Mono.empty());

        return circuitBreakerFactory.create("customerClient").run(customerResponseMono,
                throwable -> {
                    log.error(throwable.getMessage());
                    return Mono.error(new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                            "Customer service unavailable", throwable));
                });
    }
}
