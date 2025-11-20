package com.shikhar.spring_boot_rest.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution(* com.shikhar.spring_boot_rest.service.JobService.getJob(..)) && args(postId)")
    public Object validateAndUpdate(ProceedingJoinPoint jp, int postId) throws Throwable{
        if(postId<0){
            LOGGER.info("Post id is negative, Updating it...");
            postId=-postId;
            LOGGER.info("New Value is : "+postId);
        }
        
        Object ob=jp.proceed(new Object[]{postId});
        
        return ob;
    }
}
