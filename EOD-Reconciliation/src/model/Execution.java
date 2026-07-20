package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Execution {

    private String tradeId;
    private String broker;
    private String symbol;
    private String side;
    private String account;
    private int quantity;
    private BigDecimal price;
    private LocalDateTime execTime;

    public Execution() {
    }

    public Execution(String tradeId, String broker, String symbol, String side, String account,
        int quantity, BigDecimal price, LocalDateTime execTime) {

        this.tradeId = tradeId;
        this.broker = broker;
        this.symbol = symbol;
        this.side = side;
        this.account = account;
        this.quantity = quantity;
        this.price = price;
        this.execTime = execTime;
    }

    public String getTradeId() {
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getBroker() {
        return broker;
    }

    public void setBroker(String broker) {
        this.broker = broker;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getSide() {
        return side;
    }

    public void setSide(String side) {
        this.side = side;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDateTime getExecTime() {
        return execTime;
    }

    public void setExecTime(LocalDateTime execTime) {
        this.execTime = execTime;
    }

    @Override
    public String toString() {
        return "Execution{" +
                "tradeId='" + tradeId + '\'' +
                ", broker='" + broker + '\'' +
                ", symbol='" + symbol + '\'' +
                ", side='" + side + '\'' +
                ", account='" + account + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", execTime=" + execTime +
                '}';
    }
}