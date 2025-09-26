package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.After;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class loggingaspect {

    // Log before any method in trainservice is called
    @Before("execution(* com.example.demo.service.trainservice.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("[LOG] Starting method: " + joinPoint.getSignature().getName());
    }

    // Log after any method in trainservice finishes
    @After("execution(* com.example.demo.service.trainservice.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("[LOG] Finished method: " + joinPoint.getSignature().getName());
    }
}

