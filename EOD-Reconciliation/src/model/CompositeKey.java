package model;

import java.util.Objects;

public class CompositeKey {

    private final String broker;
    private final String symbol;
    private final String side;
    private final String account;

    public CompositeKey(String broker,String symbol,String side,String account) {
        this.broker = broker;
        this.symbol = symbol;
        this.side = side;
        this.account = account;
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

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        CompositeKey other = (CompositeKey) object;

        return Objects.equals(broker, other.broker)
                && Objects.equals(symbol, other.symbol)
                && Objects.equals(side, other.side)
                && Objects.equals(account, other.account);
    }

    @Override
    public int hashCode() {
        return Objects.hash(broker,symbol,side,account);
    }

    @Override
    public String toString() {
        return "CompositeKey{" +
                "broker='" + broker + '\'' +
                ", symbol='" + symbol + '\'' +
                ", side='" + side + '\'' +
                ", account='" + account + '\'' +
                '}';
    }
}