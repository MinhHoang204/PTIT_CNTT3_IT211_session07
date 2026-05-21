package main.bai5;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public String performTransaction(
            String walletAddress,
            double amount
    ) {
        return "Giao dịch thành công";
    }
}