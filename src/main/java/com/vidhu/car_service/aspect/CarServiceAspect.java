package com.vidhu.car_service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class CarServiceAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(CarServiceAspect.class);


    @AfterThrowing(pointcut = "execution(* com.vidhu.car_service.service.CarService.*(..))",
            throwing="ex")
    public void logException(JoinPoint jp,Exception ex){
        System.out.println("Exception");
        LOGGER.warn("Exception in {}: {}", jp.getSignature().toShortString(), ex.getMessage());
    }

    @AfterReturning("execution(* com.vidhu.car_service.service.CarService.*(..))")
    public void logSuccess(JoinPoint jp){
        System.out.println("Executed");
        LOGGER.info("Executed : {}", jp.getSignature().toShortString());
    }
}
