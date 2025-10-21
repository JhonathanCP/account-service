package com.jcentti.account.domain.repo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.jcentti.account.domain.model.DebitCard;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface DebitCardRepo extends ReactiveMongoRepository<DebitCard, String> {
    Mono<DebitCard> findByDebitCardNumber(String debitCardNumber);

    Mono<Void> deleteByDebitCardNumber(String debitCardNumber);

    Flux<DebitCard> findByCardHolderId(String cardHolderId);
}
