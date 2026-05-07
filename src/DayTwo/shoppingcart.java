package DayTwo;
import java.util.Scanner;
public class shoppingcart {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        double total = 0;

	        while (true) {
	            System.out.print("Enter item price (0 to stop): ");
	            double price = sc.nextDouble();

	            if (price == 0) {
	                break;
	            }

	            total += price;
	        }

	        System.out.println("Total amount: " + total);
	    }
	}

