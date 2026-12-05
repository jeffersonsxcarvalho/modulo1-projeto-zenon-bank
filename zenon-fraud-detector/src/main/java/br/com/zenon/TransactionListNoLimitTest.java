package br.com.zenon;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class TransactionListNoLimitTest {
    static void main() throws IOException {
        File path = new File("C:\\Users\\Micro\\OneDrive\\Documentos\\Cursos\\programacao\\Java\\unipds\\modulo1-projeto-zenon-bank\\data\\PS_20174392719_1491204439457_log.csv");

        List<Transaction> transactions = TransactionIngestor.transactionsListNoLimit(path);
    }
}
