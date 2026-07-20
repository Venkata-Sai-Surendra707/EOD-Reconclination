package writer;

import model.ReconResult;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter {

    public void write(String filePath, List<ReconResult> results) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            writer.write("Broker,Symbol,Side,Account,ExpectedQuantity,ActualQuantity,ExpectedVWAP,ActualVWAP,ExceptionType");

            writer.newLine();

            for (ReconResult result : results) {

                writer.write(
                        result.getBroker() + "," +
                        result.getSymbol() + "," +
                        result.getSide() + "," +
                        result.getAccount() + "," +
                        result.getExpectedQuantity() + "," +
                        result.getActualQuantity() + "," +
                        result.getExpectedVwap() + "," +
                        result.getActualVwap() + "," +
                        result.getExceptionType());

                writer.newLine();
            }
        }
    }
}