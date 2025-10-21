package com.jcentti.account.infrastructure.kafka.message;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountNumberAssociationKafkaMessage {
    private String bootCoinWalletId;
    private String accountNumber;
}
