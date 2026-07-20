import model.AggregatedExecution;
import model.BrokerConfirmation;
import model.CompositeKey;
import model.Execution;
import model.ReconResult;
import reader.CsvReader;
import service.ExecutionAggregator;
import service.ReconciliationService;
import writer.CsvWriter;

import java.util.List;
import java.util.Map;

public class EODReconApp {

    public static void main(String[] args) {

        try {

            CsvReader reader = new CsvReader();

            List<Execution> executions = reader.readExecutions("input/executions.csv");

            List<BrokerConfirmation> confirmations = reader.readBrokerConfirmations("input/broker_confirms.csv");

            ExecutionAggregator aggregator = new ExecutionAggregator();

            Map<CompositeKey, AggregatedExecution> aggregatedExecutions = aggregator.aggregate(executions);

            ReconciliationService reconciliationService = new ReconciliationService();

            List<ReconResult> results = reconciliationService.reconcile(aggregatedExecutions,confirmations);

            CsvWriter writer = new CsvWriter();

            writer.write("output/reconciliation_exceptions.csv",results);

            System.out.println("----------------------------------------");
            System.out.println("Reconciliation completed successfully.");
            System.out.println("Exceptions Found : " + results.size());
            System.out.println("Output File      : output/reconciliation_exceptions.csv");
            System.out.println("----------------------------------------");

        } catch (Exception ex) {

            System.err.println("Application failed.");

            ex.printStackTrace();
        }
    }
}