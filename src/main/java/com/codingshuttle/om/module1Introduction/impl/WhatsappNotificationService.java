package com.codingshuttle.om.module1Introduction.impl;

import com.codingshuttle.om.module1Introduction.NotificationService;

public class WhatsappNotificationService implements NotificationService {


    @Override
    public void send(String msg) {
        System.out.println("Whats app Sending msg..." + msg);
    }
}
