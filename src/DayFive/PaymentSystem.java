package DayFive;
interface Payment{
	void pay(double amount);
	default void printreceipt(double amount) {
		System.out.println("Payment of "+amount+"is successfull");
	}
}

    class Credit_card implements Payment{
    	public void pay(double amount) {
    		System.out.println("Paid using credit card");
    		printreceipt(amount);
    	}
	
}
    class Cash implements Payment{
    	public void pay(double amount) {
    		System.out.println("Paid using cash");
    		printreceipt(amount);
    	}
    }
    
    class Upi implements Payment{
    	public void pay(double amount) {
    		System.out.println("Paid using upi");
    		printreceipt(amount);
    	}
    }

public class PaymentSystem {
	public static void main(String[]args) {
		int choose=2;
		double amount=3233;
		Payment payment;
		switch(choose) {
		case 1:
		    payment = new Credit_card();
			break;
			
		case 2:
		    payment=new Cash();
			break;
			
		case 3:
		    payment=new Upi();
			break;
			
		default:
			System.out.println("Invalid");
			return;
				
		}
	   payment.pay(amount);
		
		
	}

}
