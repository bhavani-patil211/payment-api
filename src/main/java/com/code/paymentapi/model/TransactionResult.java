package com.code.paymentapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransactionResult {
    private String transactionId;
    private String status;  // SUCCESS / FAILED
    private String message; // reason/details
}
