package DayTwo;

public class shopping {
	public static void main (String[]args) {

	int p_amount = 2000;
	
	if(p_amount<=1000) {
		System.out.println("Discount 2%");
	}
	else if(p_amount<2000) {
		System.out.println("Discount 5%");
		
	}
	else if(p_amount>=2000) {
		System.out.println("Discount 10%");
	}
	else {
		System.out.println("No Discount");
	}
	
}
}
