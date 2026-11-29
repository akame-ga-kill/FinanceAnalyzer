package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;
import java.util.*;
import java.io.IOException;

class TransactionCSVReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void testReadTransactions() throws IOException {

        Path file = tempDir.resolve("test.csv");

        Files.writeString(file,
                "Дата,Сума,Категорія\n"
                        + "01-01-2024,1000,Зарплата\n"
                        + "02-01-2024,-200,Їжа\n");

        List<Transaction> transactions =
                TransactionCSVReader.readTransactions(
                        file.toString());

        assertEquals(2, transactions.size());

        assertEquals("01-01-2024",
                transactions.get(0).getDate());

        assertEquals(1000.0,
                transactions.get(0).getAmount(), 0.001);

        assertEquals("Зарплата",
                transactions.get(0).getDescription());

        assertEquals(-200.0,
                transactions.get(1).getAmount(), 0.001);

        assertEquals("Їжа",
                transactions.get(1).getDescription());
    }
}