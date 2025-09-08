package com.code.paymentapi.util;

import com.code.paymentapi.model.TransactionResult;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.*;
import java.util.List;
import java.util.stream.Collectors;

public class CsvHelper {

    // Read CSV transaction IDs
    public static List<String> readTransactionIds(InputStream is) {
        try (CSVReader reader = new CSVReader(new InputStreamReader(is))) {
            return reader.readAll()
                    .stream()
                    .map(line -> line[0].trim())
                    .collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return java.util.Collections.emptyList();
        }
    }

    // Write results to CSV
    public static void writeResultsToCsv(List<TransactionResult> results, String filePath) {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeNext(new String[]{"Transaction ID", "Status", "Message"});

            results.forEach(r ->
                    writer.writeNext(new String[]{
                            r.getTransactionId(),
                            r.getStatus(),
                            r.getMessage()
                    })
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
