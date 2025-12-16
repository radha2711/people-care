package com.care.people.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    // Define where to apply the advice (pointcut)
    @Pointcut("execution(* com.example.service.*.*(..))")
    public void serviceMethods() {}

    // Define what to do (advice)
    @Before("serviceMethods()")
    public void logBefore(JoinPoint jp) {
        System.out.println("Before method: " + jp.getSignature());
    }

    @Around("serviceMethods()")
    public Object logExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.proceed(); // execute the actual method
        long duration = System.currentTimeMillis() - start;

        System.out.println(pjp.getSignature() + " executed in " + duration + " ms");
        return result;
    }
}

