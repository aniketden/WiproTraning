package DayFive;
class Pay {
    
    public final void processPayment() {
        System.out.println("Payment in process");
    }
}

class fail extends Pay {
    /*
    public void processPayment() {
        System.out.println("Payment Failed");
    }
    */
}
public class finalMethod {
	
	public static void main(String[] args) {
        Pay p1 = new Pay();
        p1.processPayment(); 
    }

}
