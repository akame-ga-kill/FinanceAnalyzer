package org.example;

import java.io.IOException;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        String filePath =
                "https://informer.com.ua/dut/java/pr2.csv";

        if (args.length > 0) {
            filePath = args[0];
        }

        try {

            List<Transaction> transactions =
                    TransactionCSVReader.readTransactions(filePath);

            TransactionReportGenerator.printTransactions(
                    transactions);

            double balance =
                    TransactionAnalyzer.calculateTotalBalance(
                            transactions);

            TransactionReportGenerator.printBalanceReport(
                    balance);

            Scanner scanner = new Scanner(System.in);

            System.out.print("\nВведіть місяць (MM-yyyy): ");
            String monthYear = scanner.nextLine();

            int count =
                    TransactionAnalyzer.countTransactionsByMonth(
                            transactions, monthYear);

            TransactionReportGenerator
                    .printTransactionsCountByMonth(monthYear, count);

            List<Transaction> topExpenses =
                    TransactionAnalyzer.findTopExpenses(
                            transactions);

            TransactionReportGenerator.printTopExpensesReport(
                    topExpenses);

            System.out.print("\nПочаткова дата (dd-MM-yyyy): ");
            String startDate = scanner.nextLine();

            System.out.print("Кінцева дата (dd-MM-yyyy): ");
            String endDate = scanner.nextLine();

            Transaction max =
                    TransactionAnalyzer.findMaxExpense(
                            transactions, startDate, endDate);

            Transaction min =
                    TransactionAnalyzer.findMinExpense(
                            transactions, startDate, endDate);

            TransactionReportGenerator.printPeriodReport(
                    startDate, endDate, max, min);

            TransactionReportGenerator.printExpensesChart(
                    "Витрати за категоріями:",
                    TransactionAnalyzer.expensesByCategory(
                            transactions));

            TransactionReportGenerator.printExpensesChart(
                    "Витрати за місяцями:",
                    TransactionAnalyzer.expensesByMonth(
                            transactions));

            scanner.close();

        } catch (IOException e) {
            System.out.println("Помилка читання CSV: "
                    + e.getMessage());
        }
    }
}