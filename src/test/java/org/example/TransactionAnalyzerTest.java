package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {

        List<Transaction> transactions = List.of(
                new Transaction("01-01-2023", 100, "Дохід"),
                new Transaction("02-01-2023", -50, "Витрата"),
                new Transaction("03-01-2023", 150, "Дохід")
        );

        double result =
                TransactionAnalyzer.calculateTotalBalance(
                        transactions);

        assertEquals(200.0, result, 0.001);
    }

    @Test
    void testCountTransactionsByMonth() {

        List<Transaction> transactions = List.of(
                new Transaction("01-02-2023", 50, "Дохід"),
                new Transaction("15-02-2023", -20, "Витрата"),
                new Transaction("05-03-2023", 100, "Дохід")
        );

        assertEquals(2,
                TransactionAnalyzer.countTransactionsByMonth(
                        transactions, "02-2023"));

        assertEquals(1,
                TransactionAnalyzer.countTransactionsByMonth(
                        transactions, "03-2023"));
    }

    @Test
    void testFindTopExpenses() {

        List<Transaction> transactions = new ArrayList<>();

        for (int i = 1; i <= 12; i++) {

            transactions.add(new Transaction(
                    "01-01-2024", -i * 100, "Витрата"));
        }

        transactions.add(new Transaction(
                "01-01-2024", 5000, "Дохід"));

        List<Transaction> result =
                TransactionAnalyzer.findTopExpenses(
                        transactions);

        assertEquals(10, result.size());

        for (int i = 0; i < 10; i++) {
            assertEquals(-1200.0 + i * 100,
                    result.get(i).getAmount(), 0.001);
        }
    }

    @Test
    void testMaxAndMinExpenses() {

        List<Transaction> transactions = List.of(
                new Transaction("01-01-2024", -100, "Їжа"),
                new Transaction("15-01-2024", -500, "Одяг"),
                new Transaction("20-01-2024", -300, "Бензин"),
                new Transaction("01-02-2024", -900, "Оренда")
        );

        Transaction max =
                TransactionAnalyzer.findMaxExpense(
                        transactions, "01-01-2024", "31-01-2024");

        Transaction min =
                TransactionAnalyzer.findMinExpense(
                        transactions, "01-01-2024", "31-01-2024");

        assertEquals(-500.0, max.getAmount(), 0.001);
        assertEquals(-100.0, min.getAmount(), 0.001);
    }

    @Test
    void testExpensesByCategory() {

        List<Transaction> transactions = List.of(
                new Transaction("01-01-2024", -500, "Їжа"),
                new Transaction("02-01-2024", -300, "Їжа"),
                new Transaction("03-01-2024", -200, "Бензин")
        );

        Map<String, Double> result =
                TransactionAnalyzer.expensesByCategory(
                        transactions);

        assertEquals(800.0, result.get("Їжа"), 0.001);
        assertEquals(200.0, result.get("Бензин"), 0.001);
    }

    @Test
    void testExpensesByMonth() {

        List<Transaction> transactions = List.of(
                new Transaction("01-01-2024", -500, "Їжа"),
                new Transaction("02-01-2024", -300, "Їжа"),
                new Transaction("03-02-2024", -200, "Бензин")
        );

        Map<String, Double> result =
                TransactionAnalyzer.expensesByMonth(
                        transactions);

        assertEquals(800.0, result.get("01-2024"), 0.001);
        assertEquals(200.0, result.get("02-2024"), 0.001);
    }
}