package com.spring.di.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * @Configuration mark the class as configuration class
 * @ComponentScan("com.spring.di") it scan the  base package 
 */

@Configuration
@ComponentScan("com.spring.di")
public class AppConfig {

  @Bean                      // <-- @Bean is create a bean explicitly
  public String companyName() {
      return "Think n Sollution ";
  }
  
}
