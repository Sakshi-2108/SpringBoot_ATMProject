package com.verinite.atm_application.service;

import com.verinite.atm_application.dto.TransactionResponse;

import java.util.List;

public interface TransactionService {

    List<TransactionResponse> getAllTransactions();

    List<TransactionResponse> getTransactionsByAccount(String accountNumber);

}
