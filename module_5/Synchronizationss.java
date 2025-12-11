package module_5;

public class Synchronizationss {

    public static void main(String[] args) throws InterruptedException {

        SharedResource obj1 = new SharedResource();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                for (int i = 1; i <= 10000; i++) {
                    obj1.increment();
                }
            }
        });
        
        Thread t2 = new Thread(new Runnable() {
        	public void run() {
        		for(int i=1;i<=10000;i++) {
        			obj1.increment();
        		}
        	}
        });

        t1.start();
        t1.join();   // ⭐ Wait for t1 to finish
        
        t2.start();
        t2.join();

        System.out.println("Counter: " + obj1.counter);
    }
}

class SharedResource {
    int counter = 0;

    synchronized void increment() {
        counter++;
    }
}
