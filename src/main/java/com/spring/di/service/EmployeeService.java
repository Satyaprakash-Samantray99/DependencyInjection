package com.spring.di.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.spring.di.repository.EmployeeRepository;

@Service   // Singleton Bean (default)
public class EmployeeService {
  
    private NotificationService notificationService;
    private EmployeeRepository employeeRepository;
    
    // <-- Constructor Dependency Injection
    // <-- @Qualifier selects EmailNotification
    
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository,
        @Qualifier("email") NotificationService notificationService) { 
      
      this.notificationService = notificationService;
      this.employeeRepository = employeeRepository;
    }
    
    public void addEmployee() {
      employeeRepository.saveEmployee();
      notificationService.sendNotification();
      System.out.println("Employee added successfully.");
    }
    
    
}
