package com.code.paymentapi.controller;

import com.code.paymentapi.model.TransactionResult;
import com.code.paymentapi.service.PaymentService;
import com.code.paymentapi.util.CsvHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/bulk-cancel")
    public ResponseEntity<List<TransactionResult>> bulkCancel(@RequestParam("file") MultipartFile file) {
        try {
            List<String> transactionIds = CsvHelper.readTransactionIds(file.getInputStream());
            List<TransactionResult> results = paymentService.cancelTransactions(transactionIds);

            // Console logs
            results.forEach(r -> System.out.println("Log: " + r));

            // Write to CSV
            String outputPath = "output/results.csv";
            CsvHelper.writeResultsToCsv(results, outputPath);
            System.out.println("✅ Results written to " + outputPath);

            return ResponseEntity.ok(results);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
        //  http://localhost:8080/api/payments/bulk-cancel
    }
}
