package daySeven;

class Order implements Runnable {
    public void run() {
        System.out.println("Order Processed");
    }
}

class Payment implements Runnable {
    public void run() {
        System.out.println("Payment Completed");
    }
}

class Notification implements Runnable {
    public void run() {
        System.out.println("Notification Sent");
    }
}
public class threadex {
	   public static void main(String[] args) {

	        Thread t1 = new Thread(new Order());
	        Thread t2 = new Thread(new Payment());
	        Thread t3 = new Thread(new Notification());

	        t1.start();
	        t2.start();
	        t3.start();
	    }

}
