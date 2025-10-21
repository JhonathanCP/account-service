package com.jcentti.account.application.service.impl;

import com.jcentti.account.application.mapper.FixedTermAccountMapper;
import com.jcentti.account.domain.model.Account;
import com.jcentti.account.domain.model.accountInheritance.FixedTermAccount;
import com.jcentti.account.model.FixedTermAccountRequest;
import com.jcentti.account.model.FixedTermAccountResponse;
import com.jcentti.account.domain.repo.FixedTermAccountRepo;
import com.jcentti.account.application.service.FixedTermAccountService;
import com.jcentti.account.infrastructure.config.AccountUtils;
import com.jcentti.account.infrastructure.config.CustomerValidation;
import com.jcentti.account.client.CustomerClient;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class FixedTermAccountServiceImpl implements FixedTermAccountService {
        private final CustomerClient customerClient;
        private final AccountUtils accountUtils;
        private final FixedTermAccountRepo fixedTermAccountRepository;
        private final FixedTermAccountMapper fixedTermAccountMapper;
        private final CustomerValidation customerValidation;

        @Override
        public Mono<FixedTermAccountResponse> createFixedTermAccount(FixedTermAccountRequest fixedTermAccountRequest) {
                log.info("Creating a new account for customer Id: {}", fixedTermAccountRequest.getCustomerId());
                return customerClient.getCustomerById(fixedTermAccountRequest.getCustomerId())
                                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND,
                                                "Customer with dni: " + fixedTermAccountRequest.getCustomerId()
                                                                + " not found")))
                                .flatMap(customer -> {
                                        if (customer.getIsVip() || customer.getIsPyme())
                                                return customerValidation.validateCreditCardExists(customer); // Validate
                                                                                                              // if
                                                                                                              // customer
                                                                                                              // has
                                                                                                              // Credit
                                                                                                              // Cards
                                        return customerValidation.validateIfCustomerHasOverDueDebt(customer); // Validate
                                                                                                              // if
                                                                                                              // Customer
                                                                                                              // has
                                                                                                              // overdue
                                                                                                              // debts
                                })
                                .flatMap(customer -> switch (customer.getCustomerType()) {
                                        case PERSONAL -> customerValidation
                                                        .personalCustomerValidation(customer,
                                                                        Account.AccountType.FIXED_TERM)
                                                        .then(Mono.just(customer));
                                        case BUSINESS -> customerValidation
                                                        .businessCustomerValidation(Account.AccountType.FIXED_TERM)
                                                        .then(Mono.just(customer));
                                })
                                .flatMap(customer -> fixedTermAccountRepository.save(
                                                fixedTermAccountMapper.mapToFixedTermAccount(fixedTermAccountRequest)))
                                .flatMap(fixedTermAccount -> accountUtils.handleInitialDeposit(fixedTermAccount,
                                                fixedTermAccountRequest.getBalance()))
                                .map(fixedTermAccountMapper::mapToFixedTermAccountResponse)
                                .doOnSuccess(fixedTermAccountResponse -> log.info(
                                                "Fixed Term Account created successfully: {}",
                                                fixedTermAccountResponse))
                                .doOnError(throwable -> log.error("Error creating Fixed Term Account: {}",
                                                throwable.getMessage()));
        }

        @Override
        public Mono<FixedTermAccountResponse> updateFixedTermAccountByAccountNumber(String accountNumber,
                        FixedTermAccountRequest fixedTermAccountRequest) {
                log.info("Updating FixedTerm account with account number: {}", accountNumber);
                return fixedTermAccountRepository.findByAccountNumber(accountNumber)
                                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND,
                                                "Fixed Term Account with account number: " + accountNumber
                                                                + " not found")))
                                .flatMap(existingFixedTermAccount -> fixedTermAccountRepository.save(
                                                updateFixedTermAccountFromRequest(existingFixedTermAccount,
                                                                fixedTermAccountRequest)))
                                .map(fixedTermAccountMapper::mapToFixedTermAccountResponse)
                                .doOnSuccess(fixedTermAccountResponse -> log.info(
                                                "Fixed Term Account updated successfully: {}",
                                                fixedTermAccountResponse))
                                .doOnError(throwable -> log.error("Error updating Fixed Term Account: {}",
                                                throwable.getMessage()));
        }

        private FixedTermAccount updateFixedTermAccountFromRequest(FixedTermAccount existingFixedTermAccount,
                        FixedTermAccountRequest fixedTermAccountRequest) {
                FixedTermAccount fixedTermAccount = fixedTermAccountMapper
                                .mapToFixedTermAccount(fixedTermAccountRequest);
                fixedTermAccount.setAccountNumber(existingFixedTermAccount.getAccountNumber());
                fixedTermAccount.setId(existingFixedTermAccount.getId());
                fixedTermAccount.setCreatedAt(existingFixedTermAccount.getCreatedAt());
                return fixedTermAccount;
        }
}
