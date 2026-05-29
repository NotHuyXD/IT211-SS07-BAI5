package com.bank.digital.transaction.service;

import com.bank.digital.transaction.dto.TransactionRequest;
import com.bank.digital.transaction.dto.TransactionResponse;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public TransactionResponse performTransaction(TransactionRequest request) {
        return new TransactionResponse(
                "Cập nhật giao dịch thành công.",
                request.getFromWallet(),
                request.getToWallet(),
                request.getAmount(),
                "SUCCESS"
        );
    }
}