package com.spring.di.component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


@Component
@Scope("prototype")
public class EmployeeComponent {

    @PostConstruct
    public void init() {
        System.out.println("EmployeeComponent Initialized");
    }

    public void display(Object objectHashCode) {
        System.out.println("Employee Component Working and called By : " + objectHashCode);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("EmployeeComponent Destroyed");
    }

}