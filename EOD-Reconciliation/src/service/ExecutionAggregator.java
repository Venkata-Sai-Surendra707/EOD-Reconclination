package service;

import model.AggregatedExecution;
import model.CompositeKey;
import model.Execution;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExecutionAggregator {

    public Map<CompositeKey, AggregatedExecution> aggregate(List<Execution> executions) {

        Map<CompositeKey, AggregatedExecution> aggregatedMap = new LinkedHashMap<>();

        for (Execution execution : executions) {

            CompositeKey key = new CompositeKey(execution.getBroker(),execution.getSymbol(),
            execution.getSide(),execution.getAccount());

            AggregatedExecution aggregatedExecution = aggregatedMap.computeIfAbsent(key,AggregatedExecution::new);

            aggregatedExecution.addExecution(execution);
        }

        return aggregatedMap;
    }
}