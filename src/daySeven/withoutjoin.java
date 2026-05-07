package daySeven;
class MyThread extends Thread {
    public void run() {
        for(int i = 1; i <= 3; i++) {
            System.out.println("Child Thread: " + i);
        }
    }
}

public class withoutjoin {
	   public static void main(String[] args) {

	        MyThread t1 = new MyThread();
	        t1.start();

	        for(int i = 1; i <= 3; i++) {
	            System.out.println("Main Thread: " + i);
	        }
	    }

}
