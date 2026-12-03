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
