package com.jcentti.account.infrastructure.kafka.message;

import lombok.*;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DebitCardAssociationKafkaMessage {
    private String yankiId;
    private String debitCardNumber;
}
