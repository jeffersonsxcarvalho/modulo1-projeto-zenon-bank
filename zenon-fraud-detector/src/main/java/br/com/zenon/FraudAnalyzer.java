package br.com.zenon;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class FraudAnalyzer {
    public static void fraud(File path, int quantidade) throws IOException {
        List<Transaction> transactions =
                TransactionIngestor.transactions(path, quantidade);

        List<Transaction> fraudTransactions = transactions
                .stream().filter(transaction -> transaction.isFraud() == 1).toList();

        System.out.println("Total de fraudes " + fraudTransactions.size());

        System.out.println("Top 3 fraudes de maior valor.");

        System.out.println(fraudTransactions.stream().sorted(Comparator.comparing(
                Transaction::amount).reversed()).limit(3).toList());


    }
}
