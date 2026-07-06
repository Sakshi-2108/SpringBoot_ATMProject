package com.verinite.atm_application.service;

import com.verinite.atm_application.dto.*;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(AccountRequest request);

    AccountResponse getAccountByNumber(String accountNumber);

    List<AccountResponse> getAccountsByCustomer(Long customerId);

    AccountResponse deposit(DepositRequest request);

    AccountResponse withdraw(WithdrawRequest request);

    BalanceResponse checkBalance(String accountNumber);

    TransferResponse transferMoney(TransferRequest request);
}