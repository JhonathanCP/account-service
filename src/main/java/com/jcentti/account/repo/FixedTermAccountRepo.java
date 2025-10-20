package com.jcentti.account.repo;

import com.jcentti.account.model.accountInheritance.FixedTermAccount;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface FixedTermAccountRepo extends ReactiveMongoRepository<FixedTermAccount, String> {
    Mono<FixedTermAccount> findByAccountNumber(String accountNumber);
}
