package com.jcentti.account.application.service;

import com.jcentti.account.model.FixedTermAccountRequest;
import com.jcentti.account.model.FixedTermAccountResponse;
import reactor.core.publisher.Mono;

public interface FixedTermAccountService {
    Mono<FixedTermAccountResponse> createFixedTermAccount(FixedTermAccountRequest fixedTermAccountRequest);

    Mono<FixedTermAccountResponse> updateFixedTermAccountByAccountNumber(String accountNumber,
            FixedTermAccountRequest fixedTermAccountRequest);
}
