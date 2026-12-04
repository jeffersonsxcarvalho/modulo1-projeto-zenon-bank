package br.com.zenon;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FraudAnalyzer {
    public static void fraud(File path, int quantidade) throws IOException {

        List<Transaction> transactions =
                TransactionIngestor.transactionsList(path, quantidade);

        List<Transaction> fraudTransactions = transactions
                .stream().filter(transaction -> transaction.isFraud() == 1).toList();

        List<Transaction> sortedFraudTransactions = fraudTransactions.stream().sorted(Comparator.comparing(
                Transaction::amount).reversed()).toList();

        List<String> names = fraudTransactions.stream().map(Transaction::nameOrig).toList();

        List<String> top5SuspectNames = sortedFraudTransactions.stream()
                .map(Transaction::nameOrig).distinct().limit(5).toList();

        List<String> top5SuspectByTotalAmount = fraudTransactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::nameOrig,
                        Collectors.reducing(BigDecimal.ZERO, Transaction::amount, BigDecimal::add)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();

        BigDecimal fraudAmountSum = fraudTransactions.stream()
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<Type, Long> fraudsByTransactiontype = fraudTransactions.stream()
                        .collect(Collectors.groupingBy(
                                Transaction::type,
                                Collectors.counting()));


        System.out.println("Total de fraudes " + fraudTransactions.size());

        System.out.println("Top 3 fraudes de maior valor.");

        System.out.println(sortedFraudTransactions.stream().limit(3).toList());

        System.out.println("Nomes dos suspeitos " + names);
        System.out.println("Nomes dos 5 maiores suspeitos " + top5SuspectNames);
        System.out.println("Nomes dos 5 maiores suspeitos por maior valor de transação" + top5SuspectByTotalAmount);
        System.out.println("Prejuízo total das fraudes: " + fraudAmountSum);

        System.out.println("Fraudes por tipo: " + fraudsByTransactiontype);


    }
}
