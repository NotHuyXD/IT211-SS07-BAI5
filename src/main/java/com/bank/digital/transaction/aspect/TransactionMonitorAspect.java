package com.bank.digital.transaction.aspect;

import com.bank.digital.transaction.dto.TransactionRequest;
import com.bank.digital.transaction.exception.HighRiskException;
import com.bank.digital.transaction.exception.InvalidAddressException;
import com.bank.digital.transaction.exception.InvalidAmountException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitorAspect {

    private static final double HIGH_RISK_LIMIT = 10000.0;

    @Around("execution(* com.bank.digital.transaction.service.TransactionService.performTransaction(..))")
    public Object monitorTransaction(ProceedingJoinPoint joinPoint) throws Throwable {

        TransactionRequest request = getTransactionRequest(joinPoint.getArgs());

        System.out.println("AOP LOG: Bắt đầu kiểm duyệt giao dịch...");

        validateTransaction(request);

        Object result = joinPoint.proceed();

        System.out.println("AOP LOG: Giao dịch đã được xử lý thành công.");

        return result;
    }

    private TransactionRequest getTransactionRequest(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof TransactionRequest) {
                return (TransactionRequest) arg;
            }
        }

        throw new IllegalArgumentException("Không tìm thấy dữ liệu giao dịch trong request.");
    }

    private void validateTransaction(TransactionRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Dữ liệu giao dịch không được để trống.");
        }

        if (request.getAmount() < 0) {
            throw new InvalidAmountException("Số tiền giao dịch không được là số âm.");
        }

        if (request.getToWallet() == null || request.getToWallet().trim().length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví nhận không hợp lệ. Độ dài tối thiểu là 5 ký tự.");
        }

        if (request.getAmount() > HIGH_RISK_LIMIT) {
            throw new HighRiskException("Giao dịch lớn hơn 10,000 USD. Yêu cầu duyệt thủ công.");
        }
    }
}