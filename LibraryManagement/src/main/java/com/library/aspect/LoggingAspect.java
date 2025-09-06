package com.library.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	@Before("execution(* com.library.service.*.*(..))")
	public void beforeServiceMethods(JoinPoint joinPoint) {
		System.out.println("[AOP BEFORE] " + joinPoint.getSignature().getName() + " is about to execute.");
	}
	@After("execution(* com.library.service.*.*(..))")
	public void afterServiceMethods(JoinPoint joinPoint) {
		System.out.println("[AOP AFTER] " + joinPoint.getSignature().getName() + " just finished.");
	}
	@AfterReturning(pointcut = "execution(* com.library.service.*.*(..))", returning = "result")
	public void afterReturning(JoinPoint joinPoint, Object result) {
		System.out.println("[AOP AFTER RETURNING] " + joinPoint.getSignature().getName() + " returned successfully.");
	}
	@AfterThrowing(pointcut = "execution(* com.library.repository.*.*(..))", throwing  = "ex")
	public void afterThrowing(JoinPoint joinPoint, Throwable ex) {
		System.out.println("[AOP AFTER THROWING] " + joinPoint.getSignature().getName() + ": " + ex);
	}
}


    
  


    
        

        

       
   

