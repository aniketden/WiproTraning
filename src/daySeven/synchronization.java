package daySeven;

class DeliverySystem {
    
    synchronized void processOrder(String Name) {
        System.out.println(Name + " started processing");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(Name + " interrupted");
        }

        System.out.println(Name + " completed processing");
    }
}


class FoodDelivery extends Thread {

    DeliverySystem system;

    public FoodDelivery(String name, DeliverySystem system) {
        setName(name);
        this.system = system;
    }

    public void run() {
        system.processOrder(getName());
    }
}


public class synchronization {

    public static void main(String[] args) throws InterruptedException {

        DeliverySystem system = new DeliverySystem();

        FoodDelivery order = new FoodDelivery("Order Thread", system);
        FoodDelivery kitchen = new FoodDelivery("Kitchen Thread", system);
        FoodDelivery delivery = new FoodDelivery("Delivery Thread", system);

        order.setPriority(Thread.MAX_PRIORITY);
        kitchen.setPriority(Thread.NORM_PRIORITY);
        delivery.setPriority(Thread.MIN_PRIORITY);

        order.start();
        kitchen.start();

        System.out.println("Is order Alive? " + order.isAlive());

        order.join();
        kitchen.join();

        delivery.start();

        delivery.join();

        System.out.println("All tasks completed.");
    }
}
