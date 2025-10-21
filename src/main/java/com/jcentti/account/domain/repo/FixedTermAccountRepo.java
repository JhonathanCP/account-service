package com.jcentti.account.domain.repo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.jcentti.account.domain.model.accountInheritance.FixedTermAccount;

import reactor.core.publisher.Mono;

@Repository
public interface FixedTermAccountRepo extends ReactiveMongoRepository<FixedTermAccount, String> {
    Mono<FixedTermAccount> findByAccountNumber(String accountNumber);
}
