package com.verinite.atm_application.controller;

import com.verinite.atm_application.dto.TransactionResponse;
import com.verinite.atm_application.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // Get All Transactions
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions() {

        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    // Get Transactions By Account Number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<List<TransactionResponse>> getTransactionsByAccount(
            @PathVariable String accountNumber) {

        return ResponseEntity.ok(transactionService.getTransactionsByAccount(accountNumber));
    }

}
