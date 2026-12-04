package br.com.zenon;


import java.io.File;
import java.math.BigDecimal;

import java.util.List;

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
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                0,
                0
        );

        Transaction transacao2 = new Transaction(
                743,
                Type.CASH_OUT,
                BigDecimal.valueOf(850002.52),
                "C1280323807",
                BigDecimal.valueOf(850002.52),
                BigDecimal.ZERO,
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

        List<Transaction> transactions = TransactionIngestor.transactions(path, 10);

        System.out.println(transactions);

        System.out.println("____________________Leitura de Transações Erradas____________________");

        File path2 = new File("C:\\Users\\Micro\\OneDrive\\Documentos\\Cursos\\programacao\\Java\\unipds\\modulo1-projeto-zenon-bank\\data\\paysim_with_bad_data.csv");

        List<Transaction> transactions2 = TransactionIngestor.transactions(path2, 20);

        System.out.println(transactions2);

        System.out.println("____________________Streams API____________________");

        FraudAnalyzer.fraud(path, 50000);

    }
}
