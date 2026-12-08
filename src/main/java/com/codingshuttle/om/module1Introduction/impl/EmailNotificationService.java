package com.codingshuttle.om.module1Introduction.impl;

import com.codingshuttle.om.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;

import org.springframework.stereotype.Component;

//@Primary
@Qualifier("emailNotify")
//@ConditionalOnProperty(name = "notification.type", havingValue = "email")
@Component
public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String msg) {
        System.out.println("Email sending..." + msg);
    }
}