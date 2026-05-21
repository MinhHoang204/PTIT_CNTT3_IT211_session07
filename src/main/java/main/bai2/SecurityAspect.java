package main.bai2;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private String currentUserRole = "VIP";
    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            String methodName = joinPoint.getSignature().getName();
            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");
            throw new RuntimeException(
                    "User không có quyền thực thi phương thức: " + methodName
            );
        }
    }
}