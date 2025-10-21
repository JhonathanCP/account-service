package com.jcentti.account.domain.model.accountInheritance;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.jcentti.account.domain.model.Account;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CheckingAccount extends Account {

    private BigDecimal maintenanceFee;
    private List<String> holders;
    private List<String> authorizedSigners;

    public CheckingAccount(
            String id, String accountNumber, BigDecimal balance, String customerId,
            AccountType accountType, LocalDateTime createdAt, Integer movementsThisMonth,
            Integer maxMovementsFeeFreeThisMonth, Boolean isCommissionFeeActive, BigDecimal movementCommissionFee,
            BigDecimal maintenanceFee) {
        super(id, accountNumber, balance, customerId, accountType, createdAt, movementsThisMonth,
                maxMovementsFeeFreeThisMonth, isCommissionFeeActive, movementCommissionFee);
        this.maintenanceFee = maintenanceFee;
    }
}
