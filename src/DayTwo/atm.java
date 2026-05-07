package DayTwo;

public class atm {
	public static void main(String[] args) {
		int balance=2000;
		int withdraw=1000;
		
		if (withdraw<=balance) {
			System.out.println("Sufficient balance is available to withdraw");
	
		}
		else {
			System.out.println("Not Available");
		}
	}

}
