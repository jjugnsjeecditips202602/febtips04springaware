package io.github.futokiyo.febtips04springaware.aop.interceptor;

import io.github.futokiyo.febtips04springaware.aop.Logging;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
//@Component
public class LoggingInterceptor {
	
	private static Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);
	
    @Around("@annotation(logging)")
    public Object doInterceptor(ProceedingJoinPoint joinPoint, Logging logging) throws Throwable {


        Signature signature = joinPoint.getSignature();
        String clazzName = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();
        //if(true){throw new IllegalStateException();}
    	logger.info("{}#{} start.", clazzName, methodName);
        return joinPoint.proceed();
    }
}
