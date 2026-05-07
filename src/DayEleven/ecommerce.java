package DayEleven;
import java.io.*;

public class ecommerce {
    public static void main(String[] args) throws Exception {

        String path = "C:/Users/KIIT/Desktop/ecommerce.txt";

        BufferedWriter bw = new BufferedWriter(new FileWriter(path, true));

        
        bw.write("Order ID: 2001, Product: Mobile, Quantity: 1");
        bw.newLine();

       
        bw.write("Invoice: Order 2001, Total Amount: 55000");
        bw.newLine();

        
        bw.write("Shipping: Aniket, Kolkata, West Bengal");
        bw.newLine();

        bw.close();

        System.out.println("Order, Invoice, and Shipping saved.\n");

      
        BufferedReader br = new BufferedReader(new FileReader(path));

        String line;
        System.out.println("Reading Data:");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}