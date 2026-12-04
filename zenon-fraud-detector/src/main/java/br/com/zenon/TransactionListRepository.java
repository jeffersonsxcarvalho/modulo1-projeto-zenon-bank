package br.com.zenon;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {
    public static void findTransactionByNameOrig(File path, String nameOrig) throws IOException {
        long t1_ini, t1_fim;
        List<Transaction> transactionList = TransactionIngestor.transactionsList(path, 100000);

        t1_ini = System.nanoTime();
        Optional<Transaction> transaction = transactionList
                .stream().filter(t -> t.nameOrig().equals(nameOrig))
                .findFirst();
        t1_fim = System.nanoTime();

        if(transaction.isEmpty()){
            System.out.println("Transação não encontrada para o cliente: " + nameOrig + ". Execução em: " + (t1_fim-t1_ini)/1_000_000 + "ms");
            return;
        }


        System.out.println("Nome utilizado " + nameOrig + ": " + transaction.get() + ". Execução em: " + (t1_fim-t1_ini)/1_000_000 + "ms");

    }
}
