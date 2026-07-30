import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException; 
import java.util.List;

public class Csvwriter {
    public static void writeRecords(List<CsvRecord> records, String outputPath) {

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath)))
        {
            //The header Rows 
            writer.write("OrderID,CustomerName,Product,Quantity,Price,OrderDate,Region"); 
            writer.newLine();

            for (CsvRecord record : records) {
                String line = record.orderId + "," + record.customerName + "," + record.product + "," +
                record.quantity + "," + record.price + "," + record.orderDate + "," + record.region; 
                writer.write(line); 
                writer.newLine();

        }
        System.out.println("Cleaned data written to: " + outputPath);
    } catch (IOException e) {
        System.out.println("Error writting file: " + e.getMessage());
    }
        
    }
}
