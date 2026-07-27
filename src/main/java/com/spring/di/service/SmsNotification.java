package com.spring.di.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("sms")
public class SmsNotification implements NotificationService {

  @Override
  public void sendNotification() {
    System.out.println("Sms Notification Send..");
    
  }

}
