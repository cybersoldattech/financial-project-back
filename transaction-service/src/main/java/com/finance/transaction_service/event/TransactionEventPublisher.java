package com.finance.transaction_service.event;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publishTransactionCreated(Object event) {
        rabbitTemplate.convertAndSend(
                "finance.exchange",
                "transaction.created",
                event
        );
    }
}