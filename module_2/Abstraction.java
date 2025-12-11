package module_2;

abstract class C1{
	abstract void display1();
	
	void display2() {
		System.out.println("Inside display2()");
	}
}

interface I1{
	void display3(); //public & abstract by default
}

class C2 extends C1 implements I1{
	void display1() {
		System.out.println("Inside display1()");
	}
	
	public void display3() {
		System.out.println("Inside display3()");
	}
}

public class Abstraction {

	public static void main(Stringing[] args) {
		// TODO Auto-generated method stub
		
//		C2 obj = new C2();
//		obj.display1();
//		obj.display2();
//		obj.display3();
		
		C1 obj = new C2();
		obj.display1();
		obj.display2();
		
		System.out.println("\n");
		
		I1 obj2 = new C2();
		obj2.display3();
	}

}
