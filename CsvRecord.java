public class CsvRecord {
    String orderId; 
     String customerName; 
      String product; 
       String quantity; 
        String price; 
         String orderDate; 
          String region;
          
          public CsvRecord(String orderId, String customerName,  String product,
                String quantity,  String price, String orderDate,  String region) {
                    this.orderId = orderId; 
                    this.customerName = customerName; 
                    this.product = product; 
                    this.quantity = quantity; 
                    this.price = price; 
                    this.orderDate = orderDate; 
                    this.region = region; 
                }

                @Override
                public String toString() {
                    return orderId + " | " + customerName + " | " + product + " | "
                    + quantity + " | " + price + " | " + orderDate + " | "  + region; 
                }
          

}