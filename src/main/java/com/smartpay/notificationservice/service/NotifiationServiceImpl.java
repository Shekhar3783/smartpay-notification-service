package com.smartpay.notificationservice.service;

import com.smartpay.notificationservice.event.TransactionCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotifiationServiceImpl implements NotificationService{

    @Override
    public void sendNotification(TransactionCreatedEvent event) {
        log.info(
                "SMS SENT -> Transaction of ₹{} at {}",
                event.getAmount(),
                event.getMerchantName()
        );
    }
}
