package com.myimdb.searchbook.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(public String com.myimdb.searchbook.controller.BookController.getHello())")
    public void logBefore() {
        System.out.println("Request received");
    }

    @Before("execution(public String com.myimdb.searchbook.controller.BookController.getBye())")
    public void byeBefore() {
        System.out.println("Buy Request received");
    }
}
