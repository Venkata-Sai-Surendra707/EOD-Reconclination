package model;

import java.math.BigDecimal;

public class BrokerConfirmation {

    private final String broker;
    private final String symbol;
    private final String side;
    private final String account;
    private final int quantity;
    private final BigDecimal vwap;

    public BrokerConfirmation(String broker, String symbol, String side, String account,
                              int quantity, BigDecimal vwap) {
        this.broker = broker;
        this.symbol = symbol;
        this.side = side;
        this.account = account;
        this.quantity = quantity;
        this.vwap = vwap;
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

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getVwap() {
        return vwap;
    }

    @Override
    public String toString() {
        return "BrokerConfirmation{" +
                "broker='" + broker + '\'' +
                ", symbol='" + symbol + '\'' +
                ", side='" + side + '\'' +
                ", account='" + account + '\'' +
                ", quantity=" + quantity +
                ", vwap=" + vwap +
                '}';
    }
}