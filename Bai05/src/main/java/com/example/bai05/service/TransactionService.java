package com.example.bai05.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(String walletAddress, double amount) {

        return "Giao dịch thành công đến ví: "
                + walletAddress
                + " | Số tiền: "
                + amount;
    }
}