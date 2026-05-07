package DayTwo;
import java.util.Scanner;
public class password {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String correctPass="Java123";
		int attempt=3;
		while(attempt>0);
		System.out.println("Enter a password:");
		String a=sc.nextLine();
		if(a==correctPass){
			
			System.out.println("Access Granted");
		}
		else {
			attempt--;
			System.out.println("Wrong Pass");
		}
		if(attempt==0) {
			System.out.println("Access Denied");
		}
		sc.close();
		}
	}

