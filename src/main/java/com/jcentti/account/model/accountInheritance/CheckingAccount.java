package com.jcentti.account.model.accountInheritance;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.jcentti.account.model.Account;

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
