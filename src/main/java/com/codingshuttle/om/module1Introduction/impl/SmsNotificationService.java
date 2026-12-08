package com.codingshuttle.om.module1Introduction.impl;

import com.codingshuttle.om.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;

import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("smsNotify")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
public class SmsNotificationService implements NotificationService {


    @Override
    public void send(String msg) {
        System.out.println("Sms sending...." + msg);
    }
}
