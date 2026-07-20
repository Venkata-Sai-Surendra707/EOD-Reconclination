package service;

import model.AggregatedExecution;
import model.BrokerConfirmation;
import model.CompositeKey;
import model.ReconResult;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReconciliationService {

    public List<ReconResult> reconcile(Map<CompositeKey, AggregatedExecution> executionMap,
        List<BrokerConfirmation> confirmations) {

        List<ReconResult> results = new ArrayList<>();

        Map<CompositeKey, BrokerConfirmation> confirmationMap = new HashMap<>();

        for (BrokerConfirmation confirmation : confirmations) {

            CompositeKey key = new CompositeKey(confirmation.getBroker(),confirmation.getSymbol(),
                confirmation.getSide(),confirmation.getAccount());
            confirmationMap.put(key, confirmation);
        }

        for (Map.Entry<CompositeKey, AggregatedExecution> entry : executionMap.entrySet()) {

            CompositeKey key = entry.getKey();
            AggregatedExecution execution = entry.getValue();

            BrokerConfirmation confirmation = confirmationMap.remove(key);

            if (confirmation == null) {

                results.add(new ReconResult(key.getBroker(),key.getSymbol(),
                        key.getSide(),
                        key.getAccount(),
                        execution.getTotalQuantity(),
                        0,
                        execution.getVwap(),
                        BigDecimal.ZERO,
                        "Missing in Broker"));

                continue;
            }

            if (execution.getTotalQuantity() != confirmation.getQuantity()) {

                results.add(new ReconResult(
                        key.getBroker(),
                        key.getSymbol(),
                        key.getSide(),
                        key.getAccount(),
                        execution.getTotalQuantity(),
                        confirmation.getQuantity(),
                        execution.getVwap(),
                        confirmation.getVwap(),
                        "Quantity Mismatch"));

                continue;
            }

            if (execution.getVwap().compareTo(confirmation.getVwap()) != 0) {

                results.add(new ReconResult(
                        key.getBroker(),
                        key.getSymbol(),
                        key.getSide(),
                        key.getAccount(),
                        execution.getTotalQuantity(),
                        confirmation.getQuantity(),
                        execution.getVwap(),
                        confirmation.getVwap(),
                        "VWAP Mismatch"));
            }
        }

        for (BrokerConfirmation confirmation : confirmationMap.values()) {

            results.add(new ReconResult(
                    confirmation.getBroker(),
                    confirmation.getSymbol(),
                    confirmation.getSide(),
                    confirmation.getAccount(),
                    0,
                    confirmation.getQuantity(),
                    BigDecimal.ZERO,
                    confirmation.getVwap(),
                    "Missing in Internal"));
        }

        return results;
    }
}