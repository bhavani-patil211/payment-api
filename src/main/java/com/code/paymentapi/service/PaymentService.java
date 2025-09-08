package com.code.paymentapi.service;

import com.code.paymentapi.model.TransactionResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    // In future, replace logic with Adyen/Braintree API call
    public List<TransactionResult> cancelTransactions(List<String> transactionIds) {
        return transactionIds.stream()
                .map(id -> id.startsWith("TXN")
                        ? new TransactionResult(id, "SUCCESS", "Transaction cancelled")
                        : new TransactionResult(id, "FAILED", "Invalid transaction ID format"))
                .collect(Collectors.toList());
    }
}
