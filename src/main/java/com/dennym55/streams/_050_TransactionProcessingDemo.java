package com.dennym55.streams;

import java.math.BigDecimal;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class _050_TransactionProcessingDemo {

    record Transaction(
            String type,
            BigDecimal amount
    ) {}

    record Customer(
            String name,
            List<Transaction> transactions
    ) {}

    public static void main(String[] args) {

        List<Customer> customers = List.of(
                new Customer("John", List.of(
                        new Transaction("CREDIT", new BigDecimal("5000")),
                        new Transaction("DEBIT", new BigDecimal("2000"))
                )),
                new Customer("David", List.of(
                        new Transaction("CREDIT", new BigDecimal("8000")),
                        new Transaction("DEBIT", new BigDecimal("3000"))
                ))
        );

        // 1. Flatten all customer transactions
        List<Transaction> transactions = customers.stream()
                .flatMap(c -> c.transactions().stream())
                .toList();

        System.out.println(transactions);

        // 2. Calculate total credit amount
        System.out.println(transactions.stream()
                .filter(t -> t.type().equals("CREDIT"))
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        // 3. Calculate total amount by transaction type
        System.out.println(transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::type,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Transaction::amount,
                                BigDecimal::add
                        )
                )));

        // 4. Find highest-value transaction
        System.out.println(transactions.stream()
                .max(Comparator.comparing(Transaction::amount))
                .orElseThrow());

        // 5. Count transactions by type
        System.out.println(transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::type,
                        Collectors.counting()
                )));

        // 6. Calculate net balance for each customer
        System.out.println(customers.stream()
                .collect(Collectors.toMap(
                        Customer::name,
                        customer -> customer.transactions().stream()
                                .map(t -> t.type().equals("CREDIT")
                                        ? t.amount()
                                        : t.amount().negate())
                                .reduce(BigDecimal.ZERO, BigDecimal::add)
                )));

        // 7. Find customers with transactions above 6000
        System.out.println(customers.stream()
                .filter(c -> c.transactions().stream()
                        .anyMatch(t -> t.amount().compareTo(
                                new BigDecimal("6000")) > 0))
                .map(Customer::name)
                .toList());
    }
}