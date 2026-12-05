package br.com.zenon;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TransactionReportTest {
    static void main() throws IOException{
        Path path = Paths.get("C:\\Users\\Micro\\OneDrive\\Documentos\\Cursos\\programacao\\Java\\unipds\\modulo1-projeto-zenon-bank\\data\\PS_20174392719_1491204439457_log.csv");

        TransactionReport report = new TransactionReport(path);

        System.out.println("Total de linhas: " + report.countLines());
        System.out.println("Total de fraudes: " + report.countTotalFrauds());
        System.out.println("Valor total transacionado: " + report.sumFraudAmount());
    }
}
