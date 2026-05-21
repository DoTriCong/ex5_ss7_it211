package com.restaurant.ex5_ss7.service;

import com.restaurant.ex5_ss7.dto.TransactionRequest;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(TransactionRequest request) {

        return "Giao dịch thành công | Ví nhận: "
                + request.getWalletAddress()
                + " | Số tiền: "
                + request.getAmount();
    }
}