package Day3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Order implements Runnable {
    int orderId;

    Order(int id) {
        this.orderId = id;
    }

    public void run() {
        System.out.println("Processing Order: " + orderId + " by " + Thread.currentThread().getName());
        try { Thread.sleep(1000); } catch (Exception e) {}
    }
}

public class eg {
    public static void main(String[] args) {

        ExecutorService service = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 6; i++) {
            service.execute(new Order(i));
        }

        service.shutdown();
    }
}