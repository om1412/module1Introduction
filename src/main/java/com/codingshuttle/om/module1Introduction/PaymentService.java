package com.codingshuttle.om.module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class PaymentService {
    public void pay() {
        System.out.println("Paying....");
    }

    @PostConstruct
    public void afterInit() {
        System.out.println("Before Paying....");
    }

    @PreDestroy
    public void beforeDestroy() {
        System.out.println("After Payment is done....");
    }
}
