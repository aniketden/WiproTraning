package daySeven;

class hello extends Thread {
    public void run() {
        for(int i = 1; i <= 3; i++) {
            System.out.println(getName() + " - Child Thread: " + i);
        }
    }
}

public class withjoin {
    public static void main(String[] args) {

        hello t1 = new hello();

        // setName()
        t1.setName("Child Thread");

        // setPriority()
        t1.setPriority(Thread.MAX_PRIORITY);

        // getName()
        System.out.println("Thread Name: " + t1.getName());

        // start thread
        t1.start();

        // isAlive() before join
        System.out.println("Is thread alive before join? " + t1.isAlive());

        try {
            t1.join();   // main thread waits here
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // isAlive() after join
        System.out.println("Is thread alive after join? " + t1.isAlive());

        for(int i = 1; i <= 3; i++) {
            System.out.println("Main Thread: " + i);
        }
    }
}