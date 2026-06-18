package com.smartpay.notificationservice.service;

import com.smartpay.notificationservice.event.TransactionCreatedEvent;

public interface NotificationService {

    void sendNotification(TransactionCreatedEvent event);
}
