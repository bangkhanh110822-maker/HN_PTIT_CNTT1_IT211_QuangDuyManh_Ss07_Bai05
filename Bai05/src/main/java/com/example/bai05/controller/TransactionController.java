package com.example.bai05.controller;

import com.example.bai05.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public String performTransaction(
            @RequestParam String walletAddress,
            @RequestParam double amount
    ) {
        return transactionService.performTransaction(walletAddress, amount);
    }
}