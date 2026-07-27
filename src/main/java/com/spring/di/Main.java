package com.spring.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.spring.di.component.EmployeeComponent;
import com.spring.di.config.AppConfig;
import com.spring.di.service.EmployeeService;

public class Main {

  public static void main(String[] args) {
    ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
    EmployeeService employeeService = context.getBean(EmployeeService.class);
    employeeService.addEmployee();
    
    System.out.println();
   // @prototype will create new Object each time when we create object
    EmployeeComponent employeeComponent1 = context.getBean(EmployeeComponent.class);
    EmployeeComponent employeeComponent2 = context.getBean(EmployeeComponent.class);
    
    System.out.println();
    
    System.out.println("Prototype Scope:");
    
    /*
     *  @prototype will create new Object each time when we create object 
     *  thats why different object called display method
     */
    
    employeeComponent1.display(employeeComponent1);
    employeeComponent2.display(employeeComponent2);
    
    System.out.println(employeeComponent1);
    System.out.println(employeeComponent2);
    
    System.out.println();
    
    String company = context.getBean("companyName",String.class);
    System.out.println("Company name : " + company);
    
  }

}
