package com.mst.aop;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
		//execute before method Customer.addCustomer only 
		@Before("execution(* com.mst.model.Customer.addCustomer(..))")
		public void logBefore(JoinPoint joinPoint) {
			
			System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@"); 
					System.out.println("logBefore() is running!"); 
					System.out.println("MST Spring : " + 
					joinPoint.getSignature().getName()); 
					System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@"); 
			
		}
		
		//execute after all class customer methods 
		@After("execution(* com.mst.model.Customer.*(..))")
		public void logAfter(JoinPoint joinPoint) {
			
			System.out.println("*********************************************************"); 
					System.out.println("logAfter() is running!"); 
					System.out.println(" : " + 
					joinPoint.getSignature().getName()); 
					System.out.println("*********************************************************"); 
			
		}
		@AfterReturning(pointcut ="execution(* com.mst.model.Customer.addCustomerReturnValue(..))" ,returning= "result")
		public void logAfterReturning(JoinPoint joinPoint, Object result) {
			System.out.println("----------------------------------------------------"); 
			System.out.println("logAfterReturning() is running!"); 
			System.out.println("the  : " + 
			joinPoint.getSignature().getName()); 
			System.out.println("Method returned value is : " + 
			result); 
			System.out.println("----------------------------------------------------"); 
		}
		
		@AfterThrowing(pointcut = "execution(* com.mst.model.Customer.addCustomerThrwException(..))",throwing = "error")
		public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
			System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++"); 
					System.out.println("logAfterThrowing() is running!"); 
					System.out.println("the : " + 
					joinPoint.getSignature().getName()); 
					System.out.println("Exception : " + error); 
					System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++"); 
			
		}
		
		@Around("execution(* com.mst.model.Customer.addCustomerAround(..))")
		public void logAround(ProceedingJoinPoint joinPoint) throws Throwable {
			
			System.out.println("/////////////////////////////////////////////////////////"); 
					System.out.println("logAround() is running!"); 
					System.out.println("MST Around method : " + 
					joinPoint.getSignature().getName()); 
					System.out.println("MST Around arguments : " + 
					Arrays.toString(joinPoint.getArgs())); 
					System.out.println("Around before is running!"); 
					joinPoint.proceed(); //continue on the intercepted method 
					System.out.println("Around after is running!"); 
					System.out.println("/////////////////////////////////////////////////////////");  
		}
}
