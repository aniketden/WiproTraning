package daySeven;

class Hello extends Thread {
    public void run() {
        for(int i = 1; i <= 3; i++) {
            System.out.println(getName() + " - Child Thread: " + i);
        }
    }
}

public class threadmethods {
    public static void main(String[] args) {

        Hello t1 = new Hello();

     
        t1.setName("Child Thread");

        t1.setPriority(10);

     
        System.out.println("Thread Name: " + t1.getName());

      
        t1.start();

       
        t1.isAlive();
        System.out.println("Is thread alive " + t1.isAlive());


       
        for(int i = 1; i <= 3; i++) {
            System.out.println("Main Thread: " + i);
        }
    }
}