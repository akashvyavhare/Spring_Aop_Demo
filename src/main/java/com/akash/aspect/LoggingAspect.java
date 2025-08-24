package com.akash.aspect;


import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	private static final  Logger logger = LogManager.getLogger(LoggingAspect.class);
	
	@Before("execution(* com.akash..*(..))")
	public void beforeLoggingAdvice(JoinPoint joinPoint) {
	    logger.info("Calling - {} with Input - {}", joinPoint.getSignature(), Arrays.toString(joinPoint.getArgs()));
	}

//	@After("execution(* com.akash..*(..))")
//	public void afterLoggingAdvice(JoinPoint joinPoint) {
//	    logger.info("Exiting.. from - {}", joinPoint.getSignature());
//	}
	
	@AfterReturning(pointcut = "execution(* com.akash..*(..))", returning="result")
	public void afterReturnnigLoggingAdvice(JoinPoint joinPoint, Object result) {
	    logger.info("Exiting.. from - {} with Result - {}", joinPoint.getSignature(), result);
	}
	
	@AfterThrowing(pointcut = "execution(* com.akash..*(..))", throwing="ex")
	public void afterThrowingLoggingAdvice(JoinPoint joinPoint, Exception ex) {
	    logger.error("Exiting.. from - {} with Exception - {}", joinPoint.getSignature(), ex.getMessage());
	}
	
}
