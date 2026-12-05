package br.com.zenon;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TransactionReport {
    private Path path;

    public TransactionReport(Path path) {
        this.path = path;
    }

    public long countLines() throws  IOException {
        try(Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
            return lines
                    .skip(1)
                    .count();

        }
    }

    public long countTotalFrauds() throws IOException {
        try(Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
            return lines.
                    skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTransaction)
                    .filter(t -> t.isFraud() == 1)
                    .count();
        }
    }

    public BigDecimal sumFraudAmount() throws IOException {
        try(Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
            return lines
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTransaction)
                    .filter(t -> t.isFraud() == 1)
                    .map(Transaction::amount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }



    public Map<Type, Long> countFraudsByType() throws IOException {
        try(Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
            return lines
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTransaction)
                    .filter(t -> t.isFraud() == 1)
                    .collect(Collectors.groupingBy(
                            Transaction::type,
                            Collectors.counting()));
        }
    }

    public List<Transaction> findTopNFrauds(int n) throws IOException {
        try(Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)){
            return lines.
                    skip(1)
                    .filter(line -> !line.isBlank())
                    .map(this::parseTransaction)
                    .filter(t -> t.isFraud() == 1)
                    .sorted(Comparator.comparing(Transaction::amount).reversed())
                    .limit(n)
                    .toList();
        }
    }

    private Transaction parseTransaction(String line) {
        String[] cols = line.split(",");

        return new Transaction(
                Long.parseLong(cols[0]),
                Type.valueOf(cols[1]),
                new BigDecimal(cols[2]),
                cols[3],
                new BigDecimal(cols[4]),
                new BigDecimal(cols[5]),
                cols[6],
                new BigDecimal(cols[7]),
                new BigDecimal(cols[8]),
                Integer.parseInt(cols[9]),
                Integer.parseInt(cols[10])
        );
    }
}
