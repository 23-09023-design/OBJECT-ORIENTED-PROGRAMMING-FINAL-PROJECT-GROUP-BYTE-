import java.util.*;
import java.io.*;
import java.time.*;

class SalesRecord {
    private static final String FILE = "sales.txt";

    public static void save(Receipt receipt) {
        try (PrintWriter writer =
             new PrintWriter(new FileWriter(FILE, true))) {

            writer.println(
                receipt.getDate() + "|"
                + receipt.getNumber() + "|"
                + receipt.getTotal()
            );

        } catch (IOException e) {
            System.out.println(
                "Unable to save sales record: " + e.getMessage()
            );
        }
    }

    public static void showToday() {
        LocalDate today = LocalDate.now();

        double total = 0;
        int count = 0;

        System.out.println("\n=============== DAILY SALES ===============");
        System.out.println("Date: " + today);

        try (BufferedReader reader =
             new BufferedReader(new FileReader(FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length == 3
                        && data[0].equals(today.toString())) {

                    double amount = Double.parseDouble(data[2]);

                    System.out.printf(
                        "%-20s PHP %10.2f%n",
                        data[1], amount
                    );

                    total += amount;
                    count++;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No sales recorded yet.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Unable to read sales file.");
        }

        System.out.println("--------------------------------------------");
        System.out.println("Total Transactions: " + count);

        System.out.printf(
            "Total Revenue: PHP %.2f%n", total
        );

        System.out.println("============================================");
    }
}
