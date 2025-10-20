package com.jcentti.account.repo;

import com.jcentti.account.model.accountInheritance.SavingsAccount;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface SavingsAccountRepo extends ReactiveMongoRepository<SavingsAccount, String> {
    Mono<SavingsAccount> findByAccountNumber(String accountNumber);
}
