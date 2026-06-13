package com.example.payflow.service;

import com.example.payflow.entity.Transaction;
import com.example.payflow.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction sendMoney(Transaction transaction) {

        // For now: just save transaction
        // Balance update logic is NOT required yet

        return transactionRepository.save(transaction);
    }
}