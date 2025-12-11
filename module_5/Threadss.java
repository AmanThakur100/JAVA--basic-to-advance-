package module_5;

import java.util.*;

public class Threadss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread tc1 = new Thread(new C1(),"TC1");
		Thread tc2 = new Thread(new C2(),"TC2");
		
		tc1.start();
		tc2.start();
 		
		System.out.println(Thread.currentThread().getName());
	}
}

class C1 implements Runnable{
	public void run() {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		System.out.println("A: "+a);
		sc.close();
	}
}

class C2 extends Thread{
	public void run() {
		for(int i=0;i<=100;i++) {
			System.out.println(i);
		}
	}
}