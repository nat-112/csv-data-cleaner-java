//Java's standard way to read a text file effiecently line by line 
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList; 
import java.util.List; 

public class Main {
    public static void main (String[] args) {
        String filePath = "C:\\Users\\natasha\\Data Cleaner\\data\\sales_data.csv";
        List<CsvRecord> records = new ArrayList<>(); 
// try automatically closes files when it's done even if something goes  wrong 
        try (BufferedReader reader = new BufferedReader (new FileReader(filePath))) {
            String line; 
            boolean isFirstLine = true; 
// the while loop reads one line at a time until there is nothing left (null )
            while ((line = reader.readLine()) !=null) {
// this skips the header row so it's not read as data 
                if (isFirstLine) {
                    isFirstLine = false; 
                    continue; 
                }
// breaks the fields into an array: -1 stops 
// java splitting silently and dropping empty fields 
                String[] fields = line.split(",", -1);
                CsvRecord record = new CsvRecord(
                    fields[0],
                    fields[1],
                    fields[2],
                    fields[3], 
                    fields[4], 
                    fields[5], 
                    fields[6]
                ); 
                record = DataCleaner.clean(record);
                records.add(record);
            }  
                records = DataCleaner.removeDuplicates(records);
                Reportgenerator.printReport(records); 
                Csvwriter.writeRecords(records, "data/cleaned_sales_data.csv");
            
            System.out.println("Total records loaded:" + records.size()); 
            System.out.println("---"); 
            System.out.println("First 5 records:"); 
            
            for (int i = 0; i < 5; i++) {
                System.out.println(records.get(i)); 
            } 

//this handles the case where the file doesn't exist or can't be read 

        } catch (IOException e) {
           System.out.println("Error reading file:" + e.getMessage()); 
        }
    }
}
