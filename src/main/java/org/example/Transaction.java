package org.example;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class Transaction {
    private String date;
    private double amount;
    private String description;
}