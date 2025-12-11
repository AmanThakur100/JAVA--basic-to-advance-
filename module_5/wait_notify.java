package module_5;

public class wait_notify {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SharedResources obj = new SharedResources();
		
		Thread t1 = new Thread(new Runnable() {
			public void run() {
				obj.withdraw(15000);
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			public void run() {
				obj.deposit(10000);
			}
		});
		
		t1.start();
		t2.start();
	}
}

class SharedResources{
	int amount = 10000;
	
	synchronized public void withdraw(int amount) {
		if(amount > this.amount) {
			try {
				System.out.println("Waiting!");
				wait();
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		this.amount -= amount;
		System.out.println("Withdraw Completed!");
	}
	
	synchronized public void deposit(int amount) {
		this.amount += amount;
		System.out.println("Final amount post, deposit: ");
		System.out.println(this.amount);
		notify();
		System.out.println("Deposit Completed");
	}
}
