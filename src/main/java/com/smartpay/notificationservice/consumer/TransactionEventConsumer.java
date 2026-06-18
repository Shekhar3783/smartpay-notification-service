package com.smartpay.notificationservice.consumer;

import com.smartpay.notificationservice.event.TransactionCreatedEvent;
import com.smartpay.notificationservice.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TransactionEventConsumer {

    private final NotificationService notificationService;

    public TransactionEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "transaction-created",groupId = "notification-group")
    public void consume(TransactionCreatedEvent event){
        log.info("=================================");
        log.info("EVENT RECEIVED");
        log.info("Transaction Id : {}", event.getTransactionId());
        log.info("User Id        : {}", event.getUserId());
        log.info("Amount         : {}", event.getAmount());
        log.info("Merchant       : {}", event.getMerchantName());
        log.info("=================================");
        System.out.println("event "+event);
        notificationService.sendNotification(event);
    }
}
