package br.com.zenon;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public class TransactionMapRepository implements TransactionRepository {
    public static void findTransactionByNameOrig(File path, String nameOrig) throws IOException {
        long t1_ini, t1_fim;
        Map<String, Transaction> transactionMap = TransactionIngestor.transactionsMap(path, 100000);

        t1_ini = System.nanoTime();
        Transaction transaction = transactionMap.get(nameOrig);
        t1_fim = System.nanoTime();

        if(transaction == null){
            System.out.println("Transação não encontrada para o cliente: " + nameOrig + ". Execução em: " + (t1_fim-t1_ini)/1_000_000 + "ms");
            return;
        }


        System.out.println("Nome utilizado " + nameOrig + ": " + transaction + ". Execução em: " + (t1_fim-t1_ini)/1_000_000 + "ms");

    }
}
