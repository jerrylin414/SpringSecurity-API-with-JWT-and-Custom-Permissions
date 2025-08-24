package com.lzy.jshow.aspect;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TestAspectSerice {
    private static final Logger logger = LogManager.getLogger(TestAspectSerice.class);

    @Before("@annotation(com.lzy.jshow.aspect.TestAspect)")
    public void beforeSendMail(JoinPoint joinPoint) throws Exception {
        System.out.println("ANNNN Before");
    }

    @After("@annotation(com.lzy.jshow.aspect.TestAspect)")
    public void afterSendMail(JoinPoint joinPoint) throws Exception {
        System.out.println("ANNNN After");
    }
}
