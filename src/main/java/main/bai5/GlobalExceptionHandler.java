package main.bai5;

import com.crypto.dto.ErrorResponse;
import com.crypto.exception.HighRiskException;
import com.crypto.exception.InvalidAddressException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({
            HighRiskException.class,
            InvalidAddressException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<ErrorResponse> handleBadRequest(
            Exception ex
    ) {

        ErrorResponse error = new ErrorResponse(
                400,
                ex.getMessage()
        );

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST
        );
    }
}