package homeworkExample;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        var fr = new FileReader();

        List<Transaction> transactions = fr.readFile("/Users/ivanberezuckij/work/it-park/twelve/generics_list/src/transactions.csv");

        for (Transaction transaction : transactions) {
            transaction.applyFee();
        }

        try (FileWriter fw = new FileWriter("/Users/ivanberezuckij/work/it-park/twelve/generics_list/src/transactions_result.csv");) {
            fw.append("TransactionId;Sum;Date;Status\n");

            for (var transaction : transactions) {
                fw.append(transaction.toCsv());
            }
        } catch (IOException exception) {

        }
    }
}
