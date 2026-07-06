package com.verinite.atm_application.service.impl;

import com.verinite.atm_application.dto.TransactionResponse;
import com.verinite.atm_application.entity.Transaction;
import com.verinite.atm_application.repository.TransactionRepository;
import com.verinite.atm_application.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    // Get All Transactions
    @Override
    public List<TransactionResponse> getAllTransactions() {

        return transactionRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Get Transactions By Account Number
    @Override
    public List<TransactionResponse> getTransactionsByAccount(String accountNumber) {

        return transactionRepository.findByAccountNumber(accountNumber)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Common Method
    private TransactionResponse convertToResponse(Transaction transaction) {

        return new TransactionResponse(
                transaction.getTransactionId(),
                transaction.getAccountNumber(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getBalanceAfterTransaction(),
                transaction.getTransactionDate()
        );
    }
}
