package com.jcentti.account.model.accountInheritance;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.jcentti.account.model.Account;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FixedTermAccount extends Account {

    private LocalDate allowedWithdrawal;

    public FixedTermAccount(String id, String accountNumber, BigDecimal balance, String customerId,
            AccountType accountType, LocalDateTime createdAt, Integer movementsThisMonth,
            Integer maxMovementsFeeFreeThisMonth, Boolean isCommissionFeeActive, BigDecimal movementCommissionFee,
            LocalDate allowedWithdrawal) {
        super(id, accountNumber, balance, customerId, accountType, createdAt, movementsThisMonth,
                maxMovementsFeeFreeThisMonth, isCommissionFeeActive, movementCommissionFee);
        this.allowedWithdrawal = allowedWithdrawal;
    }
}
