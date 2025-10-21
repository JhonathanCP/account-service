package com.jcentti.account.application.service;

import com.jcentti.account.model.CheckingAccountRequest;
import com.jcentti.account.model.CheckingAccountResponse;
import reactor.core.publisher.Mono;

public interface CheckingAccountService {
    Mono<CheckingAccountResponse> createCheckingAccount(CheckingAccountRequest checkingAccountRequest);

    Mono<CheckingAccountResponse> updateCheckingAccountByAccountNumber(String accountNumber,
            CheckingAccountRequest checkingAccountRequest);
}
