import java.time.LocalDate;
import java.time.format.DateTimeFormatter; 
import java.time.format.DateTimeParseException; 

public class DataCleaner{

    private static final DateTimeFormatter[] INPUT_FORMATS = {
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
        DateTimeFormatter.ofPattern("dd/MM/yyyy"), 
        DateTimeFormatter.ofPattern("dd-MM-yyyy") 
    }; 
    private static final DateTimeFormatter OUTPUT_FORMAT =
       DateTimeFormatter.ofPattern("yyyy-MM-dd"); 

       public static CsvRecord clean(CsvRecord record) {
       String cleanCustomerName = flagIfMissing(capitaliseWords(record.customerName.trim()));
        String cleanProduct = flagIfMissing(record.product.trim()); 
        String cleanRegion  = capitaliseWords(record.region.trim());
        String cleanDate = standardiseDate(record.orderDate.trim()); 
        String cleanQuantity = flagIfMissing(record.quantity.trim()); 
        String cleanPrice = flagIfMissing(record.price.trim());

        return new CsvRecord(
            record.orderId.trim(), 
            cleanCustomerName, 
            cleanProduct, 
            cleanQuantity,
            cleanPrice,
            cleanDate,  
            cleanRegion
        ); 
    }
    private static String capitaliseWords(String input) {
        if (input.isEmpty()) {
            return input; 
        } 
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder(); 
        for (int i = 0; i < words.length; i++) {
            String word = words[i]; 
            if (!word.isEmpty()) {
                String capitalised = Character.toUpperCase(word.charAt(0))
                       + word.substring(1).toLowerCase(); 
                result.append(capitalised); 
            }
            if (i < words.length - 1) {
                result.append(" "); 
            }
        }
        return result.toString(); 
    }

private static String standardiseDate(String rawDate) {
    if (rawDate.isEmpty()) {
        return rawDate; 
    }

    for (DateTimeFormatter format : INPUT_FORMATS) {
        try{
            LocalDate date = LocalDate.parse(rawDate, format); 
            return date.format(OUTPUT_FORMAT); 
        } catch (DateTimeParseException e) {

        }
    }
    return "INVALID_DATE:" + rawDate; 
  }
  public static java.util.List<CsvRecord> removeDuplicates(java.util.List<CsvRecord> records){
    java.util.Set<String> seenSignatures = new java.util.HashSet<>(); 
    java.util.List<CsvRecord> uniqueRecords = new java.util.ArrayList<>(); 
    for (CsvRecord record : records) {
        String signature = record.customerName + "|" + record.product + "|" + record.quantity
        + "|" + record.price + "|" + record.orderDate + "|" + record.region; 

        if (!seenSignatures.contains(signature)){
            seenSignatures.add(signature); 
            uniqueRecords.add(record); 
        }
    }
     // if this signature has been seen before it's a duplicate = skip
    return uniqueRecords; 
}

private static String flagIfMissing(String value) {
    if (value.trim().isEmpty()) {
        return "MISSING"; 
    }
    return value;
}
} 