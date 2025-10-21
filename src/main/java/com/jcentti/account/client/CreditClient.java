package com.jcentti.account.client;

import com.jcentti.account.client.dto.response.CreditCardResponseDTO;
import com.jcentti.account.client.dto.response.CreditResponseDTO;
import org.springframework.cloud.client.circuitbreaker.ReactiveCircuitBreakerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;

public class CreditClient {
    private final WebClient webClient;
    private final ReactiveCircuitBreakerFactory circuitBreakerFactory;

    public CreditClient(WebClient.Builder webClientBuilder, ReactiveCircuitBreakerFactory circuitBreakerFactory,
            String baseUrl) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public Flux<CreditCardResponseDTO> getCreditCardsByCardHolderId(String cardHolderId) {
        return circuitBreakerFactory.create("creditClient").run(webClient.get()
                .uri("/credit-cards/customer/" + cardHolderId)
                .retrieve()
                .bodyToFlux(CreditCardResponseDTO.class),
                throwable -> Flux.error(new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                        "Credit service unavailable", throwable)));
    }

    public Flux<CreditResponseDTO> getCreditsByCreditHolderId(String creditHolderId) {
        return circuitBreakerFactory.create("creditClient").run(webClient.get()
                .uri("/credits/customer/" + creditHolderId)
                .retrieve()
                .bodyToFlux(CreditResponseDTO.class),
                throwable -> Flux.error(new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                        "Credit service unavailable", throwable)));
    }
}
