package com.verinite.atm_application.dto;

import java.math.BigDecimal;

public class TransferResponse {

    private String fromAccount;

    private String toAccount;

    private BigDecimal transferredAmount;

    private String message;

    public TransferResponse() {
    }

    public TransferResponse(String fromAccount,
                            String toAccount,
                            BigDecimal transferredAmount,
                            String message) {

        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.transferredAmount = transferredAmount;
        this.message = message;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public BigDecimal getTransferredAmount() {
        return transferredAmount;
    }

    public void setTransferredAmount(BigDecimal transferredAmount) {
        this.transferredAmount = transferredAmount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
