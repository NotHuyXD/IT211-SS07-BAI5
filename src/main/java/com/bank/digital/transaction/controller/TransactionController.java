package com.bank.digital.transaction.controller;

import com.bank.digital.transaction.dto.TransactionRequest;
import com.bank.digital.transaction.dto.TransactionResponse;
import com.bank.digital.transaction.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> performTransaction(
            @RequestBody TransactionRequest request
    ) {
        TransactionResponse response = transactionService.performTransaction(request);
        return ResponseEntity.ok(response);
    }
}