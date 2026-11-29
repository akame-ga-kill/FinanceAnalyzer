package org.example;

import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {

    private static final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private static final DateTimeFormatter monthFormatter =
            DateTimeFormatter.ofPattern("MM-yyyy");

    // Загальний баланс
    public static double calculateTotalBalance(
            List<Transaction> transactions) {

        double balance = 0;

        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }

        return balance;
    }

    // Кількість транзакцій за місяць
    public static int countTransactionsByMonth(
            List<Transaction> transactions, String monthYear) {

        int count = 0;

        for (Transaction transaction : transactions) {

            LocalDate date = LocalDate.parse(
                    transaction.getDate(), dateFormatter);

            if (date.format(monthFormatter).equals(monthYear)) {
                count++;
            }
        }

        return count;
    }

    // 10 найбільших витрат
    public static List<Transaction> findTopExpenses(
            List<Transaction> transactions) {

        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparingDouble(
                        Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    // Витрати за заданий період
    public static List<Transaction> findExpensesByPeriod(
            List<Transaction> transactions,
            String startDate, String endDate) {

        LocalDate start = LocalDate.parse(
                startDate, dateFormatter);

        LocalDate end = LocalDate.parse(
                endDate, dateFormatter);

        List<Transaction> expenses = new ArrayList<>();

        for (Transaction transaction : transactions) {

            LocalDate date = LocalDate.parse(
                    transaction.getDate(), dateFormatter);

            if (transaction.getAmount() < 0
                    && !date.isBefore(start)
                    && !date.isAfter(end)) {

                expenses.add(transaction);
            }
        }

        return expenses;
    }

    // Найбільша витрата за період
    public static Transaction findMaxExpense(
            List<Transaction> transactions,
            String startDate, String endDate) {

        return findExpensesByPeriod(
                transactions, startDate, endDate)
                .stream()
                .min(Comparator.comparingDouble(
                        Transaction::getAmount))
                .orElse(null);
    }

    // Найменша витрата за період
    public static Transaction findMinExpense(
            List<Transaction> transactions,
            String startDate, String endDate) {

        return findExpensesByPeriod(
                transactions, startDate, endDate)
                .stream()
                .max(Comparator.comparingDouble(
                        Transaction::getAmount))
                .orElse(null);
    }

    // Сумарні витрати за категоріями
    public static Map<String, Double> expensesByCategory(
            List<Transaction> transactions) {

        Map<String, Double> result = new TreeMap<>();

        for (Transaction transaction : transactions) {

            if (transaction.getAmount() < 0) {

                String category = transaction.getDescription();

                double amount = -transaction.getAmount();

                result.put(category,
                        result.getOrDefault(category, 0.0)
                                + amount);
            }
        }

        return result;
    }

    // Сумарні витрати за місяцями
    public static Map<String, Double> expensesByMonth(
            List<Transaction> transactions) {

        Map<String, Double> result = new TreeMap<>(
                Comparator.comparing(month ->
                        java.time.YearMonth.parse(
                                month, monthFormatter)));

        for (Transaction transaction : transactions) {

            if (transaction.getAmount() < 0) {

                LocalDate date = LocalDate.parse(
                        transaction.getDate(), dateFormatter);

                String month = date.format(monthFormatter);

                double amount = -transaction.getAmount();

                result.put(month,
                        result.getOrDefault(month, 0.0)
                                + amount);
            }
        }

        return result;
    }
}