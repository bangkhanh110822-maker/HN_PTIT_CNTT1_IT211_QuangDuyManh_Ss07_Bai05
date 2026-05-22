package com.example.bai05.aspect;

import com.example.bai05.exception.HighRiskException;
import com.example.bai05.exception.InvalidAddressException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {

    @Before("execution(* com.example.bai05.service.TransactionService.performTransaction(..))")
    public void validateTransaction(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        String walletAddress = (String) args[0];
        double amount = (double) args[1];

        System.out.println("LOG: Đang kiểm tra giao dịch...");

        if (amount < 0) {
            throw new IllegalArgumentException("Số tiền không được âm");
        }

        if (walletAddress == null || walletAddress.length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví không hợp lệ");
        }

        if (amount > 10000) {
            throw new HighRiskException(
                    "Giao dịch vượt quá 10000 USD, cần duyệt thủ công"
            );
        }

        System.out.println("LOG: Giao dịch hợp lệ");
    }
}