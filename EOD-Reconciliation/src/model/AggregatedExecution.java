package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AggregatedExecution {

    private final CompositeKey key;
    private int totalQuantity;
    private BigDecimal totalValue;

    public AggregatedExecution(CompositeKey key) {
        this.key = key;
        this.totalQuantity = 0;
        this.totalValue = BigDecimal.ZERO;
    }

    public void addExecution(Execution execution) {

        totalQuantity += execution.getQuantity();

        BigDecimal tradeValue = execution.getPrice().multiply(BigDecimal.valueOf(execution.getQuantity()));

        totalValue = totalValue.add(tradeValue);
    }

    public CompositeKey getKey() {
        return key;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public BigDecimal getVwap() {

        if (totalQuantity == 0) {
            return BigDecimal.ZERO;
        }

        return totalValue.divide(BigDecimal.valueOf(totalQuantity),4,RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return "AggregatedExecution{" +
                "key=" + key +
                ", totalQuantity=" + totalQuantity +
                ", totalValue=" + totalValue +
                ", vwap=" + getVwap() +
                '}';
    }
}