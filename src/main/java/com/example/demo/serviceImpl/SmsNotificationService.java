package com.example.demo.serviceImpl;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.demo.interfaces.NotificationService;

@Service
public class SmsNotificationService implements NotificationService {
    private static final Logger log = LoggerFactory.getLogger(SmsNotificationService.class);

    @Override
    public void send(String to, String subject, String body) {
        log.info("SMS sent to {}: {}", to, body);
    }
}
