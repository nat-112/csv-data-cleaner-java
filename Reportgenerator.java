import java.util.Map; 
import java.util.List;
import java.util.HashMap;

public class Reportgenerator {
    public static void printReport(List<CsvRecord> records) {
        double totalRevenue = 0; 
        int validOrderCount = 0; 
        int missingCustomerName = 0;
        int missingProduct = 0;
        int missingQuantity = 0;
        int missingPrice = 0;
        int invalidDates = 0;
        
        Map<String, Integer> ordersByRegion = new HashMap<> (); 
        for (CsvRecord record : records) {

            //This section is for countitng missing fields 
            if (record.customerName.equals("MISSING")) missingCustomerName++;
            if (record.product.equals("MISSING")) missingProduct++; 
            if (record.quantity.equals("MISSING")) missingQuantity++;
            if (record.price.equals("MISSING")) missingPrice++;
            if (record.orderDate.startsWith("INVALID_DATE")) invalidDates++;

            ordersByRegion.merge(record.region, 1, Integer::sum);

            try {
                int quantity = Integer.parseInt(record.quantity); 
                double price = Double.parseDouble(record.price); 
                totalRevenue += quantity * price ; 
                validOrderCount++;
            } catch (NumberFormatException e) {

            }
        } 
            double averageOrderValue = validOrderCount == 0 ? 0 : totalRevenue / validOrderCount; 
            System.out.println("=== SUMMARY REPORT ===");
            System.out.printf("Total revenue (valid orders only): £%.2f%n", totalRevenue);
            System.out.printf("Average order value: £%.2f%n", averageOrderValue);
            System.out.println("Valid orders used in revenue calc: " + validOrderCount + " / " + records.size());

            System.out.println();
            System.out.println("Orders by region:");
            for (Map.Entry<String, Integer> entry : ordersByRegion.entrySet()) {
                System.out.println(" " + entry.getKey() + " :" + entry.getValue());
            }
            
            System.out.println();
            System.out.println("Data quality issues: ");
            System.out.println(" Missing customer name " + missingCustomerName); 
            System.out.println(" Missing product: " + missingProduct); 
            System.out.println(" Missing quanity: " + missingQuantity); 
            System.out.println(" Missing price: " + missingPrice); 
            System.out.println(" Missing dates: " + invalidDates);
            System.out.println("======================"); 




    }
} 
