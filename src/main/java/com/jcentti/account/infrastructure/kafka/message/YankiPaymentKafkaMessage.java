package com.jcentti.account.infrastructure.kafka.message;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class YankiPaymentKafkaMessage {
    String senderDebitCardNumber;
    String receiverDebitCardNumber;
    BigDecimal amount;
}
