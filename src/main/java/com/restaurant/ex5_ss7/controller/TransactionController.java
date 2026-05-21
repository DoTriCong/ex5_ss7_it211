package com.restaurant.ex5_ss7.controller;

import com.restaurant.ex5_ss7.dto.TransactionRequest;
import com.restaurant.ex5_ss7.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> createTransaction(
            @RequestBody TransactionRequest request
    ) {

        String result = service.performTransaction(request);

        return ResponseEntity.ok(result);
    }
}