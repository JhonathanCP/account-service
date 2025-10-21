package com.jcentti.account.domain.repo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.jcentti.account.domain.model.accountInheritance.SavingsAccount;

import reactor.core.publisher.Mono;

@Repository
public interface SavingsAccountRepo extends ReactiveMongoRepository<SavingsAccount, String> {
    Mono<SavingsAccount> findByAccountNumber(String accountNumber);
}
