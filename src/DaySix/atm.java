package DaySix;
import java.util.Scanner;

public class atm {
	public static void main (String[]args) {
		Scanner sc=new Scanner(System.in);
		int cPin = 6565;
        int ePin; 

        try {
            System.out.println("Insert card...");
            System.out.println("Enter your pin");
            ePin= sc.nextInt();

            if (ePin != cPin) {
                throw new Exception("Incorrect pin");
            }

            System.out.println("Pin is correct!");

        } catch (Exception e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Transaction logged successfully.");
            sc.close();
        }
    }
	}


