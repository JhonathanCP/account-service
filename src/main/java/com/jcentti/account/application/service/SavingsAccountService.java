package com.jcentti.account.application.service;

import com.jcentti.account.model.SavingsAccountRequest;
import com.jcentti.account.model.SavingsAccountResponse;
import reactor.core.publisher.Mono;

public interface SavingsAccountService {
    Mono<SavingsAccountResponse> createSavingsAccount(SavingsAccountRequest savingsAccountRequest);

    Mono<SavingsAccountResponse> updateSavingsAccountByAccountNumber(String accountNumber,
            SavingsAccountRequest savingsAccountRequest);
}
