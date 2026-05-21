package com.restaurant.ex5_ss7.aspect;

import com.restaurant.ex5_ss7.dto.TransactionRequest;
import com.restaurant.ex5_ss7.exception.HighRiskException;
import com.restaurant.ex5_ss7.exception.InvalidAddressException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {

    @Before(
            "execution(* com.restaurant.ex5_ss7.service.TransactionService.performTransaction(..))"
    )
    public void validateTransaction(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        TransactionRequest request = (TransactionRequest) args[0];

        System.out.println("===== TRANSACTION LOG =====");
        System.out.println("Wallet: " + request.getWalletAddress());
        System.out.println("Amount: " + request.getAmount());

        // kiểm tra tiền âm
        if (request.getAmount() < 0) {
            throw new RuntimeException(
                    "Số tiền không được âm"
            );
        }

        // kiểm tra ví
        if (request.getWalletAddress() == null
                || request.getWalletAddress().length() < 5) {

            throw new InvalidAddressException(
                    "Địa chỉ ví không hợp lệ"
            );
        }

        // giao dịch lớn
        if (request.getAmount() > 10000) {

            throw new HighRiskException(
                    "Giao dịch vượt quá 10,000 USD - cần duyệt thủ công"
            );
        }
    }
}