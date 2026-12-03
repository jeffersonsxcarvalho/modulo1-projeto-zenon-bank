package br.com.zenon;

import java.math.BigDecimal;
import java.util.Objects;

public record Transaction(
        long step,
        Type type,
        BigDecimal amount,
        String nameOrig,
        BigDecimal oldBalanceOrg,
        BigDecimal newBalanceOrig,
        String nameDest,
        BigDecimal oldBalanceDest,
        BigDecimal newBalanceDest,
        int isFraud,
        int isFlaggedFraud
) {

    public Transaction {
        Objects.requireNonNull(step,"step não pode ser nulo");
        Objects.requireNonNull(type,"step não pode ser nulo");
        Objects.requireNonNull(amount,"step não pode ser nulo");
        Objects.requireNonNull(nameOrig,"step não pode ser nulo");
        Objects.requireNonNull(oldBalanceOrg,"step não pode ser nulo");
        Objects.requireNonNull(newBalanceOrig,"step não pode ser nulo");
        Objects.requireNonNull(nameDest,"step não pode ser nulo");
        Objects.requireNonNull(oldBalanceDest,"step não pode ser nulo");
        Objects.requireNonNull(newBalanceDest,"step não pode ser nulo");
        Objects.requireNonNull(isFraud,"step não pode ser nulo");
        Objects.requireNonNull(isFlaggedFraud,"step não pode ser nulo");

        if(step < 1) {
            throw new IllegalArgumentException("step deve ser maior que ou igual a 1");
        }

        if(isFraud < 0 || isFlaggedFraud < 0) {
            throw new IllegalArgumentException("Flags de fraude não podem ser negativos");
        }

        if(nameOrig.isBlank() || nameDest.isBlank()) {
            throw new IllegalArgumentException("Identificadores de origem e destino não podem ser vazios.");
        }


    }

    private static void validarNaoNegativo(BigDecimal valor, String campo) {
        if(valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(campo + " não pode ser negativo.");
        }
    }

    @Override
    public String toString() {
        return "\nTransaction[" +
                "step=" + step +
                ", type=" + type +
                ", amount=" + amount +
                ", nameOrig='" + nameOrig + '\'' +
                ", oldBalanceOrg=" + oldBalanceOrg +
                ", newBalanceOrig=" + newBalanceOrig +
                ", nameDest='" + nameDest + '\'' +
                ", oldBalanceDest=" + oldBalanceDest +
                ", newBalanceDest=" + newBalanceDest +
                ", isFraud=" + isFraud +
                ", isFlaggedFraud=" + isFlaggedFraud +
                ']';
    }
}
