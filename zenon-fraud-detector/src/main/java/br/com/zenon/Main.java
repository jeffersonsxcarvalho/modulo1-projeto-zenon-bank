package br.com.zenon;


import java.io.File;
import java.math.BigDecimal;

import java.util.List;

import static java.math.BigDecimal.ZERO;

public class Main {
    static void main() throws Exception {
        Transaction transacao1 = new Transaction(
                1,
                Type.PAYMENT,
                BigDecimal.valueOf(9839.64),
                "C1231006815",
                BigDecimal.valueOf(170136.0),
                BigDecimal.valueOf(160296.36),
                "M1979787155",
                ZERO,
                ZERO,
                0,
                0
        );

        Transaction transacao2 = new Transaction(
                743,
                Type.CASH_OUT,
                BigDecimal.valueOf(850002.52),
                "C1280323807",
                BigDecimal.valueOf(850002.52),
                ZERO,
                "C873221189",
                BigDecimal.valueOf(6510099.11),
                BigDecimal.valueOf(7360101.63),
                1,
                0
        );


        System.out.println("Transação 1: " + transacao1);
        System.out.println("Transação 2: " + transacao2);

        System.out.println("____________________Leitura de Transações Certas____________________");

        File path = new File("C:\\Users\\Micro\\OneDrive\\Documentos\\Cursos\\programacao\\Java\\unipds\\modulo1-projeto-zenon-bank\\data\\PS_20174392719_1491204439457_log.csv");

        List<Transaction> transactions = TransactionIngestor.transactionsList(path, 10);

        System.out.println(transactions);

        System.out.println("____________________Leitura de Transações Erradas____________________");

        File path2 = new File("C:\\Users\\Micro\\OneDrive\\Documentos\\Cursos\\programacao\\Java\\unipds\\modulo1-projeto-zenon-bank\\data\\paysim_with_bad_data.csv");

        List<Transaction> transactions2 = TransactionIngestor.transactionsList(path2, 20);

        System.out.println(transactions2);

        System.out.println("____________________Streams API____________________");

        FraudAnalyzer.fraud(path, 50000);


        System.out.println("____________________Streams API - Repository____________________");

        System.out.println("teste também de benchmark entre map e list");

        System.out.println("COM LIST");

        TransactionListRepository.findTransactionByNameOrig(path, "C12345");
        TransactionListRepository.findTransactionByNameOrig(path, "C1231006815");
        TransactionListRepository.findTransactionByNameOrig(path, "C1868032458");

        System.out.println("COM MAP");

        TransactionMapRepository.findTransactionByNameOrig(path, "C12345");
        TransactionMapRepository.findTransactionByNameOrig(path, "C1231006815");
        TransactionMapRepository.findTransactionByNameOrig(path, "C1868032458");

        System.out.println("Sem limite");

        TransactionIngestor.transactionsListNoLimit(path);


    }
}
