package br.com.zenon;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionIngestor {
    public static List<Transaction> transactionsList(File path, int quantidade) throws IOException {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String cabecalho = br.readLine();

            if (cabecalho == null) {
                return transactions;
            }

            String linha;
            int cont = 0;
            while ((linha = br.readLine()) != null && cont <= quantidade) {

                if (linha.isBlank()) {
                    continue;
                }

                String[] transacaoArray = linha.split(",");

                try{
                    transactions.add(new Transaction(
                            Long.parseLong(transacaoArray[0]),
                            Type.valueOf(transacaoArray[1]),
                            new BigDecimal(transacaoArray[2]),
                            transacaoArray[3],
                            new BigDecimal(transacaoArray[4]),
                            new BigDecimal(transacaoArray[5]),
                            transacaoArray[6],
                            new BigDecimal(transacaoArray[7]),
                            new BigDecimal(transacaoArray[8]),
                            Integer.parseInt(transacaoArray[9]),
                            Integer.parseInt(transacaoArray[10])
                    ));
                } catch (RuntimeException e) {
                    System.out.println("Erro: " + linha + "| " + e);
                }


                cont++;
            }

        }

        return transactions;
    }

    public static Map<String, Transaction> transactionsMap(File path, int quantidade) throws IOException {

        Map<String, Transaction> transactions = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String cabecalho = br.readLine();

            if (cabecalho == null) {
                return transactions;
            }

            String linha;
            int cont = 0;
            while ((linha = br.readLine()) != null && cont <= quantidade) {

                if (linha.isBlank()) {
                    continue;
                }

                String[] transacaoArray = linha.split(",");

                try{
                    transactions.put(transacaoArray[3], new Transaction(
                            Long.parseLong(transacaoArray[0]),
                            Type.valueOf(transacaoArray[1]),
                            new BigDecimal(transacaoArray[2]),
                            transacaoArray[3],
                            new BigDecimal(transacaoArray[4]),
                            new BigDecimal(transacaoArray[5]),
                            transacaoArray[6],
                            new BigDecimal(transacaoArray[7]),
                            new BigDecimal(transacaoArray[8]),
                            Integer.parseInt(transacaoArray[9]),
                            Integer.parseInt(transacaoArray[10])
                    ));
                } catch (RuntimeException e) {
                    System.out.println("Erro: " + linha + "| " + e);
                }


                cont++;
            }

        }

        return transactions;
    }

    public static List<Transaction> transactionsListNoLimit(File path) throws IOException {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String cabecalho = br.readLine();

            if (cabecalho == null) {
                return transactions;
            }

            String linha;
            while ((linha = br.readLine()) != null) {

                if (linha.isBlank()) {
                    continue;
                }

                String[] transacaoArray = linha.split(",");

                try{
                    transactions.add(new Transaction(
                            Long.parseLong(transacaoArray[0]),
                            Type.valueOf(transacaoArray[1]),
                            new BigDecimal(transacaoArray[2]),
                            transacaoArray[3],
                            new BigDecimal(transacaoArray[4]),
                            new BigDecimal(transacaoArray[5]),
                            transacaoArray[6],
                            new BigDecimal(transacaoArray[7]),
                            new BigDecimal(transacaoArray[8]),
                            Integer.parseInt(transacaoArray[9]),
                            Integer.parseInt(transacaoArray[10])
                    ));
                } catch (RuntimeException e) {
                    System.out.println("Erro: " + linha + "| " + e);
                }
            }

        }

        return transactions;
    }
}
