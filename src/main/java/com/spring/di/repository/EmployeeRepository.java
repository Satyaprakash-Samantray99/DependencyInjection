package com.spring.di.repository;

import org.springframework.stereotype.Repository;

/**
 * @Repository This class interact with Database
 */
@Repository
public class EmployeeRepository {
  
 public void saveEmployee() {
   System.out.println("Employee saved into Database.. ");
 }
  
  
}
