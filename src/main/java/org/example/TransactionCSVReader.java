package org.example;

import java.io.IOException;
import java.util.*;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(
            String filePath) throws IOException {

        List<String> lines = DataReader.readLines(filePath);

        return parseTransactions(lines);
    }

    public static List<Transaction> parseTransactions(
            List<String> lines) {

        List<Transaction> transactions = new ArrayList<>();

        for (String line : lines) {

            line = line.replace("\uFEFF", "").trim();

            if (line.isEmpty()
                    || line.startsWith("Дата")
                    || line.toLowerCase().startsWith("date")) {
                continue;
            }

            String[] values = line.split(",", 3);

            if (values.length != 3) {
                continue;
            }

            Transaction transaction = new Transaction(
                    values[0].trim(),
                    Double.parseDouble(values[1].trim()),
                    values[2].trim()
            );

            transactions.add(transaction);
        }

        return transactions;
    }
}