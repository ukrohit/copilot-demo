package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.demo.interfaces.NotificationService;

@Service
public class EmailNotificationService implements NotificationService {
    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);

    @Override
    public void send(String to, String subject, String body) {
        log.info("Email sent to {}: {} - {}", to, subject, body);
    }
}
