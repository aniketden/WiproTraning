package DayEleven;
import java.io.*;


public class foodapp {
    public static void main(String[] args) throws Exception {

        String menuFile = "C:/Users/KIIT/Desktop/menu.txt";
        String orderFile = "C:/Users/KIIT/Desktop/orders.txt";
        String deliveryFile = "C:/Users/KIIT/Desktop/delivery.txt";

      
        BufferedWriter menu = new BufferedWriter(new FileWriter(menuFile));

        menu.write("Protein Shake - 150");
        menu.newLine();
        menu.write("Green Salad - 300");
        menu.newLine();
        menu.write("Scarmbled Eggs - 200");
        menu.newLine();

        menu.close();

        System.out.println("Menu saved.\n");

       
        BufferedWriter order = new BufferedWriter(new FileWriter(orderFile, true));

        order.write("Order ID: 1, Item: Protein Shake, Quantity: 2");
        order.newLine();
        order.write("Order ID: 2, Item: Scarmbled Eggs, Quantity: 1");
        order.newLine();

        order.close();

        System.out.println("Orders saved.\n");

       
        BufferedWriter delivery = new BufferedWriter(new FileWriter(deliveryFile, true));

        delivery.write("Order ID: 1, Status: Delivered");
        delivery.newLine();
        delivery.write("Order ID: 2, Status: Out for Delivery");
        delivery.newLine();

        delivery.close();

        System.out.println("Delivery logs saved.\n");

        
        BufferedReader br = new BufferedReader(new FileReader(orderFile));

        String line;
        System.out.println("Customer Orders:");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}