package com.jcentti.account.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "accounts")
public abstract class Account {
    @Id
    private String id;
    private String accountNumber;
    private BigDecimal balance;
    private String customerId;
    private AccountType accountType;
    private LocalDateTime createdAt;

    private Integer movementsThisMonth;

    private Integer maxMovementsFeeFreeThisMonth;
    private Boolean isCommissionFeeActive;
    private BigDecimal movementCommissionFee;

    public enum AccountType {
        SAVINGS, CHECKING, FIXED_TERM
    }
}
