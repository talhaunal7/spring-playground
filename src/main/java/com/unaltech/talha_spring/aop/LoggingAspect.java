package com.unaltech.talha_spring.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(public * com.unaltech.talha_spring.service..*(..))")
    public void anyServiceMethod() {
    }

    @Before("anyServiceMethod()")
    public void logBefore(JoinPoint jp) {
        System.out.println("[@Before] " + jp.getSignature()
                + " args=" + Arrays.toString(jp.getArgs()));
    }

    @After("anyServiceMethod()")
    public void logAfter(JoinPoint jp) {
        System.out.println("[@After] " + jp.getSignature());
    }

    @AfterThrowing(pointcut = "anyServiceMethod()", throwing = "ex")
    public void logAfterThrowing(JoinPoint jp, Throwable ex) {
        System.out.println("[@AfterThrowing] " + jp.getSignature()
                + " threw " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
    }

}
