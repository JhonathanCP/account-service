package com.jcentti.account.domain.repo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.jcentti.account.domain.model.accountInheritance.CheckingAccount;

import reactor.core.publisher.Mono;

@Repository
public interface CheckingAccountRepo extends ReactiveMongoRepository<CheckingAccount, String> {
    Mono<CheckingAccount> findByAccountNumber(String accountNumber);
}
