package main.bai5;

import com.crypto.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(
            TransactionService transactionService
    ) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public String transaction(
            @RequestParam String walletAddress,
            @RequestParam double amount
    ) {
        return transactionService.performTransaction(
                walletAddress,
                amount
        );
    }
}