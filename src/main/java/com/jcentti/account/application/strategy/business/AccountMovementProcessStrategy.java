package com.jcentti.account.application.strategy.business;

import com.jcentti.account.domain.model.Account;
import reactor.core.publisher.Mono;

public interface AccountMovementProcessStrategy {
    Mono<Account> processMovement(Account account);

    Account.AccountType getAccountType();
}
