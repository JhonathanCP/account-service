package com.jcentti.account.repo;

import com.jcentti.account.model.accountInheritance.CheckingAccount;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface CheckingAccountRepo extends ReactiveMongoRepository<CheckingAccount, String> {
    Mono<CheckingAccount> findByAccountNumber(String accountNumber);
}
