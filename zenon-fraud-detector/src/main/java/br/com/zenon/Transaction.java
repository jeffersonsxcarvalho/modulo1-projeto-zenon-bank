package br.com.zenon;

import java.math.BigDecimal;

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
}
