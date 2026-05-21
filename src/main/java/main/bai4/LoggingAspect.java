package main.bai4;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @AfterThrowing(
            pointcut = "execution(* com.elearning.service.*.*(..))",
            throwing = "ex"
    )
    public void logException(JoinPoint joinPoint, Exception ex) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("===== ERROR LOG =====");
        System.out.println("Method: " + methodName);
        System.out.println("Exception: " + ex.getClass().getSimpleName());
        System.out.println("Message: " + ex.getMessage());
        System.out.println("=====================");
    }
}