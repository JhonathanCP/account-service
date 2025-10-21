package com.jcentti.account.domain.repo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.jcentti.account.domain.model.Account;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface AccountRepo extends ReactiveMongoRepository<Account, String> {
    Mono<Account> findByAccountNumber(String accountNumber);

    Mono<Account> findByCustomerIdAndAccountType(String customerId, Account.AccountType accountType);

    Mono<Void> deleteByAccountNumber(String accountNumber);

    Flux<Account> findByCustomerId(String customerId);
}
