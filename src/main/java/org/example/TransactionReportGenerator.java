package org.example;

import java.util.*;

public abstract class TransactionReportGenerator {

    public static void printTransactions(
            List<Transaction> transactions) {

        System.out.println("\nУсі транзакції:");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public static void printBalanceReport(double balance) {

        System.out.printf(
                "\nЗагальний баланс: %.2f грн%n", balance);
    }

    public static void printTransactionsCountByMonth(
            String monthYear, int count) {

        System.out.println("Кількість транзакцій за "
                + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(
            List<Transaction> expenses) {

        System.out.println("\n10 найбільших витрат:");

        for (Transaction expense : expenses) {

            System.out.printf("%s | %s | %.2f грн%n",
                    expense.getDate(),
                    expense.getDescription(),
                    -expense.getAmount());
        }
    }

    public static void printPeriodReport(
            String startDate, String endDate,
            Transaction max, Transaction min) {

        System.out.println("\nВитрати за період "
                + startDate + " - " + endDate);

        if (max == null || min == null) {
            System.out.println("Витрати відсутні.");
            return;
        }

        System.out.printf("Найбільша витрата: %s - %.2f грн%n",
                max.getDescription(), -max.getAmount());

        System.out.printf("Найменша витрата: %s - %.2f грн%n",
                min.getDescription(), -min.getAmount());
    }

    public static void printExpensesChart(
            String title, Map<String, Double> expenses) {

        System.out.println("\n" + title);
        System.out.println("1 символ * = 1000 грн");

        for (Map.Entry<String, Double> entry
                : expenses.entrySet()) {

            int stars = (int) (entry.getValue() / 1000);

            System.out.printf("%-25s | %s %.2f грн%n",
                    entry.getKey(),
                    "*".repeat(stars),
                    entry.getValue());
        }
    }
}