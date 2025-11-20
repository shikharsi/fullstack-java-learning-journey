package com.shikhar.spring_boot_rest.aop;



import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LoggingAspect{
    private static final Logger LOGGER =LoggerFactory.getLogger(LoggingAspect.class);

    // return-type class-name.method-name(args)

    // @Before("execution(* com.shikhar.spring_boot_rest.service.JobService.*(..))")
    // public void logMethodCall(){
    //     LOGGER.info("Method Called");
    // }

    // @Before("execution(* com.shikhar.spring_boot_rest.service.JobService.getJob(..))")
    // public void logMethodCall(JoinPoint jp){
    //     LOGGER.info("Method Called"+ jp.getSignature().getName());
    // }

    @Before("execution(* com.shikhar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.shikhar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method Called "+ jp.getSignature().getName());
    }


    //Finally
    @After("execution(* com.shikhar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.shikhar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodExec(JoinPoint jp){
        LOGGER.info("Method Executed "+ jp.getSignature().getName());
    }

    //Usful for find error in function
    @AfterThrowing("execution(* com.shikhar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.shikhar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodCrash(JoinPoint jp){
        LOGGER.info("Method Have issues "+ jp.getSignature().getName());
    }

    // It will only execute after successfullt complete the function
    @AfterReturning("execution(* com.shikhar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.shikhar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodSuccess(JoinPoint jp){
        LOGGER.info("Method Executed Successfully "+ jp.getSignature().getName());
    }
}