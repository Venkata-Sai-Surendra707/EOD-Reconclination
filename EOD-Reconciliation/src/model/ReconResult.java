package model;

import java.math.BigDecimal;

public class ReconResult {

    private final String broker;
    private final String symbol;
    private final String side;
    private final String account;

    private final int expectedQuantity;
    private final int actualQuantity;

    private final BigDecimal expectedVwap;
    private final BigDecimal actualVwap;

    private final String exceptionType;

    public ReconResult(String broker,String symbol,String side,String account,int expectedQuantity,
            int actualQuantity,BigDecimal expectedVwap,BigDecimal actualVwap,String exceptionType) {

        this.broker = broker;
        this.symbol = symbol;
        this.side = side;
        this.account = account;
        this.expectedQuantity = expectedQuantity;
        this.actualQuantity = actualQuantity;
        this.expectedVwap = expectedVwap;
        this.actualVwap = actualVwap;
        this.exceptionType = exceptionType;
    }

    public String getBroker() {
        return broker;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getSide() {
        return side;
    }

    public String getAccount() {
        return account;
    }

    public int getExpectedQuantity() {
        return expectedQuantity;
    }

    public int getActualQuantity() {
        return actualQuantity;
    }

    public BigDecimal getExpectedVwap() {
        return expectedVwap;
    }

    public BigDecimal getActualVwap() {
        return actualVwap;
    }

    public String getExceptionType() {
        return exceptionType;
    }

    @Override
    public String toString() {
        return "ReconResult{" +
                "broker='" + broker + '\'' +
                ", symbol='" + symbol + '\'' +
                ", side='" + side + '\'' +
                ", account='" + account + '\'' +
                ", expectedQuantity=" + expectedQuantity +
                ", actualQuantity=" + actualQuantity +
                ", expectedVwap=" + expectedVwap +
                ", actualVwap=" + actualVwap +
                ", exceptionType='" + exceptionType + '\'' +
                '}';
    }
}