package com.spring.di.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * @Service - service class used for Business Logic
 **/

@Service
@Qualifier("email")
public class EmailNotificaton implements NotificationService {

  @Override
  public void sendNotification() {
    System.out.println("Email Notification Send..");
  }

}
