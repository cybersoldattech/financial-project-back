package com.finance.account_service.event;

import com.finance.account_service.config.RabbitMqConfig;
import com.finance.account_service.model.Transaction;
import com.finance.account_service.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionEventListener {

    private final AccountService accountService;

    @RabbitListener(queues = RabbitMqConfig.QUEUE_NAME)
    public void handle(Transaction event) {
        System.out.println("This message will print to the console.");
        System.out.println(event);
        accountService.applyTransaction(event);
    }
}

