package reader;

import model.BrokerConfirmation;
import model.Execution;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public List<Execution> readExecutions(String filePath) throws IOException {

        List<Execution> executions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] columns = line.split(",");

               Execution execution = new Execution(
                        columns[0].trim(),
                        columns[1].trim(),
                        columns[2].trim(),
                        columns[3].trim(),
                        columns[4].trim(),
                        Integer.parseInt(columns[5].trim()),
                        new BigDecimal(columns[6].trim()),
                        LocalDateTime.parse(columns[7].trim())
                );

                executions.add(execution);
            }
        }

        return executions;
    }

    public List<BrokerConfirmation> readBrokerConfirmations(String filePath) throws IOException {

        List<BrokerConfirmation> confirmations = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] columns = line.split(",");

                BrokerConfirmation confirmation = new BrokerConfirmation(
                        columns[0].trim(),
                        columns[1].trim(),
                        columns[2].trim(),
                        columns[3].trim(),
                        Integer.parseInt(columns[4].trim()),
                        new BigDecimal(columns[5].trim())
                );

                confirmations.add(confirmation);
            }
        }

        return confirmations;
    }
}