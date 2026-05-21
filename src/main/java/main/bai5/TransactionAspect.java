package main.bai5;
import com.crypto.exception.HighRiskException;
import com.crypto.exception.InvalidAddressException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {
    @Around("execution(* com.crypto.service.TransactionService.performTransaction(..))")
    public Object validateAndMonitor(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        Object[] args = joinPoint.getArgs();

        String walletAddress = (String) args[0];
        double amount = (double) args[1];

        System.out.println("LOG: Bắt đầu kiểm tra giao dịch");

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Số tiền không được âm"
            );
        }

        if (walletAddress == null ||
                walletAddress.trim().length() < 5) {
            throw new InvalidAddressException(
                    "Địa chỉ ví không hợp lệ"
            );
        }

        if (amount > 10000) {
            throw new HighRiskException(
                    "Giao dịch vượt ngưỡng 10,000 USD. Cần duyệt thủ công"
            );
        }

        Object result = joinPoint.proceed();
        System.out.println("LOG: Giao dịch hoàn tất");
        return result;
    }
}